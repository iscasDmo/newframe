package cn.ac.iscas.biz.system.service;

import cn.ac.iscas.biz.system.model.SysMenu;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.tree.TreeResponseData;
import com.baomidou.mybatisplus.extension.service.IService;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 菜单权限表（含目录、菜单、按钮） 服务类
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-02-10
 */
public interface SysMenuService extends IService<SysMenu> {

    TreeResponseData<SysMenu> getMenuTree(Boolean withDeleted);

    TableHeaderResponse getHeader() throws BaseException;

    void addMenu(SysMenu menu) throws BaseException;

    void editMenu(SysMenu menu) throws BaseException;

    void deleteNode(List<Serializable> menuIds);

    void restoreDatas(List<Serializable> ids);
}
