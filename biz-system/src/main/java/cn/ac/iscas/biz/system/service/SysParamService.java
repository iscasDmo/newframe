package cn.ac.iscas.biz.system.service;

import cn.ac.iscas.biz.system.model.SysParam;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.table.TableResponse;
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
public interface SysParamService extends IService<SysParam> {

    TableHeaderResponse getHeader() throws BaseException;

    TableResponseData<SysParam> getData(TableSearchRequest request) throws ValidDataException;

    void insert(SysParam param) throws BaseException;

    void edit(SysParam param) throws BaseException;

    void batchDelete(List<Integer> ids);

     String getParamValue(String paramKey);
}
