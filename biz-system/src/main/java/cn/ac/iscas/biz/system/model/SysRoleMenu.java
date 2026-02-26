package cn.ac.iscas.biz.system.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 角色菜单关联表
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-02-10
 */
@Getter
@Setter
@ToString
@TableName("sys_role_menu")
@Schema(name = "SysRoleMenu", description = "角色菜单关联表")
@Accessors(chain = true)
public class SysRoleMenu implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @Schema(description = "主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 角色ID
     */
    @Schema(description = "角色ID")
    private Integer roleId;

    /**
     * 菜单ID（含按钮）
     */
    @Schema(description = "菜单ID（含按钮）")
    private Integer menuId;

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
}
