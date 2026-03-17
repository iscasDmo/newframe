package cn.ac.iscas.common.mybatis.model.mysql;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 *
 * @author zhuquanwen

 * @date 2021/5/30 15:35
 
 */
@Data
@Accessors(chain = true)
public class MysqlStatistic {
    private String schema;
    private String tableName;
    private String indexName;
    private String columnName;
    private Integer seq;
}
