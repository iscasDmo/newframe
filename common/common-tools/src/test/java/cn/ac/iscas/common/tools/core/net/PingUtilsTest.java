package cn.ac.iscas.common.tools.core.net;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * 健康检测工具类测试
 *
 * @author zhuquanwen
 * @date 2021/8/26 15:56
 */
class PingUtilsTest {
    @Test
    void testHostConnectable() {
        boolean hostConnectable = PingUtils.isHostConnectable("172.16.10.155", 8280, 200);
        System.out.println(hostConnectable);
        Assertions.assertTrue(hostConnectable);
    }

    @Test
    void testHostReachable() {
        boolean isHostReachable = PingUtils.isHostReachable("192.168.50.49", 1000);
        System.out.println(isHostReachable);
        Assertions.assertTrue(isHostReachable);
    }

}