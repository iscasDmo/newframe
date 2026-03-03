package cn.ac.iscas.biz.system.service;

import cn.ac.iscas.biz.system.model.AuditLog;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.table.TableResponseData;
import cn.ac.iscas.common.template.view.table.TableSearchRequest;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/12 15:37
 */

public interface AuditLogService extends IService<AuditLog> {
    void saveAsync(AuditLog auditLog);
    String getTableName();

    TableHeaderResponse getHeader() throws BaseException;

    TableResponseData<AuditLog> searchData(TableSearchRequest request, String time) throws ValidDataException;
}
