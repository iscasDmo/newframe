package cn.ac.iscas.common.web.util;

import cn.ac.iscas.common.web.config.Constants;
import cn.hutool.core.util.IdUtil;
import org.slf4j.MDC;

/**
 * 跟踪ID工具类
 * @author zhuquanwen
 * @date 2025/12/12 14:48
 */

public class TraceIdUtils {
    private TraceIdUtils() {}

    // ThreadLocal存储当前线程的traceId
//    public static final ThreadLocal<String> TRACE_ID_THREAD_LOCAL = new ThreadLocal<>();


    /**
     * 生成并绑定traceId到当前线程
     */
    public static String generateAndBindTraceId() {
        String traceId = IdUtil.fastUUID();
//        TRACE_ID_THREAD_LOCAL.set(traceId);
        MDC.put(Constants.TRACE_ID, traceId);
        return traceId;
    }


    /**
     * 从当前线程获取traceId
     */
    public static String getTraceId() {
//        String traceId = TRACE_ID_THREAD_LOCAL.get();
        String traceId = MDC.get(Constants.TRACE_ID);
        return traceId == null ? "UNKNOWN" : traceId;
    }
    /**
     * 清除当前线程的traceId（防止内存泄漏）
     */
    public static void removeTraceId() {
//        TRACE_ID_THREAD_LOCAL.remove();
        MDC.remove(Constants.TRACE_ID);
    }

}
