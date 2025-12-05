package cn.ac.iscas.common.mybatis.test.db1.model;

import cn.ac.iscas.common.template.annotation.table.TbField;
import cn.ac.iscas.common.template.annotation.table.TbSetting;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author zqw
 * @since 2025-11-21
 */
@Getter
@Setter
@ToString
@TableName("mysql_table1")
@Schema(name = "DemoTable1", description = "")
@TbSetting(title = "测试表1")
public class MysqlTable1 implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    @TbField(primaryKey = true, header = "id", field = "id")
    private Integer id;

    @Schema(description = "名称")
    @TbField
    private String name;
}
