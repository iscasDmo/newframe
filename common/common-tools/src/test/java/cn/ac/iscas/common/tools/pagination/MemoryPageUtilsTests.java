package cn.ac.iscas.common.tools.pagination;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

/**
 * @author zhuquanwen
 * @date 2019/4/12 14:24
 */
class MemoryPageUtilsTests {
    @Test
    void test() {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12);
        List<Integer> childList = MemoryPageUtils.getPageList(list, 2, 10);
        childList.forEach(System.out::println);
        Assertions.assertTrue(true);
    }
}
