package com.iscas.common.tools.sql;

import com.github.vertical_blank.sqlformatter.SqlFormatter;
import com.github.vertical_blank.sqlformatter.languages.Dialect;
import org.junit.jupiter.api.Test;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/6/26 13:31
 */
public class SqlFormatterTests {

    @Test
    public void test() {
        String sql2 = "CREATE OR REPLACE VIEW \"test\" as select \"id\", \"name\", \"age\" from \"user\" WHERE \"name\" = 'gwer'";
        System.out.println(SqlFormatter.of(Dialect.MySql).format(sql2));
    }
}
