package cn.ac.iscas.common.mybatis.table.mapper;

import cn.ac.iscas.common.mybatis.table.TableDefinitionSqlContext;
import cn.ac.iscas.common.mybatis.table.model.ColumnDefinition;
import cn.ac.iscas.common.mybatis.table.model.TableDefinition;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/2 18:48
 */
@Repository
public interface TableDefinitionMapper extends BaseMapper<TableDefinition> {
    @SelectProvider(method = "getTableByIdentify", type = TableDefinitionSqlContext.class)
    TableDefinition getTableByIdentify(@Param("tableDefinitionTableName") String tableDefinitionTableName, @Param("tableIdentity") String tableIdentity);

    @SelectProvider(method = "getHeaderByIdentify", type = TableDefinitionSqlContext.class)
    List<ColumnDefinition> getHeaderByIdentify(@Param("columnDefinitionTableName") String columnDefinitionTableName, @Param("tableIdentity") String tableIdentity);

    @SelectProvider(method = "getRefTable", type = TableDefinitionSqlContext.class)
    List<Map<String, Object>> getRefTable(@Param("tableName") String tableName,
                                          @Param("relValueColumn") String relValueColumn,
                                          @Param("refLabelColumn") String refLabelColumn);

    @SelectProvider(method = "getDataBySql", type = TableDefinitionSqlContext.class)
    List<Map<String, Object>> getDataBySql(@Param("sql") String sql, @Param("param") Map<String, Object> param);

    @SelectProvider(method = "getCountBySql", type = TableDefinitionSqlContext.class)
    int getCountBySql(@Param("sql") String sql, @Param("param") Map<String, Object> param);

    @SelectProvider(method = "getTableColumns", type = TableDefinitionSqlContext.class)
    List<String> getTableColumns(@Param("tableName") String tableName);

    @InsertProvider(method = "saveData", type = TableDefinitionSqlContext.class)
    @Options(useGeneratedKeys = true, keyProperty = "param.id")
    int saveData(@Param("sql") String sql, @Param("param") Map<String, Object> param);

    @UpdateProvider(method = "updateData", type = TableDefinitionSqlContext.class)
    int updateData(@Param("sql") String sql, @Param("param") Map<String, Object> param);

    @DeleteProvider(method = "deleteData", type = TableDefinitionSqlContext.class)
    int deleteData(@Param("tableName") String tableName, @Param("primaryKey") String primaryKey, @Param("value") Object value);

    @DeleteProvider(method = "batchDeleteData", type = TableDefinitionSqlContext.class)
    int batchDeleteData(@Param("tableName") String tableName, @Param("primaryKey") String primaryKey, @Param("ids") List<Object> ids);

    @SelectProvider(method = "getCountByField", type = TableDefinitionSqlContext.class)
    int getCountByField(@Param("selectSql") String selectSql, @Param("field") String field, @Param("fieldValue") Object fieldValue);
}
