package cn.ac.iscas.biz.system.aop;

import java.lang.annotation.*;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/15 14:10
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
public @interface AuditLogRecord {
    /**
     * 描述
     * */
    String value() default "";

    /**
     * 模块
     * */
    String module() default "";
}
