package cn.ac.iscas.common.mybatis.table.service.creator.impl;


import cn.ac.iscas.common.mybatis.table.service.creator.ITableDefinitionSqlCreatorService;

/**
 * @author zhuquanwen
 * @date 2023/12/11 15:30
 */
public class DmTableDefinitionSqlCreatorServiceImpl implements ITableDefinitionSqlCreatorService {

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
        return String.format(dataSql + " LIMIT %d,%d", (pageSize * (pageNumber - 1)), pageSize);
    }

}
