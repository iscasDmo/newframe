package cn.ac.iscas.common.mybatis.table.service.creator;

/**
 * TableDefinition的SQL拼接的接口
 *
 * @author zhuquanwen
 * @date 2021/12/2 13:52
 *
 */
public interface ITableDefinitionSqlCreatorService {
    /**
     * 获取表信息
     *
     * @date 2022/4/17
     * @return java.lang.String
     */
    String getTableByIdentifySql();

    /**
     * 获取表头
     *
     * @date 2022/4/17
     * @return java.lang.String
     */
    String getHeaderByIdentifySql();

    /**
     * 获取关联表
     *
     * @date 2022/4/17
     * @return java.lang.String
     */
    String getRefTableSql();

    /**
     * 获取列信息
     *
     * @date 2022/4/17
     * @return java.lang.String
     */
    String getTableColumnsSql();

    /**
     * sql
     *
     * @date 2022/4/17
     * @return java.lang.String
     */
    String sql();

    /**
     * 保存数据
     *
     * @date 2022/4/17
     * @return java.lang.String
     */
    String saveDataSql();

    /**
     * 删除惧
     *
     * @date 2022/4/17
     * @return java.lang.String
     */
    String deleteDataSql();

    /**
     * 批量删除
     *
     * @date 2022/4/17
     * @return java.lang.String
     */
    String batchDeleteDataSql();

    /**
     * getCountByFieldSql
     *
     * @date 2022/4/17
     * @return java.lang.String
     */
    String getCountByFieldSql();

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
