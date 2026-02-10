package cn.ac.iscas.biz.system.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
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
public class SysMenu implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 菜单ID
     */
    @Schema(description = "菜单ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 父菜单ID（0为顶级菜单）
     */
    @Schema(description = "父菜单ID（0为顶级菜单）")
    private Long parentId;

    /**
     * 菜单名称
     */
    @Schema(description = "菜单名称")
    private String menuName;

    /**
     * 菜单类型 1-目录 2-菜单 3-按钮
     */
    @Schema(description = "菜单类型 1-目录 2-菜单 3-按钮")
    private Byte menuType;

    /**
     * 路由路径
     */
    @Schema(description = "路由路径")
    private String path;

    /**
     * 前端组件路径
     */
    @Schema(description = "前端组件路径")
    private String component;

    /**
     * 权限标识（Sa-Token权限校验用，如：sys:user:list）
     */
    @Schema(description = "权限标识（Sa-Token权限校验用，如：sys:user:list）")
    private String perms;

    /**
     * 菜单图标
     */
    @Schema(description = "菜单图标")
    private String icon;

    /**
     * 排序
     */
    @Schema(description = "排序")
    private Integer sort;

    /**
     * 状态 1-正常 0-禁用
     */
    @Schema(description = "状态 1-正常 0-禁用")
    private Byte status;

    /**
     * 逻辑删除 0-未删 1-已删
     */
    @Schema(description = "逻辑删除 0-未删 1-已删")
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
