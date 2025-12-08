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
