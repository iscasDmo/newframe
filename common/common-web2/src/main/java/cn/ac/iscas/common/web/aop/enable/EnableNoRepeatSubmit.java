package cn.ac.iscas.common.web.aop.enable;

import cn.ac.iscas.common.web.config.norepeat.submit.NoRepeatSubmitLockType;
import cn.ac.iscas.common.web.config.norepeat.submit.NoRepeatSubmitLockTypeImportSelector;
import org.springframework.context.annotation.Import;

import java.lang.annotation.*;

/**
 *
 *
 * @author zhuquanwen
 * @date 2019/5/27 21:35
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(NoRepeatSubmitLockTypeImportSelector.class)
public @interface EnableNoRepeatSubmit {
    NoRepeatSubmitLockType lockType() default NoRepeatSubmitLockType.NONE;
}
