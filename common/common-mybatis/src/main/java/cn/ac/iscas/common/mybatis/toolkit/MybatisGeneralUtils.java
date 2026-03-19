package cn.ac.iscas.common.mybatis.toolkit;

import cn.ac.iscas.common.mybatis.mapper.common.DynamicMapper;
import org.apache.ibatis.mapping.Environment;
import org.apache.ibatis.session.*;
import org.apache.ibatis.transaction.TransactionFactory;
import org.apache.ibatis.transaction.jdbc.JdbcTransactionFactory;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 * mybatis工具类
 * 可以自定义sessionfactory,
 * 为了连接非配置文件内的数据库，
 * @author zhuquanwen

 * @date 2019/12/10 0010 下午 15:48
 
 */
@SuppressWarnings({"unused", "rawtypes"})
public class MybatisGeneralUtils {
    private MybatisGeneralUtils() {}
    private static final Map<String, SqlSessionFactory> SQL_SESSION_FACTORY_MAP = new ConcurrentHashMap<>();
    // 为每个 envId 维护专属的锁对象，避免使用全局字符串常量池对象
    private static final Map<String, Object> LOCK_MAP = new ConcurrentHashMap<>();

    public static SqlSessionFactory getSessionFactory(String envId, DataSource dataSource) {
        if (!SQL_SESSION_FACTORY_MAP.containsKey(envId)) {
            // 获取/创建当前 envId 专属的锁对象
            Object lock = LOCK_MAP.computeIfAbsent(envId, k -> new Object());
            synchronized (lock) {
                if (!SQL_SESSION_FACTORY_MAP.containsKey(envId)) {
                    Configuration configuration = new Configuration();
                    configuration.addMapper(DynamicMapper.class);
                    TransactionFactory transactionFactory = new JdbcTransactionFactory();
                    Environment environment = new Environment(envId, transactionFactory, dataSource);
                    configuration.setEnvironment(environment);
                    SqlSessionFactory sessionFactory = new SqlSessionFactoryBuilder().build(configuration);
                    SQL_SESSION_FACTORY_MAP.put(envId, sessionFactory);
                    return sessionFactory;
                }
            }
        }
        return SQL_SESSION_FACTORY_MAP.get(envId);
    }

    private static Map<String, String> createSqlMap(String sql) {
        Map<String, String> sqlMap = new HashMap<>(1);
        sqlMap.put("sql", sql);
        return sqlMap;
    }

    public static Map executeSearchOne(SqlSessionFactory sessionFactory, String sql) {
        try (SqlSession sqlSession = sessionFactory.openSession()) {
            Map<String, String> sqlMap = createSqlMap(sql);
            Map result;
            String method = "cn.ac.iscas.common.mybatis.mapper.common.DynamicMapper.selectOneBySql";
            result = sqlSession.selectOne(method, sqlMap);
            sqlSession.commit();
            return result;
        }
    }

    public static List<Map> executeSearch(SqlSessionFactory sessionFactory, String sql) {
        try (SqlSession sqlSession = sessionFactory.openSession()) {
            Map<String, String> sqlMap = createSqlMap(sql);
            List<Map> result;
            String method = "cn.ac.iscas.common.mybatis.mapper.common.DynamicMapper.selectBySql";
            result = sqlSession.selectList(method, sqlMap);
            sqlSession.commit();
            return result;
        }
    }

    public static void executeInsert(SqlSessionFactory sessionFactory, String sql) {
        try (SqlSession sqlSession = sessionFactory.openSession()) {
            Map<String, String> sqlMap = createSqlMap(sql);
            String method = "cn.ac.iscas.common.mybatis.mapper.common.DynamicMapper.insertBySql";
            sqlSession.insert(method, sqlMap);
            sqlSession.commit();
        }
    }

    public static void executeUpdate(SqlSessionFactory sessionFactory, String sql) {
        try (SqlSession sqlSession = sessionFactory.openSession()) {
            Map<String, String> sqlMap = createSqlMap(sql);
            String method = "cn.ac.iscas.common.mybatis.mapper.common.DynamicMapper.updateBySql";
            sqlSession.update(method, sqlMap);
            sqlSession.commit();
        }
    }

    public static void executeDelete(SqlSessionFactory sessionFactory, String sql) {
        try (SqlSession sqlSession = sessionFactory.openSession()) {
            Map<String, String> sqlMap = createSqlMap(sql);
            String method = "cn.ac.iscas.common.mybatis.mapper.common.DynamicMapper.deleteBySql";
            sqlSession.update(method, sqlMap);
            sqlSession.commit();
        }
    }


    /**
     * 批量提交
     * forceExecute 表示是否强制提交，sqls的size小于batchSize
     * */
    public static void executeBatch(SqlSessionFactory sessionFactory, List<String> sqls, int batchSize, boolean forceExecute) throws SQLException {
        if (sqls == null) {
            return;
        }
        if (sqls.size() < batchSize && !forceExecute) {
            return;
        }

        try (SqlSession sqlSession = sessionFactory.openSession()) {
            Connection conn = sqlSession.getConnection();
            conn.setAutoCommit(false);
            try (Statement statement = conn.createStatement()){
                for (String sql : sqls) {
                    statement.addBatch(sql);
                }
                statement.executeBatch();
                conn.commit();
                sqls.clear();
            } catch (Exception e) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    System.err.println(e.getMessage());
                }
                throw e;
            } finally {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException e) {
                    System.err.println(e.getMessage());
                }
            }
        }

    }

    /**
     * 批量提交
     * forceExecute 表示是否强制提交，sqls的size小于batchSize
     * 使用ExecutorType.Batch,效率应该没有executeBatch快
     * */
    public static void executeBatch2(SqlSessionFactory sessionFactory, List<String> sqls, int batchSize, boolean forceExecute) {
        SqlSession sqlSession;

        if (sqls == null) {
            return;
        }
        if (sqls.size() < batchSize && !forceExecute) {
            return;
        }

        sqlSession = sessionFactory.openSession(ExecutorType.BATCH, false);
        try {
            for (String sql : sqls) {
                String method = "cn.ac.iscas.common.mybatis.mapper.common.DynamicMapper.dynamicUpdate";
                Map<String, String> sqlMap = createSqlMap(sql);
                sqlSession.update(method, sqlMap);
            }
            sqlSession.commit();
            sqls.clear();
        } catch (Exception e) {
            try {
                sqlSession.rollback();
            } catch (Exception ex) {
                System.err.println(ex.getMessage());
            }
            throw e;
        } finally {
            try {
                sqlSession.close();
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }

    }

}
