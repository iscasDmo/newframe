package cn.ac.iscas.common.mybatis.config.enable;

import org.springframework.context.annotation.Conditional;

import java.lang.annotation.*;

/**
 *
 * @author zhuquanwen
 * @date 2022/3/26
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Conditional(OnQuartz.class)
public @interface ConditionalOnQuartz {
}