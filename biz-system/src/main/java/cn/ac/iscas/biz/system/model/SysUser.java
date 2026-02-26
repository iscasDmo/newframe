package cn.ac.iscas.biz.system.model;

import cn.ac.iscas.common.template.annotation.table.TbField;
import cn.ac.iscas.common.template.annotation.table.TbFieldRule;
import cn.ac.iscas.common.template.annotation.table.TbSetting;
import cn.ac.iscas.common.template.view.table.TableFieldType;
import cn.ac.iscas.common.template.view.table.TableSearchType;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 用户表
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-02-10
 */
@Getter
@Setter
@ToString
@TableName("sys_user")
@Schema(name = "SysUser", description = "用户表")
@TbSetting(title = "用户表")
public class SysUser implements Serializable {

    /**
     * 用户ID
     */
    @Schema(description = "用户ID")
    @TableId(value = "id", type = IdType.AUTO)
    @TbField(primaryKey = true, header = "id", field = "id", hidden = true)
    private Integer id;

    /**
     * 用户名（登录账号）
     */
    @Schema(description = "用户名（登录账号）")
    @TbField(header = "用户名", search = true, searchType = TableSearchType.like, rule = @TbFieldRule(required = true))
    private String username;

    /**
     * 密码（加密存储BCrypt）
     */
    @Schema(description = "密码（加密存储BCrypt）")
    @TbField(header = "密码", editable = false, rule = @TbFieldRule(required = true))
    private String password;

    /**
     * 角色
     */
    @Schema(description = "角色")
    @TbField(header = "角色", type = TableFieldType.multiSelect, selectUrl = "/apis/v1/users/role-combobox")
    @TableField(exist = false)
    private List<Integer> roles;

    /**
     * 用户昵称
     */
    @Schema(description = "用户昵称")
    @TbField
    private String nickname;

    /**
     * 真实姓名
     */
    @Schema(description = "真实姓名")
    @TbField
    private String realName;

    /**
     * 头像地址
     */
    @Schema(description = "头像地址")
    @TbField
    private String avatar;

    /**
     * 邮箱
     */
    @Schema(description = "邮箱")
    @TbField(rule = @TbFieldRule(reg = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"))
    private String email;

    /**
     * 手机号
     */
    @Schema(description = "手机号")
    @TbField(rule = @TbFieldRule(reg = "^1[3-9]\\d{9}$"))
    private String phone;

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
    @TableLogic(value = "0", delval = "1")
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
