package cn.ac.iscas.common.mybatis.toolkit;

import com.baomidou.mybatisplus.annotation.DbType;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/24 11:13
 */

public class DbTypeUtils {
    private DbTypeUtils() {}

    // 驱动类名与数据库类型的映射
    private static final Map<String, DbType> DRIVER_CLASS_MAPPING = new HashMap<>();
    // JDBC URL模式与数据库类型的映射
    private static final Map<Pattern, DbType> URL_PATTERN_MAPPING = new HashMap<>();

    static {
        // 初始化驱动类名映射
        DRIVER_CLASS_MAPPING.put("com.mysql.cj.jdbc.Driver", DbType.MYSQL);
        DRIVER_CLASS_MAPPING.put("com.mysql.jdbc.Driver", DbType.MYSQL);
        DRIVER_CLASS_MAPPING.put("dm.jdbc.driver.DmDriver", DbType.DM);
        DRIVER_CLASS_MAPPING.put("oracle.jdbc.driver.OracleDriver", DbType.ORACLE);
        DRIVER_CLASS_MAPPING.put("oracle.jdbc.OracleDriver", DbType.ORACLE);
        DRIVER_CLASS_MAPPING.put("org.postgresql.Driver", DbType.POSTGRE_SQL);
        DRIVER_CLASS_MAPPING.put("com.microsoft.sqlserver.jdbc.SQLServerDriver", DbType.SQL_SERVER);
        DRIVER_CLASS_MAPPING.put("com.ibm.db2.jcc.DB2Driver", DbType.DB2);
        DRIVER_CLASS_MAPPING.put("org.h2.Driver", DbType.H2);
        DRIVER_CLASS_MAPPING.put("org.sqlite.JDBC", DbType.SQLITE);
        DRIVER_CLASS_MAPPING.put("org.mariadb.jdbc.Driver", DbType.MARIADB);
        DRIVER_CLASS_MAPPING.put("com.shentong.jdbc.STDriver", DbType.OSCAR);

        // 初始化URL模式映射
        URL_PATTERN_MAPPING.put(Pattern.compile("^jdbc(:p6spy)?:mysql:"), DbType.MYSQL);
        URL_PATTERN_MAPPING.put(Pattern.compile("^jdbc(:p6spy)?:dm:"), DbType.DM);
        URL_PATTERN_MAPPING.put(Pattern.compile("^jdbc(:p6spy)?:oracle:"), DbType.ORACLE);
        URL_PATTERN_MAPPING.put(Pattern.compile("^jdbc(:p6spy)?:postgresql:"), DbType.POSTGRE_SQL);
        URL_PATTERN_MAPPING.put(Pattern.compile("^jdbc(:p6spy)?:sqlserver:"), DbType.SQL_SERVER);
        URL_PATTERN_MAPPING.put(Pattern.compile("^jdbc(:p6spy)?:db2:"), DbType.DB2);
        URL_PATTERN_MAPPING.put(Pattern.compile("^jdbc(:p6spy)?:h2:"), DbType.H2);
        URL_PATTERN_MAPPING.put(Pattern.compile("^jdbc(:p6spy)?:sqlite:"), DbType.SQLITE);
        URL_PATTERN_MAPPING.put(Pattern.compile("^jdbc(:p6spy)?:mariadb:"), DbType.MARIADB);
        URL_PATTERN_MAPPING.put(Pattern.compile("^jdbc(:p6spy)?:oscar:"), DbType.OSCAR);
    }

    /**
     * 根据JDBC驱动类名判断数据库类型
     *
     * @param driverClassName JDBC驱动类全名
     * @return 数据库类型枚举
     */
    public static DbType getDatabaseTypeByDriverClass(String driverClassName) {
        return Optional.ofNullable(driverClassName)
                .map(String::trim)
                .map(DRIVER_CLASS_MAPPING::get)
                .orElse(DbType.OTHER);
    }

    /**
     * 根据JDBC URL判断数据库类型
     *
     * @param jdbcUrl JDBC连接URL
     * @return 数据库类型枚举
     */
    public static DbType getDatabaseTypeByUrl(String jdbcUrl) {
        if (jdbcUrl == null || jdbcUrl.trim().isEmpty()) {
            return DbType.OTHER;
        }

        String url = jdbcUrl.trim().toLowerCase();
        for (Map.Entry<Pattern, DbType> entry : URL_PATTERN_MAPPING.entrySet()) {
            if (entry.getKey().matcher(url).find()) {
                return entry.getValue();
            }
        }

        return DbType.OTHER;
    }

    /**
     * 获取数据库类型的显示名称
     *
     * @param databaseType 数据库类型枚举
     * @return 显示名称
     */
    public static String getDatabaseDisplayName(DbType databaseType) {
        return databaseType.getDesc();
    }


}
