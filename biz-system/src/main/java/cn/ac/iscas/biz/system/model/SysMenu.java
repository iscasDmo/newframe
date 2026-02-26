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
 * 菜单权限表（含目录、菜单、按钮）
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-02-10
 */
@Getter
@Setter
@ToString
@TableName("sys_menu")
@Schema(name = "SysMenu", description = "菜单权限表（含目录、菜单、按钮）")
@TbSetting(title = "菜单表")
public class SysMenu implements Serializable {

    /**
     * 菜单ID
     */
    @Schema(description = "菜单ID")
    @TableId(value = "id", type = IdType.AUTO)
    @TbField(primaryKey = true, header = "id", field = "id", hidden = true)
    private Integer id;

    /**
     * 父菜单ID（0为顶级菜单）
     */
    @Schema(description = "父菜单ID（0为顶级菜单）")
    @TbField(header = "父级菜单", editable = false, rule = @TbFieldRule(required = true))
    private Integer parentId;

    /**
     * 菜单名称
     */
    @Schema(description = "菜单名称")
    @TbField(rule = @TbFieldRule(required = true))
    private String menuName;

    /**
     * 菜单类型 1-目录 2-菜单 3-按钮
     */
    @Schema(description = "菜单类型 1-目录 2-菜单 3-按钮")
    @TbField(type = TableFieldType.select, option = "{\"1\":\"目录\",\"2\":\"菜单\",\"3\":\"按钮\"}")
    private Byte menuType;

    /**
     * 路由路径
     */
    @Schema(description = "路由路径")
    @TbField
    private String path;

    /**
     * 前端组件标识
     */
    @Schema(description = "前端组件标识")
    @TbField
    private String component;

    /**
     * 权限标识（Sa-Token权限校验用，如：sys:user:list）
     */
    @Schema(description = "权限标识（Sa-Token权限校验用，如：sys:user:list）")
    @TbField(header = "权限标识")
    private String perms;

    /**
     * 菜单图标
     */
    @Schema(description = "菜单图标")
    @TbField
    private String icon;

    /**
     * 排序
     */
    @Schema(description = "排序")
    @TbField
    private Integer sort;

    /**
     * 状态 1-正常 0-禁用
     */
    @Schema(description = "状态 1-正常 0-禁用")
    @TbField(type = TableFieldType.select, option = "{\"1\":\"正常\",\"0\":\"禁用\"}")
    private Byte status;

    /**
     * 逻辑删除 0-未删 1-已删
     */
    @Schema(description = "逻辑删除 0-未删 1-已删")
    @TableLogic
    private Byte deleted;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
