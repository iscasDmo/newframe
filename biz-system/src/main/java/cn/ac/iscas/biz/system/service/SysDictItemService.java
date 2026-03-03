package cn.ac.iscas.biz.system.service;

import cn.ac.iscas.biz.system.model.SysDictItem;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.table.TableResponse;
import cn.ac.iscas.common.template.view.table.TableResponseData;
import cn.ac.iscas.common.template.view.table.TableSearchRequest;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-03-03
 */
public interface SysDictItemService extends IService<SysDictItem> {

    TableHeaderResponse getHeader() throws BaseException;

    TableResponseData<SysDictItem> getData(TableSearchRequest request, String dictType) throws ValidDataException;

    void add(SysDictItem dictItem) throws BaseException;

    void edit(SysDictItem dictItem) throws BaseException;

    void deleteData(List<Integer> ids);

    List<SysDictItem> getDictItem(String dictType);
}
