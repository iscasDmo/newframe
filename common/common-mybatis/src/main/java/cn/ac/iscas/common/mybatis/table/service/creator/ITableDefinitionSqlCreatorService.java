package cn.ac.iscas.common.mybatis.table.service.creator;

/**
 * TableDefinition的SQL拼接的接口
 *
 *
 * @author zhuquanwen
 * @date 2021/12/2 13:52
 *
 */
public interface ITableDefinitionSqlCreatorService {


    /**
     * 获取关联表
     *
     * @date 2022/4/17
     * @return java.lang.String
     */
    String getRefTableSql();


    /**
     * sql
     *
     * @date 2022/4/17
     * @return java.lang.String
     */
    String sql();

    /**
     * 分页查询
     *
     * @date 2025/12/5
     * @param dataSql 查询数据的SQL
     * @param pageNumber 页码
     * @param pageSize 每页数量
     * @return java.lang.String
     */
    String pageSql(String dataSql, int pageNumber, int pageSize);

}
