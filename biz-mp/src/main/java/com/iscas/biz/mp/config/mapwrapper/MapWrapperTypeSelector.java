package com.iscas.biz.mp.config.mapwrapper;

import com.iscas.biz.mp.aop.enable.EnableMapWrapperFactory;
import com.iscas.biz.mp.config.mapwrapper.defaults.DefaultMapWrapperConfiguration;
import com.iscas.biz.mp.config.mapwrapper.hump.HumpMapWrapperConfiguration;
import com.iscas.biz.mp.config.mapwrapper.lowercase.LowercaseMapWrapperConfiguration;
import com.iscas.biz.mp.config.mapwrapper.uppercase.UppercaseMapWrapperConfiguration;
import com.iscas.templet.exception.BaseRuntimeException;
import org.springframework.context.annotation.ImportSelector;
import org.springframework.core.annotation.AnnotationAttributes;
import org.springframework.core.type.AnnotationMetadata;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/12 8:45
 */
public class MapWrapperTypeSelector implements ImportSelector {
    @Override
    public String[] selectImports(AnnotationMetadata importingClassMetadata) {
        AnnotationAttributes attributes = AnnotationAttributes.fromMap(importingClassMetadata
                .getAnnotationAttributes(EnableMapWrapperFactory.class.getName(), false));
        assert attributes != null;
        MapWrapperType pushType = attributes.getEnum("type");
        return switch (pushType) {
            case DEFAULT -> new String[] {DefaultMapWrapperConfiguration.class.getName()};
            case LOWERCASE -> new String[] {LowercaseMapWrapperConfiguration.class.getName()};
            case UPPERCASE -> new String[] {UppercaseMapWrapperConfiguration.class.getName()};
            case HUMP -> new String[] {HumpMapWrapperConfiguration.class.getName()};
            //noinspection UnnecessaryDefault
            default -> throw new BaseRuntimeException("不支持的mapwrapper类型，仅支持DEFAULT、LOWERCASE、UPPERCASE、HUMP");
        };
    }
}
