package cn.ac.iscas.biz.common.service.impl;

import cn.ac.iscas.biz.common.mapper.AuditLogMapper;
import cn.ac.iscas.biz.common.model.AuditLog;
import cn.ac.iscas.biz.common.service.AuditLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/12 15:38
 */
@Service
public class AuditLogServiceImpl extends ServiceImpl<AuditLogMapper, AuditLog> implements AuditLogService {

    @Async
    @Override
    public void saveAsync(AuditLog auditLog) {
        save(auditLog);
    }
}
