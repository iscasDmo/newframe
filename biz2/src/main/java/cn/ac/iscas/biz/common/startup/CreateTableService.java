package cn.ac.iscas.biz.common.startup;

import cn.ac.iscas.biz.common.mapper.AuditLogMapper;
import cn.ac.iscas.biz.common.model.AuditLog;
import cn.ac.iscas.common.tools.core.date.DateFormatSafeUtils;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


import java.util.Date;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/22 14:17
 */
@Component
@Slf4j
public class CreateTableService implements CommandLineRunner {
    @Autowired
    private AuditLogMapper auditLogMapper;

    @Override
    public void run(String... args) {
        TableInfo tableInfo = TableInfoHelper.getTableInfo(AuditLog.class);
        String oriTableName = tableInfo.getTableName();
        String yyyyMm = DateFormatSafeUtils.format(new Date(), "yyyy_MM");
        try {
            auditLogMapper.createAuditLogTable(oriTableName, yyyyMm);
        } catch (Exception e) {
//            log.warn(e.getMessage(), e);
        }
    }
}
