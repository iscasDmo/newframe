package cn.ac.iscas.biz.common.service;

import cn.ac.iscas.biz.common.model.AuditLog;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/12 15:37
 */

public interface AuditLogService extends IService<AuditLog> {
    void saveAsync(AuditLog auditLog);
    String getTableName();
}
