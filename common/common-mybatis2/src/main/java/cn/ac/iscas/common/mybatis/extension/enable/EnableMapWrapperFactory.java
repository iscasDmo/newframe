package cn.ac.iscas.common.mybatis.extension.enable;

import cn.ac.iscas.common.mybatis.mapwrapper.MapWrapperType;
import cn.ac.iscas.common.mybatis.mapwrapper.MapWrapperTypeSelector;
import org.springframework.context.annotation.Import;

import java.lang.annotation.*;

/**
 * 允许设置 mybatis返回map结构时的key的方式
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/12 8:35
 */
@Documented
@Target(value = ElementType.TYPE)
@Retention(value = RetentionPolicy.RUNTIME)
@Import(MapWrapperTypeSelector.class)
public @interface EnableMapWrapperFactory {
    MapWrapperType type() default MapWrapperType.DEFAULT;
}
