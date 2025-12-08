package cn.ac.iscas.common.mybatis.mapwrapper.uppercase;

import org.apache.ibatis.reflection.MetaObject;
import org.apache.ibatis.reflection.wrapper.ObjectWrapper;
import org.apache.ibatis.reflection.wrapper.ObjectWrapperFactory;

import java.util.Map;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/12 8:56
 */
public class UppercaseMapWrapperFactory implements ObjectWrapperFactory {
    @Override
    public boolean hasWrapperFor(Object object) {
        return object != null && object instanceof Map;
    }

    @Override
    public ObjectWrapper getWrapperFor(MetaObject metaObject, Object object) {
        return new MapKeyUppercaseWrapper(metaObject, (Map) object);
    }
}
