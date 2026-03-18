package cn.ac.iscas.common.zeromq.tools.pubsub;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * 测试zeromq发布订阅模式
 *
 * @author zhuquanwen

 * @date 2021/1/16 11:23
 
 */
class ZeromqPubSubTests {

    @Test
    void test() throws InterruptedException {
        ZmqSub zmqSub = new ZmqSub(1, "127.0.0.1", 7111);
        new Thread(() -> {
            while (true) {
                byte[] recv = zmqSub.recv();
                String s = new String(recv);
                System.out.println(s);
                if ("END".equals(s)) {
                    break;
                }
            }
            zmqSub.close();
        }).start();
        ZmqPub zmqPub = new ZmqPub(1, 7111);
        Thread.sleep(1000);
        zmqPub.pushData("aaaa");
        Thread.sleep(1000);
        zmqPub.pushData("bbbb");
        Thread.sleep(1000);
        zmqPub.pushData("cccc");
        Thread.sleep(1000);
        zmqPub.pushData("dddd");
        Thread.sleep(1000);
        zmqPub.pushData("END");
        Thread.sleep(1000);
        zmqPub.close();
        Assertions.assertTrue(true);
    }
}
