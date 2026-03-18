package cn.ac.iscas.common.tools.core.net;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author zhuquanwen
 * @date 2021/8/27 9:49
 */
class UriUtilsTest {
    @Test
    void test() {
        UriUtils.UriInfo hostPort = UriUtils.getHostPort("http://www.baidu.com/a/b/c");
        System.out.println(hostPort);
        Assertions.assertNotNull(hostPort);
    }
}