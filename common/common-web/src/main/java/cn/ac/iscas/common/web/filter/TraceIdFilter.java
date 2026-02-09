package cn.ac.iscas.common.web.filter;

import cn.ac.iscas.common.web.config.Constants;
import cn.ac.iscas.common.web.util.TraceIdUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.support.RequestContextUtils;

import java.io.IOException;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/12 14:50
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class TraceIdFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String traceId = (String) request.getAttribute(Constants.TRACE_ID_HEADER);
        if (traceId == null || traceId.isBlank()) {
            traceId = TraceIdUtils.generateAndBindTraceId();
        } else {
            // 绑定上游传递的traceId
//            TraceIdUtils.TRACE_ID_THREAD_LOCAL.set(traceId);
            MDC.put(Constants.TRACE_ID, traceId);
        }
        // 将traceId写入响应头，便于前端/下游获取
        response.setHeader(Constants.TRACE_ID_HEADER, traceId);
        try {
            filterChain.doFilter(request, response);
        } finally {
            TraceIdUtils.removeTraceId();
        }
    }
}
