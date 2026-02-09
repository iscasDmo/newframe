package cn.ac.iscas.biz.common.service.impl;

import cn.ac.iscas.biz.common.mapper.AuditLogMapper;
import cn.ac.iscas.biz.common.model.AuditLog;
import cn.ac.iscas.biz.common.service.AuditLogService;
import cn.ac.iscas.common.mybatis.extension.aop.DynamicTableNameHolder;
import cn.ac.iscas.common.tools.core.date.DateFormatSafeUtils;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Date;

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
        try {
            DynamicTableNameHolder.set(getTableName());
            save(auditLog);
        } finally {
            DynamicTableNameHolder.remove();
        }
    }

    @Override
    public String getTableName() {
        TableInfo tableInfo = TableInfoHelper.getTableInfo(AuditLog.class);
        String tableName = tableInfo.getTableName();
        tableName += "_" + DateFormatSafeUtils.format(new Date(), "yyyy_MM");
        return tableName;
    }
}
