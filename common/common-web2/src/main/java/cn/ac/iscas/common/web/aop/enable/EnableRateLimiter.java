package cn.ac.iscas.common.web.aop.enable;

import cn.ac.iscas.common.web.config.ratelimiter.RateLimiterConfig;
import org.springframework.context.annotation.Import;

import java.lang.annotation.*;

/**
 * 开启限流注解
 *
 * @author zhuquanwen
 * @date 2018/7/18 11:27
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(RateLimiterConfig.class)
public @interface EnableRateLimiter {

}
