package cn.ac.iscas.common.mybatis.mapwrapper;


import cn.ac.iscas.common.mybatis.config.enable.EnableMapWrapperFactory;
import cn.ac.iscas.common.mybatis.mapwrapper.defaults.DefaultMapWrapperConfiguration;
import cn.ac.iscas.common.mybatis.mapwrapper.hump.HumpMapWrapperConfiguration;
import cn.ac.iscas.common.mybatis.mapwrapper.lowercase.LowercaseMapWrapperConfiguration;
import cn.ac.iscas.common.mybatis.mapwrapper.uppercase.UppercaseMapWrapperConfiguration;
import cn.ac.iscas.common.template.exception.BaseRuntimeException;
import org.springframework.context.annotation.ImportSelector;
import org.springframework.core.annotation.AnnotationAttributes;
import org.springframework.core.type.AnnotationMetadata;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/12 8:45
 */
//@ConditionalOnMybatis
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
