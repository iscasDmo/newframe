package cn.ac.iscas.biz.system.service;

import cn.ac.iscas.biz.system.controller.UserController;
import cn.ac.iscas.biz.system.model.SysRole;
import cn.ac.iscas.biz.system.model.SysUser;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.view.table.ComboboxData;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.table.TableResponse;
import cn.ac.iscas.common.template.view.table.TableSearchRequest;
import com.baomidou.mybatisplus.extension.service.IService;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 用户表 服务类
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-02-10
 */
public interface SysUserService extends IService<SysUser> {

    TableHeaderResponse getHeader() throws BaseException;

    List<ComboboxData<SysRole>> roleCombobox();

    TableResponse<SysUser> search(TableSearchRequest request, Boolean withDeleted) throws ValidDataException;

    void addUser(SysUser user) throws BaseException;

    void editUser(SysUser user) throws BaseException;

    void batchDelete(List<Serializable> ids) throws ValidDataException;

    void changePwd(UserController.ChangePwdDto changePwdDto) throws ValidDataException;

    void restoreDatas(List<Serializable> ids);
}
