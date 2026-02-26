package cn.ac.iscas.biz.system.service.impl;

import cn.ac.iscas.biz.system.consts.UserPermissions;
import cn.ac.iscas.biz.system.controller.UserController;
import cn.ac.iscas.biz.system.mapper.SysRoleMapper;
import cn.ac.iscas.biz.system.mapper.SysUserMapper;
import cn.ac.iscas.biz.system.mapper.SysUserRoleMapper;
import cn.ac.iscas.biz.system.model.SysRole;
import cn.ac.iscas.biz.system.model.SysUser;
import cn.ac.iscas.biz.system.model.SysUserRole;
import cn.ac.iscas.biz.system.service.SysUserService;
import cn.ac.iscas.common.mybatis.table.service.TableDefinitionService;
import cn.ac.iscas.common.security.tools.BCryptUtils;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.Exceptions;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.view.table.*;
import cn.ac.iscas.common.web.service.common.CacheService;
import cn.hutool.core.convert.Convert;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.Serializable;
import java.security.SecureRandom;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-02-10
 */
@Service
@RequiredArgsConstructor
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {
    private final TableDefinitionService tableDefinitionService;
    private final CacheService cacheService;

    @Autowired
    private SysRoleMapper sysRoleMapper;
    @Autowired
    private SysUserRoleMapper userRoleMapper;

    @Override
    public TableHeaderResponse getHeader() throws BaseException {
        return tableDefinitionService.getTableHeader(SysUser.class, false);
    }

    @Override
    public List<ComboboxData<SysRole>> roleCombobox() {
        List<SysRole> sysRoles = sysRoleMapper.selectList(null);
        return sysRoles.stream().map(role -> ComboboxData.builder(SysRole.class)
                        .setLabel(role.getRoleName())
                        .setValue(role.getRoleCode())
                        .setData(role)
                        .build())
                .toList();
    }

    @Override
    public TableResponse<SysUser> search(TableSearchRequest request, Boolean withDeleted) throws ValidDataException {
        String dynamicSql = "username != '" + UserPermissions.USER_NAME_ADMIN + "'";
        TableResponseData<SysUser> tableResData;
        if (withDeleted != null && withDeleted) {
            TableResponseData<Map<String, Object>> responseData = tableDefinitionService.searchData("sys_user", request, null, dynamicSql);
            // map转为实体
            List<Map<String, Object>> sysUsers = responseData.getData();
            tableResData = new TableResponseData<>();
            if (CollectionUtils.isNotEmpty(sysUsers)) {
                List<SysUser> sysUserList = sysUsers.stream().map(map -> Convert.convert(SysUser.class, map)).toList();
                tableResData.setData(sysUserList);
                tableResData.setRows(responseData.getRows());
            }
        } else {
            tableResData = tableDefinitionService.searchData(SysUser.class, request, null, dynamicSql);
        }
        List<SysUserRole> userRoles = userRoleMapper.selectList(null);
        Map<Integer, Set<Integer>> userRoleMap = userRoles.stream().collect(Collectors.groupingBy(SysUserRole::getUserId,
                Collectors.mapping(SysUserRole::getRoleId, Collectors.toSet())));
        List<SysUser> sysUsers = tableResData.getData();
        if (CollectionUtils.isNotEmpty(sysUsers)) {
            sysUsers.forEach(user -> {
                user.setRoles(new ArrayList<>(userRoleMap.getOrDefault(user.getId(), Set.of())));
            });
        }
        TableResponse<SysUser> res = new TableResponse<>();
        res.setValue(tableResData);
        return res;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addUser(SysUser user) throws BaseException {
        // 处理密码
        String salt = BCryptUtils.gensalt(10, new SecureRandom());
        String hash = BCryptUtils.hashpw(user.getPassword(), salt);
        user.setPassword(hash);
        tableDefinitionService.saveData(SysUser.class, user);
        bindUserRole(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @Caching(evict = {
            @CacheEvict(value = UserPermissions.CACHE_PREFIX_PERMISSIONS, key = "#user.username"),
            @CacheEvict(value = UserPermissions.CACHE_PREFIX_ROLE, key = "#user.username")
    })
    public void editUser(SysUser user) throws BaseException {
        SysUser userInDb = getById(user.getId());
        tableDefinitionService.editData(SysUser.class, user);
        // 不可修改密码,再给修改回去
        String password = userInDb.getPassword();
        LambdaUpdateWrapper<SysUser> updateWrapper = Wrappers.lambdaUpdate(SysUser.class)
                .set(SysUser::getPassword, password)
                .eq(SysUser::getId, userInDb.getId());
        update(updateWrapper);

        // 解除原来的用户-角色绑定关系
        userRoleMapper.deletePhysicallyByUserId(user.getId());
        // 绑定用户和角色的关联关系
        bindUserRole(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchDelete(List<Serializable> ids) throws ValidDataException {
        // 超级管理员不允许删除
        LambdaQueryWrapper<SysUser> adminQuery = Wrappers.lambdaQuery(SysUser.class)
                .eq(SysUser::getUsername, UserPermissions.USER_NAME_ADMIN);
        SysUser sysUser = this.getOne(adminQuery, false);
        if (sysUser != null && ids.contains(sysUser.getId())) {
            throw Exceptions.validDataException("超级管理员不允许删除");
        }
        // 解除原来的用户-角色绑定关系
        userRoleMapper.delete(Wrappers.lambdaQuery(SysUserRole.class).in(SysUserRole::getUserId, ids));
//        for (Serializable id : ids) {
//            userRoleMapper.deletePhysicallyByUserId((Integer) id);
//        }
        tableDefinitionService.batchDeleteData(SysUser.class, ids);

        // 清除用户权限缓存
        List<SysUser> sysUsers = listByIds(ids);
        sysUsers.forEach(user -> cacheService.evict(UserPermissions.CACHE_PREFIX_PERMISSIONS, user.getUsername()));
        sysUsers.forEach(user -> cacheService.evict(UserPermissions.CACHE_PREFIX_ROLE, user.getUsername()));
    }

    @Override
    public void changePwd(UserController.ChangePwdDto changePwdDto) throws ValidDataException {
        SysUser userIndb = getById(changePwdDto.getUserId());
        if (Objects.isNull(userIndb)) {
            throw Exceptions.validDataException("用户不存在");
        }
        String gensalt = BCryptUtils.gensalt(10, new SecureRandom());
        String pwd = BCryptUtils.hashpw(changePwdDto.getPwd(), gensalt);
        LambdaUpdateWrapper<SysUser> updateWrapper = Wrappers.lambdaUpdate(SysUser.class)
                .set(SysUser::getPassword, pwd).eq(SysUser::getId, userIndb.getId());
        update(updateWrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void restoreDatas(List<Serializable> ids) {
        // 恢复用户
        getBaseMapper().restoreDatas(ids);
        // 恢复用户-角色关联关系
        List<SysUserRole> userRoles = userRoleMapper.listPhysicallyByUserIds(ids);
        if (CollectionUtils.isNotEmpty(userRoles)) {
            // 只有角色存在的或未被逻辑删除的可恢复
            List<Integer> roleIds = userRoles.stream().map(SysUserRole::getRoleId).distinct().toList();
            List<Integer> unDeleteRoleIds = sysRoleMapper.selectList(Wrappers.lambdaQuery(SysRole.class)
                            .in(SysRole::getId, roleIds)).stream().map(SysRole::getId).toList();
            List<Integer> restoreIds = userRoles.stream().filter(ur -> unDeleteRoleIds.contains(ur.getRoleId()))
                    .map(SysUserRole::getId).toList();
            userRoleMapper.restoreDatas(restoreIds);
        }
    }

    private void bindUserRole(SysUser user) {
        // 绑定用户和角色的关联关系
        if (CollectionUtils.isNotEmpty(user.getRoles())) {
            List<SysUserRole> userRoles = user.getRoles().stream().map(roleId ->
                    new SysUserRole().setUserId(user.getId()).setRoleId(roleId)).toList();
            userRoleMapper.insert(userRoles);
        }
    }

}
