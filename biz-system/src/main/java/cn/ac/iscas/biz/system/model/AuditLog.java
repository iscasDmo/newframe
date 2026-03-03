package cn.ac.iscas.biz.system.model;

import cn.ac.iscas.common.template.annotation.table.TbField;
import cn.ac.iscas.common.template.annotation.table.TbSetting;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/12 15:29
 */
@Data
@TableName("sys_access_audit_log")
@TbSetting(title = "审计日志")
public class AuditLog {
    /**
     * 主键ID
     * */
    @TableId(type = IdType.AUTO)
    @JsonSerialize(using = ToStringSerializer.class)
    @TbField(primaryKey = true, header = "id", field = "id", hidden = true)
    private Long id;

    /**
     * 链路ID
     * */
    @TbField(addable = false, editable = false)
    @Schema(description = "链路ID")
    private String traceId;

    /**
     * 用户ID
     * */
    @TbField(addable = false, editable = false, hidden = true)
    @Schema(description = "用户ID")
    private String userId;

    /**
     * 用户名
     * */
    @TbField(addable = false, editable = false)
    @Schema(description = "用户名")
    private String username;

    /**
     * 请求IP
     * */
    @TbField(addable = false, editable = false)
    @Schema(description = "请求IP")
    private String requestIp;

    /**
     * 请求URI
     * */
    @TbField(addable = false, editable = false)
    @Schema(description = "请求URI")
    private String requestUri;

    /**
     * 请求方法
     * */
    @TbField(addable = false, editable = false)
    @Schema(description = "请求方法")
    private String requestMethod;

    /**
     * 模块
     * */
    @TbField(addable = false, editable = false)
    @Schema(description = "模块")
    private String module;

    /**
     * 描述
     * */
    @TbField(addable = false, editable = false)
    @Schema(description = "描述")
    private String description;

    /**
     * UA信息
     * */
    @TbField(addable = false, editable = false)
    @Schema(description = "user-agent")
    private String userAgent;

    /**
     * 响应状态码
     * */
    @TbField(addable = false, editable = false)
    @Schema(description = "响应状态码")
    private Integer responseCode;

    /**
     * 响应耗时
     * */
    @JsonSerialize(using = ToStringSerializer.class)
    @TbField(addable = false, editable = false)
    @Schema(description = "响应耗时(毫秒)")
    private Long responseTime;

    /**
     * 异常信息
     * */
    @TbField(addable = false, editable = false)
    @Schema(description = "异常信息")
    private String errorMsg;

    /**
     * 创建时间
     * */
    @TbField(addable = false, editable = false)
    @Schema(description = "创建时间")
    private LocalDateTime createTime = LocalDateTime.now();

    /**
     * 创建日期（yyyy-MM-dd）
     * */
    @TbField(addable = false, editable = false)
    @Schema(description = "创建日期")
    private LocalDate createDate = LocalDate.now();
}
