package cn.ac.iscas.common.tools.core.collection;

import cn.hutool.core.map.MapUtil;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Map;

/**
 * Map扩展工具测试
 *
 * @author zhuquanwen

 * @date 2019/5/23 9:42
 
 */
class MapRaiseUtilsTests {

    @Test
    void test1() {
        System.out.println("------- MapRaiseUtils.convertToHump begin---------");
        Map<Object, Object> map = MapUtil.builder().put("a_param", 1)
                .put("b_param", 2).build();
        map = MapRaiseUtils.convertToHump(map);
        System.out.println(map);
        System.out.println("------- MapRaiseUtils.convertToHump end---------");
        Assertions.assertNotNull(map);
    }
}
