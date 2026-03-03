package cn.ac.iscas.biz.system.service.impl;

import cn.ac.iscas.biz.system.mapper.AuditLogMapper;
import cn.ac.iscas.biz.system.model.AuditLog;
import cn.ac.iscas.biz.system.service.AuditLogService;
import cn.ac.iscas.common.mybatis.extension.aop.DynamicTableNameHolder;
import cn.ac.iscas.common.mybatis.table.service.TableDefinitionService;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.table.TableResponseData;
import cn.ac.iscas.common.template.view.table.TableSearchRequest;
import cn.ac.iscas.common.tools.core.date.DateFormatSafeUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/12 15:38
 */
@Service
@RequiredArgsConstructor
public class AuditLogServiceImpl extends ServiceImpl<AuditLogMapper, AuditLog> implements AuditLogService {
    private final TableDefinitionService tableDefinitionService;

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

    @Override
    public TableHeaderResponse getHeader() throws BaseException {
        return tableDefinitionService.getTableHeader(AuditLog.class, false);
    }

    @Override
    public TableResponseData<AuditLog> searchData(TableSearchRequest request, String time) throws ValidDataException {
        TableInfo tableInfo = TableInfoHelper.getTableInfo(AuditLog.class);
        String tableName = tableInfo.getTableName();
        tableName += "_" + time;
        Integer pageSize = request.getPageSize();
        Integer pageNumber = request.getPageNumber();
        try {
            DynamicTableNameHolder.set(tableName);
            IPage<AuditLog> page = new Page<>(pageNumber, pageSize);
            page = page(page);
            return TableResponseData.wrapper(page.getTotal(), page.getRecords());
        } finally {
            DynamicTableNameHolder.remove();
        }


//        try {
//            DynamicTableNameHolder.set(tableName);
//            return tableDefinitionService.searchData(AuditLog.class, request, null, null);
//        } finally {
//            DynamicTableNameHolder.remove();
//        }


    }
}
