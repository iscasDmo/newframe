package cn.ac.iscas.biz.business.service;

import cn.ac.iscas.biz.system.consts.UserPermissions;
import cn.ac.iscas.biz.system.mapper.*;
import cn.ac.iscas.biz.system.model.*;
import cn.dev33.satoken.stp.StpInterface;
import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 *

 * @author zhuquanwen
 * @date 2026/2/10 10:39
 */
@Service
@RequiredArgsConstructor
public class StpPermissionService implements StpInterface {
    private final SysUserMapper sysUserMapper;
    private final SysUserRoleMapper sysUserRoleMapper;
    private final SysRoleMenuMapper sysRoleMenuMapper;
    private final SysRoleMapper sysRoleMapper;
    private final SysMenuMapper sysMenuMapper;

    @Override
    @Cacheable(cacheNames = UserPermissions.CACHE_PREFIX_PERMISSIONS, key = "#loginId")
    public List<String> getPermissionList(Object loginId, String loginType) {
        List<Integer> roleIds = getRoleIdsByLoginId(loginId);
        if (roleIds.isEmpty()) {
            return new ArrayList<>();
        }
        // 判断超级管理员
        List<SysMenu> menus;
        List<String> roleNames = getRoleNames(roleIds);
        if (roleNames.contains(UserPermissions.ROLE_CODE_SUPER_ADMIN)) {
            // 超级管理员把所有权限都给它
            menus = sysMenuMapper.selectList(Wrappers.lambdaQuery(SysMenu.class));
        } else {

            // 根据角色获取菜单id
            LambdaQueryWrapper<SysRoleMenu> roleMenuWrapper = Wrappers.lambdaQuery(SysRoleMenu.class).in(SysRoleMenu::getRoleId, roleIds);
            List<Integer> menuIds = sysRoleMenuMapper.selectList(roleMenuWrapper).stream().map(SysRoleMenu::getMenuId).toList();
            if (menuIds.isEmpty()) {
                return new ArrayList<>();
            }
            LambdaQueryWrapper<SysMenu> menuWrapper = Wrappers.lambdaQuery(SysMenu.class).in(SysMenu::getId, menuIds);
            menus = sysMenuMapper.selectList(menuWrapper);
        }

        // 将菜单中的权限标识取出来
        return menus.stream().map(SysMenu::getPerms)
                .filter(StringUtils::isNotBlank)
                .distinct().collect(Collectors.toList());
    }

    @Override
    @Cacheable(cacheNames = UserPermissions.CACHE_PREFIX_ROLE, key = "#loginId")
    public List<String> getRoleList(Object loginId, String loginType) {
        List<Integer> roleIds = getRoleIdsByLoginId(loginId);
        if (roleIds.isEmpty()) {
            return new ArrayList<>();
        }
        return getRoleNames(roleIds);
    }

    private List<Integer> getRoleIdsByLoginId(Object loginId) {
        String username = (String) loginId;
        // 根据用户名获取用户ID
        LambdaQueryWrapper<SysUser> userWrapper = Wrappers.lambdaQuery(SysUser.class).eq(SysUser::getUsername, username);
        SysUser sysUser = sysUserMapper.selectOne(userWrapper);
        if (sysUser == null) {
            return new ArrayList<>();
        }
        // 根据用户ID获取角色ID
        LambdaQueryWrapper<SysUserRole> userRoleWrapper = Wrappers.lambdaQuery(SysUserRole.class).eq(SysUserRole::getUserId, sysUser.getId());
        return sysUserRoleMapper.selectList(userRoleWrapper).stream().map(SysUserRole::getRoleId).distinct().toList();
    }

    private List<String> getRoleNames(List<Integer> roleIds) {
        return sysRoleMapper.selectList(Wrappers.lambdaQuery(SysRole.class).in(SysRole::getId, roleIds))
                .stream().map(SysRole::getRoleCode).collect(Collectors.toList());
    }

}
