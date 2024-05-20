package com.iscas.biz.mp.config.db;

import org.mybatis.spring.transaction.SpringManagedTransaction;
import org.springframework.jdbc.datasource.DataSourceUtils;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/5/17 15:52
 */
public class MyManagedTransaction extends SpringManagedTransaction {
    DataSource dataSource;
    ConcurrentHashMap<String, Connection> map = new ConcurrentHashMap<>();

    public MyManagedTransaction(DataSource dataSource) {
        super(dataSource);
        this.dataSource = dataSource;
    }

    @Override
    public Connection getConnection() throws SQLException {
        String key = DbContextHolder.getDbType();

        // 如果key为空，使用默认数据源（第一个数据源）
        if (Objects.isNull(key) && dataSource instanceof DynamicDataSource dynamicDataSource) {
            Map<Object, DataSource> resolvedDataSources = dynamicDataSource.getResolvedDataSources();
            key = (String) resolvedDataSources.entrySet().iterator().next().getKey();
        }

        if (map.containsKey(key)) {
            return map.get(key);
        }
        Connection con = dataSource.getConnection();
        map.put(key, con);
        return con;
    }

    @Override
    public void close() throws SQLException {
        for (Connection conn : map.values()) {
            DataSourceUtils.releaseConnection(conn, this.dataSource);
        }
    }
}
