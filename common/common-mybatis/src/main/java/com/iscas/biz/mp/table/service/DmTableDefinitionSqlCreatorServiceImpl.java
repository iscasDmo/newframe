package com.iscas.biz.mp.table.service;


import com.iscas.biz.mp.table.service.interfaces.ITableDefinitionSqlCreatorService;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/11 15:30
 */
public class DmTableDefinitionSqlCreatorServiceImpl implements ITableDefinitionSqlCreatorService {
    @Override
    public String getTableByIdentifySql() {
        return "SELECT * FROM ${tableDefinitionTableName} WHERE TABLEIDENTITY = #{tableIdentity} AND ROWNUM < 2 ";
    }

    @Override
    public String getHeaderByIdentifySql() {
        return "SELECT * FROM ${columnDefinitionTableName} WHERE TABLEIDENTITY = #{tableIdentity} ORDER BY (SEQUENCE+'0')";
    }

    @Override
    public String getRefTableSql() {
        return "SELECT ${id} as \"id\",${value} as \"value\" FROM ${tableName} ORDER BY id";
    }

    @Override
    public String getTableColumnsSql() {
        throw new UnsupportedOperationException("达梦数据库暂不支持getTableColumns操作");
    }

    @Override
    public String sql() {
        return "${sql}";
    }

    @Override
    public String saveDataSql() {
        return sql();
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
}
