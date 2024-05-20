package com.iscas.biz.mp.config.db;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.ibatis.session.TransactionIsolationLevel;
import org.apache.ibatis.transaction.Transaction;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.datasource.ConnectionHolder;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * atomikos在springboot3.x以后不可用了，所以废弃多数据源事务切换
 * <p>多数据源事务处理<p/>
 * <p>参考：<a href="https://blog.csdn.net/gaoshili001/article/details/79378902">https://blog.csdn.net/gaoshili001/article/details/79378902</a><p/>
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2021/5/20 15:40
 * @since jdk1.8
 */
@SuppressWarnings("FieldMayBeFinal")
@Slf4j
public class MultiDataSourceTransaction_back implements Transaction {

    private final DataSource dataSource;

    private ConcurrentMap<String, Pair<Connection, Boolean>> connectionMap = new ConcurrentHashMap<>();
    private boolean autoCommit;

    private TransactionIsolationLevel level;


    public MultiDataSourceTransaction_back(DataSource dataSource) {
        this(dataSource, null , false);
    }

    public MultiDataSourceTransaction_back(DataSource dataSource, TransactionIsolationLevel level, boolean autoCommit) {
        this.dataSource = dataSource;
        this.autoCommit = autoCommit;
        this.level = level;
    }

    @Override
    public Connection getConnection() throws SQLException {

        String databaseIdentification = DbContextHolder.getDbType();
        // 如果databaseIdentification为空，使用默认数据源（第一个数据源）
        if (Objects.isNull(databaseIdentification) && dataSource instanceof DynamicDataSource dynamicDataSource) {
            Map<Object, DataSource> resolvedDataSources = dynamicDataSource.getResolvedDataSources();
            databaseIdentification = (String) resolvedDataSources.entrySet().iterator().next().getKey();
        }

        //获取数据源
        if (!this.connectionMap.containsKey(databaseIdentification)) {
            try {
                Connection conn = this.dataSource.getConnection();
                if (level != null) {
                    conn.setTransactionIsolation(level.getLevel());
                }
                conn.setAutoCommit(autoCommit);
                boolean isConnectionTransactional = DataSourceUtils.isConnectionTransactional(conn, this.dataSource);
                connectionMap.put(databaseIdentification, Pair.of(conn, isConnectionTransactional));
            } catch (SQLException ex) {
                throw new CannotGetJdbcConnectionException("Could bot get JDBC otherConnection", ex);
            }
        }
        return this.connectionMap.get(databaseIdentification).getLeft();
    }


    @Override
    public void commit() throws SQLException {
        for (Pair<Connection, Boolean> pair : connectionMap.values()) {
            Connection connection = pair.getLeft();
            Boolean isConnectionTransactional = pair.getRight();
            if (connection != null /*&& isConnectionTransactional*/ && !connection.getAutoCommit()) {
                connection.commit();
            }
        }
    }

    @Override
    public void rollback() throws SQLException {
        if (log.isDebugEnabled()) {
            log.debug("Rolling back JDBC Connection [" + connectionMap + "]");
        }
        for (Pair<Connection, Boolean> pair : connectionMap.values()) {
            Connection connection = pair.getKey();
            Boolean isConnectionTransactional = pair.getValue();
            if (connection != null /*&& isConnectionTransactional*/ && !connection.getAutoCommit()) {
                connection.rollback();
            }
        }
    }

    @Override
    public void close() throws SQLException {
        for (Pair<Connection, Boolean> pair : connectionMap.values()) {
            DataSourceUtils.releaseConnection(pair.getKey(), this.dataSource);
        }
    }

    @Override
    public Integer getTimeout() throws SQLException {
        ConnectionHolder holder = (ConnectionHolder) TransactionSynchronizationManager.getResource(this.dataSource);
        return holder != null && holder.hasTimeout() ? holder.getTimeToLiveInSeconds() : null;
    }


}


