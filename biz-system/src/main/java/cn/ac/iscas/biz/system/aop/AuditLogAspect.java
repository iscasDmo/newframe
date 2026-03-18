package cn.ac.iscas.biz.system.aop;

import cn.ac.iscas.biz.system.model.AuditLog;
import cn.ac.iscas.biz.system.service.AuditLogService;
import cn.ac.iscas.common.tools.exception.ExceptionUtils;
import cn.ac.iscas.common.web.config.Constants;
import cn.ac.iscas.common.web.util.SpringUtils;
import cn.dev33.satoken.stp.StpUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/12 15:54
 */

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class AuditLogAspect {

    private final AuditLogService auditLogService;

    @Around("@annotation(auditLogRecord)")
    public Object around(ProceedingJoinPoint joinPoint, AuditLogRecord auditLogRecord) throws Throwable {
        // 获取请求上下文
        HttpServletRequest request = SpringUtils.getRequest();
        AuditLog auditLog = new AuditLog();
        long startTime = System.currentTimeMillis();

        try {
            // 填充基础请求信息
            fillRequestInfo(auditLog, request, auditLogRecord, joinPoint);

            // 执行目标方法（核心业务逻辑）
            Object result = joinPoint.proceed();

            // 填充响应成功信息
            fillSuccessResponse(auditLog, result, startTime);

            // 保存日志
            saveAuditLog(auditLog);

            return result;
        } catch (Exception e) {
            // 填充异常信息
            fillErrorResponse(auditLog, e, startTime);

            // 保存异常日志
            saveAuditLog(auditLog);

            throw e;
        }
    }

    // 填充请求基础信息
    private void fillRequestInfo(AuditLog auditLog, HttpServletRequest request, AuditLogRecord auditLogRecord, ProceedingJoinPoint joinPoint) {
        // 链路ID（可替换为SkyWalking/TraceId）
//        auditLog.setTraceId((String) request.getAttribute(Constants.TRACE_ID_HEADER));
        auditLog.setTraceId(MDC.get(Constants.TRACE_ID));
        // 模块
        auditLog.setModule(auditLogRecord.module());
        // 描述
        auditLog.setDescription(auditLogRecord.value());
        // 请求IP（兼容反向代理场景）
        String ip = SpringUtils.getRemoteAddr();
        auditLog.setRequestIp(ip);
        // 请求URI/方法
        auditLog.setRequestUri(request.getRequestURI());
        auditLog.setRequestMethod(request.getMethod());
        // UA信息
        auditLog.setUserAgent(request.getHeader("User-Agent"));
        // 用户信息
        fillUserInfo(auditLog, request);
        // 创建时间
        auditLog.setCreateTime(LocalDateTime.now());
        // 创建日期
        auditLog.setCreateDate(LocalDate.now());
    }

    // 填充成功响应信息
    private void fillSuccessResponse(AuditLog auditLog, Object result, long startTime) {
        auditLog.setResponseCode(200);
        auditLog.setResponseTime(System.currentTimeMillis() - startTime);
    }

    // 填充异常响应信息
    private void fillErrorResponse(AuditLog auditLog, Exception e, long startTime) {
        auditLog.setResponseCode(500);
        auditLog.setResponseTime(System.currentTimeMillis() - startTime);
        auditLog.setErrorMsg(ExceptionUtils.getExceptionInfo(e));
    }

    // 填充用户信息（需根据实际认证方式实现，如JWT/Spring Security）
    private void fillUserInfo(AuditLog auditLog, HttpServletRequest request) {
        Object loginId = StpUtil.getLoginId();
        if (Objects.nonNull(loginId)) {
            auditLog.setUsername(loginId.toString());
        }
        // 示例：从Header获取Token，解析用户信息
//        String token = request.getHeader("Authorization");
//        if (StrUtil.isNotBlank(token)) {
//            // 自定义解析逻辑：parseToken(token)
//            auditLog.setUserId("10001");
//            auditLog.setUserName("admin");
//        } else {
//            auditLog.setUserId(null);
//            auditLog.setUserName("anonymous");
//        }
    }


    // 保存日志（建议异步+批量插入，提升性能）
    private void saveAuditLog(AuditLog auditLog) {
        auditLogService.saveAsync(auditLog);
    }
}
