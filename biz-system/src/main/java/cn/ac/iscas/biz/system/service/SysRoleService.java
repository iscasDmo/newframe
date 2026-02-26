package cn.ac.iscas.biz.system.service;

import cn.ac.iscas.biz.system.model.SysMenu;
import cn.ac.iscas.biz.system.model.SysRole;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.table.TableResponse;
import cn.ac.iscas.common.template.view.table.TableSearchRequest;
import cn.ac.iscas.common.template.view.tree.TreeResponseData;
import com.baomidou.mybatisplus.extension.service.IService;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 角色表 服务类
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-02-10
 */
public interface SysRoleService extends IService<SysRole> {

    TableHeaderResponse getHeader() throws BaseException;

    TableResponse<SysRole> search(TableSearchRequest request, Boolean withDeleted) throws ValidDataException;

    void saveRole(SysRole sysRole) throws BaseException;

    void editData(SysRole sysRole) throws BaseException;

    void batchDeleteData(List<Serializable> ids) throws ValidDataException;

    void restoreDatas(List<Serializable> ids);

    TreeResponseData<SysMenu> getMenuTree(Integer roleId);

    void updateMenus(TreeResponseData<SysMenu> treeResponseData, Integer roleId);
}
