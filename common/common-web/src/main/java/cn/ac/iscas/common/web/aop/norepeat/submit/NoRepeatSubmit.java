package cn.ac.iscas.common.web.aop.norepeat.submit;

import java.lang.annotation.*;

/**
 *
 * @author zhuquanwen
 * @date 2019/5/27 21:13
 */
@Retention(value = RetentionPolicy.RUNTIME)
@Target(value = {ElementType.METHOD, ElementType.TYPE})
@Documented
public @interface NoRepeatSubmit {

}
