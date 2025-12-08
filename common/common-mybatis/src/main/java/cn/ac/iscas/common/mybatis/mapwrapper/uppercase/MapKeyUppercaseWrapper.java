package cn.ac.iscas.common.mybatis.mapwrapper.uppercase;

import org.apache.ibatis.reflection.MetaObject;
import org.apache.ibatis.reflection.wrapper.MapWrapper;

import java.util.Map;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/12 8:55
 */
public class MapKeyUppercaseWrapper extends MapWrapper {
    public MapKeyUppercaseWrapper(MetaObject metaObject, Map<String, Object> map) {
        super(metaObject, map);
    }

    @Override
    public String findProperty(String name, boolean useCamelCaseMapping) {
        return name == null ? "" : name.toUpperCase();
    }
}
