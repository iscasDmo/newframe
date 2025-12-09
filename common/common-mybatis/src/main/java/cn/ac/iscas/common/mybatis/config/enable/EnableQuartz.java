package cn.ac.iscas.common.mybatis.config.enable;

import cn.ac.iscas.common.mybatis.config.quartz.QuartzDataSourceConfig;
import org.springframework.context.annotation.Import;

import java.lang.annotation.*;

/**
 * @author zhuquanwen
 * @date 2022/3/26 9:26
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(QuartzDataSourceConfig.class)
public @interface EnableQuartz {
}
