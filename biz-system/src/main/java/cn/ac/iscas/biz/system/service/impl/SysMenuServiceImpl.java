package cn.ac.iscas.biz.system.service.impl;

import cn.ac.iscas.biz.system.consts.UserPermissions;
import cn.ac.iscas.biz.system.mapper.SysRoleMapper;
import cn.ac.iscas.biz.system.mapper.SysRoleMenuMapper;
import cn.ac.iscas.biz.system.model.SysMenu;
import cn.ac.iscas.biz.system.mapper.SysMenuMapper;
import cn.ac.iscas.biz.system.model.SysRole;
import cn.ac.iscas.biz.system.model.SysRoleMenu;
import cn.ac.iscas.biz.system.model.SysUserRole;
import cn.ac.iscas.biz.system.service.SysMenuService;
import cn.ac.iscas.common.mybatis.table.service.TableDefinitionService;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.tree.TreeResponseData;
import cn.ac.iscas.common.web.service.common.CacheService;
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
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 菜单权限表（含目录、菜单、按钮） 服务实现类
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-02-10
 */
@Service
@RequiredArgsConstructor
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu> implements SysMenuService {
    private final TableDefinitionService tableDefinitionService;
    private final CacheService cacheService;

    @Autowired
    private SysRoleMenuMapper roleMenuMapper;
    @Autowired
    private SysRoleMapper roleMapper;

    @Override
    public TreeResponseData<SysMenu> getMenuTree(Boolean withDeleted) {
        TreeResponseData<SysMenu> root = new TreeResponseData<>();
        root.setId(-1);
        root.setValue(-1);
        root.setLabel("菜单");
        List<SysMenu> menus;
        if (withDeleted != null && withDeleted) {
            menus = getBaseMapper().physicallyList();
        } else {
            menus = list();
        }
        // 菜单按照pid分组
        Map<Integer, List<SysMenu>> menuMap = menus.stream().collect(Collectors.groupingBy(SysMenu::getParentId));
        createTree(root, menuMap, 0);
        return root;
    }

    @Override
    public TableHeaderResponse getHeader() throws BaseException {
        return tableDefinitionService.getTableHeader(SysMenu.class, false);
    }

    @Override
    public void addMenu(SysMenu menu) throws BaseException {
        tableDefinitionService.saveData(SysMenu.class, menu);
        // 删除超级管理员的缓存
        cacheService.evict(UserPermissions.CACHE_PREFIX_PERMISSIONS, UserPermissions.USER_NAME_ADMIN);
    }

    @Override
    public void editMenu(SysMenu menu) throws BaseException {
        tableDefinitionService.editData(SysMenu.class, menu);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteNode(List<Serializable> menuIds) {
        // 将子记录也删除
        List<SysMenu> menus = list();
        for (Serializable menuId : menuIds) {
            getChildMenus(menuIds, menus, (Integer) menuId);
        }

        // 删除菜单与角色的关联关系
        List<Integer> menuIdList = menuIds.stream().map(Serializable::toString).map(Integer::valueOf).toList();
        roleMenuMapper.delete(Wrappers.lambdaQuery(SysRoleMenu.class).in(SysRoleMenu::getMenuId, menuIdList));
//        roleMenuMapper.deletePhysicallyByMenuIds(menuIdList);

        // 删除菜单
        tableDefinitionService.batchDeleteData(SysMenu.class, menuIds);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void restoreDatas(List<Serializable> ids) {
        // 恢复菜单
        getBaseMapper().restoreDatas(ids);
        // 恢复角色-菜单关联关系
        List<SysRoleMenu> roleMenus = roleMenuMapper.listPhysicallyByMenuIds(ids);
        if (CollectionUtils.isNotEmpty(roleMenus)) {
            // 只有角色存在的或未被逻辑删除的可恢复
            List<Integer> roleIds = roleMenus.stream().map(SysRoleMenu::getRoleId).distinct().toList();
            List<Integer> unDeleteRoleIds = roleMapper.selectList(Wrappers.lambdaQuery(SysRole.class)
                    .in(SysRole::getId, roleIds)).stream().map(SysRole::getId).toList();
            List<Integer> restoreIds = roleMenus.stream().filter(ur -> unDeleteRoleIds.contains(ur.getRoleId()))
                    .map(SysRoleMenu::getId).toList();
            roleMenuMapper.restoreDatas(restoreIds);
        }
    }

    private void getChildMenus(List<Serializable> menuIds, List<SysMenu> menus, int menuId) {
        for (int i = menus.size() - 1; i >= 0; i--) {
            SysMenu menu = menus.get(i);
            if (menu.getParentId() == menuId) {
                menuIds.add(menu.getId());
                // 递归
                getChildMenus(menuIds, menus, menu.getId());
            }
        }
    }

    private void createTree(TreeResponseData<SysMenu> parent, Map<Integer, List<SysMenu>> menuMap, int parentId) {
        List<SysMenu> childMenus = menuMap.get(parentId);
        if (CollectionUtils.isNotEmpty(childMenus)) {
            List<TreeResponseData<SysMenu>> children = new ArrayList<>();
            parent.setChildren(children);
            for (SysMenu menu : childMenus) {
                TreeResponseData<SysMenu> child = new TreeResponseData<>();
                child.setId(menu.getId());
                child.setValue(menu.getId());
                child.setLabel(menu.getMenuName());
                child.setData(menu);
                children.add(child);
                createTree(child, menuMap, menu.getId());
            }
        }
    }
}
