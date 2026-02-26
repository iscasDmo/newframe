package cn.ac.iscas.common.mybatis.table.service.creator.impl;


import cn.ac.iscas.common.mybatis.table.service.creator.TableDefinitionSqlCreatorService;
import org.springframework.stereotype.Component;

/**
 * oracle xxtable的sql拼接实现
 *
 * 注意，神州通用数据库需要将xxtable 和xxcolumn中配置的对应数据库的表名和列明字段为大写
 *
 * @author zhuquanwen
 * @date 2021/12/2 13:53
 * 
 */
@Component("oracleTableDefinitionSqlCreatorServiceImpl")
public class OracleTableDefinitionSqlCreatorServiceImpl implements TableDefinitionSqlCreatorService {

    @Override
    public String getRefTableSql() {
        return "SELECT ${refValueColumn} as value, ${refLabelColumn} as label FROM ${tableName} ORDER BY ${refValueColumn}";
    }

    @Override
    public String sql() {
        return "${sql}";
    }

    @Override
    public String pageSql(String dataSql, int pageNumber, int pageSize) {
        String str = "SELECT * FROM (SELECT ROWNUM AS rowno, t.*\n" +
                "\n" +
                "\tFROM (@sql@) t\n" +
                "\n" +
                "         WHERE ROWNUM <= @end@) table_alias\n" +
                "\n" +
                " WHERE table_alias.rowno >= @start@";
        int s = (pageNumber - 1) * pageSize + 1;
        int e = pageNumber * pageSize;
        return str.replace("@sql@", dataSql)
                .replace("@start@", String.valueOf(s))
                .replace("@end@", String.valueOf(e));
    }

}
