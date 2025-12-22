package cn.ac.iscas.biz.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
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
public class AuditLog {
    /**
     * 主键ID
     * */
    @TableId(type = IdType.AUTO)
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /**
     * 链路ID
     * */
    private String traceId;

    /**
     * 用户ID
     * */
    private String userId;

    /**
     * 用户名
     * */
    private String username;

    /**
     * 请求IP
     * */
    private String requestIp;

    /**
     * 请求URI
     * */
    private String requestUri;

    /**
     * 请求方法
     * */
    private String requestMethod;

    /**
     * 模块
     * */
    private String module;

    /**
     * 描述
     * */
    private String description;

    /**
     * UA信息
     * */
    private String userAgent;

    /**
     * 响应状态码
     * */
    private Integer responseCode;

    /**
     * 响应耗时
     * */
    @JsonSerialize(using = ToStringSerializer.class)
    private Long responseTime;

    /**
     * 异常信息
     * */
    private String errorMsg;

    /**
     * 创建时间
     * */
    private LocalDateTime createTime = LocalDateTime.now();

    /**
     * 创建日期（yyyy-MM-dd）
     * */
    private LocalDate createDate = LocalDate.now();
}
