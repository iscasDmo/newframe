package cn.ac.iscas.common.web.config.apiprefix;

import org.springframework.web.bind.annotation.RestController;

import java.lang.annotation.*;

/**

 *
 * @author zhuquanwen
 * @date 2022/12/29 9:08
 */
@RestController
@Documented
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ApiV1RestController {
}
