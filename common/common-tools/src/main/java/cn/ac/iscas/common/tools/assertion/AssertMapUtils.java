package cn.ac.iscas.common.tools.assertion;


import org.apache.commons.collections4.MapUtils;

import java.util.Map;
import java.util.Objects;

/**
 * Map断言
 *
 * @author zhuquanwen
 * @date 2020/3/14 17:29
 * 
 */
@SuppressWarnings({"unused", "rawtypes"})
public class AssertMapUtils {
    private AssertMapUtils(){}

    /**
     * 断言Map不是空，如果是空，抛出异常，msg为异常信息
     * 
     * @date 2020/3/14
     * @param map 待判断map
     * @param msg 错误描述
     */
    public static void assertMapNotNull(Map map, String msg) {
        commonAssertMap(Objects.isNull(map), msg);
    }
    
    /**
     * 断言Map是空，如果不是空，抛出异常，msg为异常信息
     * 
     * @date 2020/3/14
     * @param map 待判断map
     * @param msg 错误描述
     */
    public static void assertMapNull(Map map, String msg) {
        commonAssertMap(map != null, msg);
    }

    /**
     * 断言Map不是空Map，如果是空Map，抛出异常，msg为异常信息
     * 
     * @date 2020/3/14
     * @param map 待判断map
     * @param msg 错误描述
     */
    public static void assertMapNotEmpty(Map map, String msg) {
        commonAssertMap(MapUtils.isEmpty(map), msg);
    }

    /**
     * 断言Map是空Map，如果不是空Map，抛出异常，msg为异常信息
     * 
     * @date 2020/3/14
     * @param map 待判断map
     * @param msg 错误描述
     */
    public static void assertMapEmpty(Map map, String msg) {
        commonAssertMap(MapUtils.isNotEmpty(map), msg);
    }

    private static void commonAssertMap(boolean map, String msg) {
        if (map) {
            throw new AssertRuntimeException(msg);
        }
    }
}
