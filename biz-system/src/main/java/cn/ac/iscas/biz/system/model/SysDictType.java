package cn.ac.iscas.biz.system.model;

import cn.ac.iscas.common.template.annotation.table.TbField;
import cn.ac.iscas.common.template.annotation.table.TbFieldRule;
import cn.ac.iscas.common.template.annotation.table.TbSetting;
import cn.ac.iscas.common.template.view.table.TableFieldType;
import cn.ac.iscas.common.template.view.table.TableSearchType;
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
 * @author zhuquanwen
 * @since 2026-03-03
 */
@Getter
@Setter
@ToString
@TableName("sys_dict_type")
@Schema(name = "字典类型")
@TbSetting(title = "字典类型")
public class SysDictType implements Serializable {

    @TableId(value = "id", type = IdType.AUTO)
    @TbField(primaryKey = true, header = "id", field = "id", hidden = true)
    private Integer id;

    @TbField(type = TableFieldType.select, option = "{\"业务类\":\"业务类\",\"系统类\":\"系统类\"}")
    @Schema(description = "字典类别")
    private String dictType;

    @TbField
    @Schema(description = "字典类型")
    private String dictDataType;

    @TbField
    @Schema(description = "字典名称")
    private String dictLabel;

    @TbField
    @Schema(description = "字典描述")
    private String dictDesc;

    @TbField(addable = false, editable = false)
    @Schema(description = "创建人")
    private String createBy;

    @TbField(addable = false, editable = false)
    @Schema(description = "创建时间")
    private String createTime;

    @TbField(addable = false, editable = false)
    @Schema(description = "修改人")
    private String updateBy;

    @TbField(addable = false, editable = false)
    @Schema(description = "修改时间")
    private String updateTime;
}
