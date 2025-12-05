package cn.ac.iscas.common.mybatis.test.db1.model;

import cn.ac.iscas.common.template.annotation.table.TbField;
import cn.ac.iscas.common.template.annotation.table.TbSetting;
import cn.ac.iscas.common.template.view.table.TableFieldType;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/4 16:04
 */
@Getter
@Setter
@ToString
//@TableName("mysql_table2")
@Schema(name = "DemoTable2", description = "")
@TbSetting(title = "测试表2")
public class MysqlTable2 {
    @TableId(value = "id", type = IdType.AUTO)
    @TbField(primaryKey = true, header = "id", field = "id")
    private Integer id;

    @Schema(description = "名称")
    @TbField
    private String name;

    @Schema(description = "名称")
    @TbField
    private Integer age;

    @Schema(description = "孩子")
    @TbField(type = TableFieldType.select, selectUrl = "/test/mysqlTable2/children")
    private String children;
}
