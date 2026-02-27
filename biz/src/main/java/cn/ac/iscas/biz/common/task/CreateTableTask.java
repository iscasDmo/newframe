package cn.ac.iscas.biz.common.task;

import cn.ac.iscas.biz.common.mapper.AuditLogMapper;
import cn.ac.iscas.biz.common.model.AuditLog;
import cn.ac.iscas.biz.common.service.AuditLogService;
import cn.ac.iscas.common.tools.core.date.DateFormatSafeUtils;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/22 14:04
 */
@Component
public class CreateTableTask {
    @Autowired
    private AuditLogMapper auditLogMapper;

    @Scheduled(cron = "0 0 3 L * ?")
    public void createAuditLogTable() {
        TableInfo tableInfo = TableInfoHelper.getTableInfo(AuditLog.class);
        String oriTableName = tableInfo.getTableName();
        String yyyyMm = DateFormatSafeUtils.format(new Date(System.currentTimeMillis() + 2 * 24 * 3600 * 1000L), "yyyy_MM");
        auditLogMapper.createAuditLogTable(oriTableName, yyyyMm);
    }
}
