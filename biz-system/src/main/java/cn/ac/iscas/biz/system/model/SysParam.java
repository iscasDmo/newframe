package cn.ac.iscas.biz.system.model;

import cn.ac.iscas.common.template.annotation.table.TbField;
import cn.ac.iscas.common.template.annotation.table.TbFieldRule;
import cn.ac.iscas.common.template.annotation.table.TbSetting;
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
@TableName("sys_param")
@Schema(name = "SysParam", description = "参数管理")
@TbSetting(title = "参数管理")
public class SysParam implements Serializable {

    @Schema(description = "参数ID")
    @TableId(value = "id", type = IdType.AUTO)
    @TbField(primaryKey = true, header = "id", field = "id", hidden = true)
    private Integer id;

    @TbField(search = true, searchType = TableSearchType.like, rule = @TbFieldRule(required = true))
    @Schema(description = "参数名称")
    private String paramName;

    @TbField
    @Schema(description = "参数key")
    private String paramKey;

    @TbField
    @Schema(description = "参数值")
    private String paramValue;

    @Schema(description = "参数类型")
    private String paramType;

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

    @TbField
    @Schema(description = "参数描述")
    private String paramDesc;
}
