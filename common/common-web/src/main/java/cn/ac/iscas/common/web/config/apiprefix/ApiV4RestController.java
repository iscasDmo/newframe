package cn.ac.iscas.common.web.config.apiprefix;

import org.springframework.web.bind.annotation.RestController;

import java.lang.annotation.*;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/11 16:38
 */
@RestController
@Documented
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ApiV4RestController {
}
