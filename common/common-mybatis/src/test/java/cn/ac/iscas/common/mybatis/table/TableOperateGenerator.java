package cn.ac.iscas.common.mybatis.table;

import cn.ac.iscas.common.mybatis.table.service.TableDefinitionService;
import cn.ac.iscas.common.mybatis.test.db1.model.MysqlTable1;
import cn.ac.iscas.common.mybatis.toolkit.JdbcUtils;
import cn.ac.iscas.common.template.exception.HeaderException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/3 14:02
 */

class TableOperateGenerator {
    private String driverClassName = "com.mysql.cj.jdbc.Driver";
    private String jdbcUrl = "jdbc:mysql://localhost:3306/newframe?useSSL=false";
    private String username = "root";
    private String password = "root";


    @Test
    void insertTableDefinition() throws SQLException, ClassNotFoundException, HeaderException {
        try (Connection connection = JdbcUtils.getConnection(driverClassName, jdbcUrl, username, password)) {
            new TableDefinitionService().convertAnnotationToTableDefinition(MysqlTable1.class, connection,
                    "xxtable_definition", "xxcolumn_definition");
        }
        Assertions.assertTrue(true);
    }

}
