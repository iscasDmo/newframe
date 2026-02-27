package cn.ac.iscas.common.rpc.tools.sofa;

import cn.ac.iscas.common.rpc.tools.sofa.client.SofaRpcClientUtils;
import cn.ac.iscas.common.rpc.tools.sofa.server.SofaRpcServerUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2020/11/20 11:41
 * @since jdk1.8
 */
public class SofaRpcCallTests {
    @BeforeEach
    public void before() {
        SofaRpcServerUtils.simpleExport(HelloService.class, new HelloServiceImpl(), 2345);
    }

    @Test
    public void testCall() {
        HelloService helloService = SofaRpcClientUtils.getSimpleInstance(HelloService.class, "127.0.0.1", 2345);
        String result = helloService.sayHello("zqw");
        System.out.println(result);
    }
}
