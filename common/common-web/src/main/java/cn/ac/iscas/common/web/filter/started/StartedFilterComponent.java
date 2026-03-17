package cn.ac.iscas.common.web.filter.started;

import org.springframework.stereotype.Component;

import java.lang.annotation.*;

/**
 *
 *
 * @author zhuquanwen

 * @date 2020/4/21 13:53

 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Component
public @interface StartedFilterComponent {
    int order() default Integer.MAX_VALUE;
}
