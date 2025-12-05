package cn.ac.iscas.common.mybatis.table.service.creator.impl;


import cn.ac.iscas.common.mybatis.table.service.creator.ITableDefinitionSqlCreatorService;

/**
 * mysql xxtable的sql拼接实现
 *
 * @author zhuquanwen
 * @date 2021/12/2 13:53
 * 
 */
public class MysqlTableDefinitionSqlCreatorServiceImpl implements ITableDefinitionSqlCreatorService {
    @Override
    public String getTableByIdentifySql() {
        return "SELECT * FROM ${tableDefinitionTableName} WHERE `tableIdentity` = #{tableIdentity} LIMIT 0,1 ";
    }

    @Override
    public String getHeaderByIdentifySql() {
        return "SELECT * FROM ${columnDefinitionTableName} WHERE `tableIdentity` = #{tableIdentity} ORDER BY sequence";
    }

    @Override
    public String getRefTableSql() {
        return "SELECT ${refValueColumn} as value, ${refLabelColumn} as label FROM ${tableName} ORDER BY ${refValueColumn}";
    }

    @Override
    public String getTableColumnsSql() {
        return "SELECT COLUMN_NAME from INFORMATION_SCHEMA.columns where TABLE_NAME = #{tableName} AND TABLE_SCHEMA = (select database())";
    }

    @Override
    public String sql() {
        return "${sql}";
    }

    @Override
    public String saveDataSql() {
        return sql() + ";SELECT @@Identity";
    }

    @Override
    public String deleteDataSql() {
        return "delete from ${tableName} where  ${primaryKey} = #{value}";
    }

    @Override
    public String batchDeleteDataSql() {
        return "<script>delete from ${tableName} where  ${primaryKey} in <foreach collection=\"ids\" index=\"index\" item=\"item\" open=\"(\" close=\")\" separator=\",\">  " +
                "     #{item}       " +
                "        </foreach></script>  ";
    }

    @Override
    public String getCountByFieldSql() {
        return "SELECT COUNT(${field}) AS COUNT from (${selectSql}) t where t.${field} = #{fieldValue}";
    }

    @Override
    public String pageSql(String dataSql, int pageNumber, int pageSize) {
        return String.format(dataSql + " LIMIT %d,%d", (pageSize * (pageNumber - 1)), pageSize);
    }

}
