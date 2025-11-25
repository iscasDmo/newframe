package cn.ac.iscas.common.mybatis.extension.aop.pagination;

import com.baomidou.dynamic.datasource.toolkit.DynamicDataSourceContextHolder;
import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.apache.ibatis.executor.Executor;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.session.ResultHandler;
import org.apache.ibatis.session.RowBounds;
import org.springframework.util.StringUtils;

import java.util.Map;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/24 11:00
 */

public class DynamicPaginationInnerInterceptor extends PaginationInnerInterceptor {
    private Map<String, DbType> dbTypeMap;
    private String defaultDsName;

    public DynamicPaginationInnerInterceptor(Map<String, DbType> dbTypeMap, String defaultDsName) {
        this.dbTypeMap = dbTypeMap;
        this.defaultDsName = defaultDsName;
    }
//    @Override
//    public DbType getDbType() {
//        // 获取当前正在使用的数据源名称
//        String currentDataSource = DynamicDataSourceContextHolder.peek();
//        // 如果当前没有指定数据源，使用默认数据源
//        if (currentDataSource == null || currentDataSource.isEmpty()) {
//            currentDataSource = defaultDsName;
//        }
//        // 根据数据源名称获取对应的数据库类型
//        DbType dbType = dbTypeMap.get(currentDataSource);
//        // 如果找不到匹配的，使用默认类型
//        return dbType != null ? dbType : super.getDbType();
//    }


    @Override
    public void beforeQuery(Executor executor, MappedStatement ms, Object parameter, RowBounds rowBounds, ResultHandler resultHandler, BoundSql boundSql) {
        String dsName = DynamicDataSourceContextHolder.peek();
        dsName = StringUtils.hasText(dsName) ? dsName : defaultDsName;
        DbType dbType = dbTypeMap.get(dsName);
        DbType lastDbType = super.getDbType();
        if (dbType != null) {
            super.setDbType(dbType);
        }
        try {
            super.beforeQuery(executor, ms, parameter, rowBounds, resultHandler, boundSql);
        } finally {
            super.setDbType(lastDbType);
        }
    }


}
