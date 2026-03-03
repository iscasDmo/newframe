package cn.ac.iscas.biz.system.service;

import cn.ac.iscas.biz.system.model.SysDictType;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.table.TableResponseData;
import cn.ac.iscas.common.template.view.table.TableSearchRequest;
import com.baomidou.mybatisplus.extension.service.IService;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-03-03
 */
public interface SysDictTypeService extends IService<SysDictType> {

    TableHeaderResponse getHeader() throws BaseException;

    TableResponseData<SysDictType> getData(TableSearchRequest request) throws ValidDataException;

    void saveData(SysDictType dictType) throws BaseException;

    void editData(SysDictType dictType) throws BaseException;

    void deleteByIds(List<Integer> ids);
}
