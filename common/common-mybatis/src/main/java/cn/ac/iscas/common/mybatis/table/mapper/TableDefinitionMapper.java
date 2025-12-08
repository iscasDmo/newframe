package cn.ac.iscas.common.mybatis.table.mapper;

import cn.ac.iscas.common.mybatis.table.TableDefinitionSqlContext;
import cn.ac.iscas.common.mybatis.table.model.TableDefinition;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;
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

    @SelectProvider(method = "getRefTableSql", type = TableDefinitionSqlContext.class)
    List<Map<String, Object>> getRefTable(@Param("tableName") String tableName,
                                          @Param("relValueColumn") String relValueColumn,
                                          @Param("refLabelColumn") String refLabelColumn);

    @SelectProvider(method = "getDataBySql", type = TableDefinitionSqlContext.class)
    List<Map<String, Object>> getDataBySql(@Param("sql") String sql, @Param("param") Map<String, Object> param);

    @SelectProvider(method = "getCountBySql", type = TableDefinitionSqlContext.class)
    int getCountBySql(@Param("sql") String sql, @Param("param") Map<String, Object> param);

}
