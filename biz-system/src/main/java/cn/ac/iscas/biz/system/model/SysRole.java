package cn.ac.iscas.biz.system.model;

import cn.ac.iscas.common.template.annotation.table.TbField;
import cn.ac.iscas.common.template.annotation.table.TbFieldRule;
import cn.ac.iscas.common.template.annotation.table.TbSetting;
import cn.ac.iscas.common.template.view.table.TableFieldType;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 角色表
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-02-10
 */
@Getter
@Setter
@ToString
@TableName("sys_role")
@Schema(name = "SysRole", description = "角色表")
@TbSetting(title = "角色表")
public class SysRole implements Serializable {

    /**
     * 角色ID
     */
    @Schema(description = "角色ID")
    @TableId(value = "id", type = IdType.AUTO)
    @TbField(primaryKey = true, header = "id", field = "id", hidden = true)
    private Integer id;

    /**
     * 角色名称
     */
    @Schema(description = "角色名称")
    @TbField(rule = @TbFieldRule(required = true))
    private String roleName;

    /**
     * 角色标识（Sa-Token权限标识，如：admin、user）
     */
    @Schema(description = "角色标识（Sa-Token权限标识，如：admin、user）")
    @TbField(editable = false, field = "角色标识",rule = @TbFieldRule(required = true))
    private String roleCode;

    /**
     * 角色描述
     */
    @Schema(description = "角色描述")
    @TbField
    private String description;

    /**
     * 排序
     */
    @TbField(type = TableFieldType.number)
    @Schema(description = "排序")
    private Integer sort;

    /**
     * 状态 1-正常 0-禁用
     */
    @TbField(type = TableFieldType.select, option = "{\"1\":\"正常\",\"0\":\"禁用\"}")
    @Schema(description = "状态 1-正常 0-禁用")
    private Byte status;

    /**
     * 逻辑删除 0-未删 1-已删
     */
    @TbField(hidden = true, editable = false, addable = false)
    @Schema(description = "逻辑删除 0-未删 1-已删")
    @TableLogic
    private Byte deleted;

    /**
     * 创建时间
     */
    @TbField(editable = false, addable = false)
    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TbField(editable = false, addable = false)
    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
