package cn.ac.iscas.common.mybatis.config.db;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * @author DataDong
 * @date Create in 2018/9/13 15:25
 */
@Component
@Data
public class TableDefinitionConfig {
    @Value("${iscas.table.table-definition-table:xxtable_definition}")
    private String tableDefinitionTableName;
    @Value("${iscas.table.header-definition-table:xxcolumn_definition}")
    private String headerDefinitionTableName;
    @Value("${iscas.table.primary-key:id}")
    private String primaryKey = null;

}
