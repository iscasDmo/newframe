package cn.ac.iscas.biz.system.service.impl;

import cn.ac.iscas.biz.system.consts.UserPermissions;
import cn.ac.iscas.biz.system.mapper.*;
import cn.ac.iscas.biz.system.model.*;
import cn.ac.iscas.biz.system.service.SysMenuService;
import cn.ac.iscas.biz.system.service.SysRoleService;
import cn.ac.iscas.common.mybatis.table.service.TableDefinitionService;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.Exceptions;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.table.TableResponse;
import cn.ac.iscas.common.template.view.table.TableSearchRequest;
import cn.ac.iscas.common.template.view.tree.TreeResponseData;
import cn.ac.iscas.common.web.service.common.CacheService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 角色表 服务实现类
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-02-10
 */
@Service
@RequiredArgsConstructor
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole> implements SysRoleService {
    private final TableDefinitionService tableDefinitionService;
    private final CacheService cacheService;

    @Autowired
    private SysRoleMenuMapper roleMenuMapper;
    @Autowired
    private SysUserRoleMapper userRoleMapper;
    @Autowired
    private SysUserMapper userMapper;
    @Autowired
    private SysMenuMapper menuMapper;
    @Autowired
    private SysMenuService menuService;

    @Override
    public TableHeaderResponse getHeader() throws BaseException {
        return tableDefinitionService.getTableHeader(SysRole.class, false);
    }

    @Override
    public TableResponse<SysRole> search(TableSearchRequest request, Boolean withDeleted) throws ValidDataException {
        String dynamicSql = "role_code != '" + UserPermissions.ROLE_CODE_SUPER_ADMIN + "'";
        if (withDeleted != null && withDeleted) {
            return tableDefinitionService.searchDataToRes("sys_role", request, null, dynamicSql);
        } else {
            return tableDefinitionService.searchDataToRes(SysRole.class, request, null, dynamicSql);
        }
    }

    @Override
    public void saveRole(SysRole sysRole) throws BaseException {
        tableDefinitionService.saveData(SysRole.class, sysRole);
    }

    @Override
    public void editData(SysRole sysRole) throws BaseException {
        tableDefinitionService.editData(SysRole.class, sysRole);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchDeleteData(List<Serializable> ids) throws ValidDataException {
        // 超级管理员角色不允许删除
        LambdaQueryWrapper<SysRole> adminQuery = Wrappers.lambdaQuery(SysRole.class)
                .eq(SysRole::getRoleCode, UserPermissions.ROLE_CODE_SUPER_ADMIN);
        SysRole sysRole = this.getOne(adminQuery, false);
        if (sysRole != null && ids.contains(sysRole.getId())) {
            throw Exceptions.validDataException("超级管理员角色不允许删除");
        }
        // 找到角色关联的用户，将它的权限缓存清空
        List<Integer> userIds = userRoleMapper.selectList(Wrappers.lambdaQuery(SysUserRole.class)
                        .in(SysUserRole::getRoleId, ids))
                .stream().map(SysUserRole::getUserId).distinct().toList();
        List<SysUser> sysUsers = userMapper.selectByIds(userIds);

        // 删除角色菜单关联关系
        roleMenuMapper.delete(Wrappers.lambdaQuery(SysRoleMenu.class).in(SysRoleMenu::getRoleId, ids));
//        roleMenuMapper.deletePhysicallyByRoleIds(ids);
        // 删除角色用户关联关系
        userRoleMapper.delete(Wrappers.lambdaQuery(SysUserRole.class).in(SysUserRole::getRoleId, ids));
//        userRoleMapper.deletePhysicallyByRoleIds(ids);
        // 删除角色
        tableDefinitionService.batchDeleteData(SysRole.class, ids);

        sysUsers.forEach(sysUser -> cacheService.evict(UserPermissions.CACHE_PREFIX_PERMISSIONS, sysUser.getUsername()));
        sysUsers.forEach(sysUser -> cacheService.evict(UserPermissions.CACHE_PREFIX_ROLE, sysUser.getUsername()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void restoreDatas(List<Serializable> ids) {
        // 恢复角色
        getBaseMapper().restoreDatas(ids);
        // 恢复用户-角色关联关系
        List<SysUserRole> userRoles = userRoleMapper.listPhysicallyByRoleIds(ids);
        if (CollectionUtils.isNotEmpty(userRoles)) {
            // 只有用户存在的或未被逻辑删除的可恢复
            List<Integer> userIds = userRoles.stream().map(SysUserRole::getUserId).distinct().toList();
            List<Integer> unDeleteUserIds = userMapper.selectList(Wrappers.lambdaQuery(SysUser.class)
                    .in(SysUser::getId, userIds)).stream().map(SysUser::getId).toList();
            List<Integer> restoreIds = userRoles.stream().filter(ur -> unDeleteUserIds.contains(ur.getUserId()))
                    .map(SysUserRole::getId).toList();
            userRoleMapper.restoreDatas(restoreIds);
        }

        // 恢复角色-菜单关联关系
        List<SysRoleMenu> roleMenus = roleMenuMapper.listPhysicallyByRoleIds(ids);
        if (CollectionUtils.isNotEmpty(roleMenus)) {
            // 只有菜单存在的或未被逻辑删除的可恢复
            List<Integer> menuIds = roleMenus.stream().map(SysRoleMenu::getMenuId).distinct().toList();
            List<Integer> unDeleteMenuIds = menuMapper.selectList(Wrappers.lambdaQuery(SysMenu.class)
                    .in(SysMenu::getId, menuIds)).stream().map(SysMenu::getId).toList();
            List<Integer> restoreIds = roleMenus.stream().filter(ur -> unDeleteMenuIds.contains(ur.getMenuId()))
                    .map(SysRoleMenu::getId).toList();
            roleMenuMapper.restoreDatas(restoreIds);
        }
    }

    @Override
    public TreeResponseData<SysMenu> getMenuTree(Integer roleId) {
        // 获取菜单树
        TreeResponseData<SysMenu> menuTree = menuService.getMenuTree(false);
        // 获取角色对应的菜单权限
        LambdaQueryWrapper<SysRoleMenu> roleMenuWrapper = Wrappers.lambdaQuery(SysRoleMenu.class)
                .eq(SysRoleMenu::getRoleId, roleId);
        List<SysRoleMenu> roleMenus = roleMenuMapper.selectList(roleMenuWrapper);
        if (CollectionUtils.isNotEmpty(roleMenus)) {
            List<Integer> menuIds = roleMenus.stream().map(SysRoleMenu::getMenuId).distinct().toList();
            // 递归设置菜单选中状态
            setMenuSelected(menuTree, menuIds);
        }
        return menuTree;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateMenus(TreeResponseData<SysMenu> treeResponseData, Integer roleId) {
        // 获取数据库中角色对应的菜单权限
        LambdaQueryWrapper<SysRoleMenu> roleMenuWrapper = Wrappers.lambdaQuery(SysRoleMenu.class)
                .eq(SysRoleMenu::getRoleId, roleId);
        List<SysRoleMenu> roleMenus = roleMenuMapper.selectList(roleMenuWrapper);
        List<Integer> oldMenuIds = roleMenus.stream().map(SysRoleMenu::getMenuId).distinct().toList();

        // 获取修改后的角色对应的菜单权限
        List<Integer> newMenuIds = new ArrayList<>();
        getMenuSelected(treeResponseData, newMenuIds);

        // 如果原来有权限，现在没有权限了，需要删除
        List<Integer> deleteMenuIds = new ArrayList<>(oldMenuIds);
        deleteMenuIds.removeAll(newMenuIds);
        List<SysRoleMenu> deleteRoleMenus = deleteMenuIds.stream()
                .map(menuId -> new SysRoleMenu().setRoleId(roleId).setMenuId(menuId))
                .toList();
        for (SysRoleMenu deleteRoleMenu : deleteRoleMenus) {
            LambdaQueryWrapper<SysRoleMenu> delWrapper = Wrappers.lambdaQuery(SysRoleMenu.class).eq(SysRoleMenu::getRoleId, deleteRoleMenu.getRoleId())
                    .eq(SysRoleMenu::getMenuId, deleteRoleMenu.getMenuId());
            roleMenuMapper.delete(delWrapper);
        }

        // 如果原来没有权限，现在有权限了，需要新增
        List<Integer> insertMenuIds = new ArrayList<>(newMenuIds);
        insertMenuIds.removeAll(oldMenuIds);
        List<SysRoleMenu> inertRoleMenus = insertMenuIds.stream().map(menuId -> new SysRoleMenu().setRoleId(roleId).setMenuId(menuId)).toList();
        roleMenuMapper.insert(inertRoleMenus);

        // 找到角色关联的用户，将它的权限缓存清空
        List<Integer> userIds = userRoleMapper.selectList(Wrappers.lambdaQuery(SysUserRole.class)
                        .eq(SysUserRole::getRoleId, roleId))
                .stream().map(SysUserRole::getUserId).distinct().toList();
        List<SysUser> sysUsers = userMapper.selectByIds(userIds);
        sysUsers.forEach(sysUser -> cacheService.evict(UserPermissions.CACHE_PREFIX_PERMISSIONS, sysUser.getUsername()));
        sysUsers.forEach(sysUser -> cacheService.evict(UserPermissions.CACHE_PREFIX_ROLE, sysUser.getUsername()));



    }

    private void getMenuSelected(TreeResponseData<SysMenu> treeResponseData, List<Integer> menuIds) {
        Boolean selected = treeResponseData.getSelected();
        if (selected != null && selected) {
            menuIds.add((Integer) treeResponseData.getValue());
        }
        List<TreeResponseData<SysMenu>> children = treeResponseData.getChildren();
        if (CollectionUtils.isNotEmpty(children)) {
            for (TreeResponseData<SysMenu> child : children) {
                getMenuSelected(child, menuIds);
            }
        }
    }


    private void setMenuSelected(TreeResponseData<SysMenu> menuTree, List<Integer> menuIds) {
        if (menuIds.contains(menuTree.getValue())) {
            menuTree.setSelected(true);
        }
        if (CollectionUtils.isNotEmpty(menuTree.getChildren())) {
            menuTree.getChildren().forEach(child -> setMenuSelected(child, menuIds));
        }
    }

}
