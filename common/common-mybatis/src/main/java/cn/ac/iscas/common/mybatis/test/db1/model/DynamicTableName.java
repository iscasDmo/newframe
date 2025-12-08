package cn.ac.iscas.common.mybatis.test.db1.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/25 14:12
 */
@TableName("dynamic_table_name")
@Data
public class DynamicTableName {
    @TableId(type = IdType.AUTO)
    private Integer id;

    private String name;
}
