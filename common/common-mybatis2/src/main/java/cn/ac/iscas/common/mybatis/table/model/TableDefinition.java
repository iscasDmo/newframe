package cn.ac.iscas.common.mybatis.table.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @author DataDong
 * @date Create in 2018/9/11 8:59
 */
@Data
@TableName
public class TableDefinition {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String tableIdentity;
    private String title;
    private String tableName;
    private String sqlStatement;
    private Boolean checkbox = false;
    private String backInfo;
    private String frontInfo;
    private String viewType;
    private Boolean cellEditable = false;
    private String primaryKey;
}
