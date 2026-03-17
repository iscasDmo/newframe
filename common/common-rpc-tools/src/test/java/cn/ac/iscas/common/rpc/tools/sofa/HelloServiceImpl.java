package cn.ac.iscas.common.rpc.tools.sofa;

/**
 *
 * @author zhuquanwen

 * @date 2020/11/20 11:06

 */
public class HelloServiceImpl implements HelloService {

    public String sayHello(String name) {
        return "hello " + name;
    }
}
