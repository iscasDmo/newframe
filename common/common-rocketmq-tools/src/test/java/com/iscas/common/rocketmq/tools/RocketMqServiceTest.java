package com.iscas.common.rocketmq.tools;

import com.iscas.common.rocketmq.tools.consumer.RocketMqLitePullConsumerService;
import com.iscas.common.rocketmq.tools.consumer.RocketMqPushConsumerService;
import com.iscas.common.rocketmq.tools.producer.RocketMqProducerService;
import org.apache.rocketmq.client.producer.SendResult;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2021/6/25 15:34
 * @since jdk1.8
 */
public class RocketMqServiceTest {

    /**
     * 普通批量发送
     * */
    @Test
    public void test() throws Exception {
        // 模拟电力系统主干电网
        RocketMqProducerService rocketMqProducerService = new RocketMqProducerService("pg_dl_zgdw",
                "localhost:9876", 5000);
        List<String> msgs = Stream.of(1, 2, 3, 4, 5)
                .map(i -> "msg" + i)
                .collect(Collectors.toList());
        // 模拟tag 电压
        List<SendResult> results = rocketMqProducerService.send("topic_dl_zgdw", "tag_dy", msgs);
        System.out.println(results);

        RocketMqPushConsumerService rocketMqPushConsumerService = new RocketMqPushConsumerService("cg_dl_topic_dl_zgdw_tag_dy",
                "localhost:9876", "topic_dl_zgdw", "tag_dy", false);
        rocketMqPushConsumerService.push(message ->
                System.out.println(Thread.currentThread().getName() + "--" + new String(message.getBody())));
        TimeUnit.SECONDS.sleep(5);

    }

    /**
     * 顺序批量发送
     * */
    @Test
    public void test2() throws Exception {
        // 模拟电力系统汽车电站
        RocketMqProducerService rocketMqProducerService = new RocketMqProducerService("pg_dl_qcdz",
                "172.16.10.169:9876", 5000);
        List<String> msgs = Stream.of(1, 2, 3, 4, 5)
                .map(i -> "msg" + i)
                .collect(Collectors.toList());
        List<String> msgs2 = Stream.of(6, 7, 8, 9, 10)
                .map(i -> "msg" + i)
                .collect(Collectors.toList());
        // 模拟tag 电压
        List<SendResult> results = rocketMqProducerService.send("topic_dl_gcdz", "tag_dy", msgs, 1000, 0);
        System.out.println(results);
        List<SendResult> results2 = rocketMqProducerService.send("topic_dl_gcdz", "tag_dy", msgs2, 1000, 0);
        System.out.println(results2);

        RocketMqPushConsumerService rocketMqPushConsumerService = new RocketMqPushConsumerService("cg_dl_topic_dl_qcdz_tag_dy",
                "172.16.10.169:9876", "topic_dl_gcdz", "tag_dy", false);
        rocketMqPushConsumerService.push(message ->
                System.out.println(Thread.currentThread().getName() + "--" + new String(message.getBody())), true);
        TimeUnit.SECONDS.sleep(5);
    }

    /**
     * pull模式消费
     * */
    @Test
    public void test3() throws Exception {
        // 模拟电力系统发电机组
        RocketMqProducerService rocketMqProducerService = new RocketMqProducerService("pg_dl_fdjz",
                "172.16.10.169:9876", 5000);
        List<String> msgs = Stream.of(1, 2, 3, 4, 5)
                .map(i -> "msg" + i)
                .collect(Collectors.toList());
        // 模拟tag 电流
        List<SendResult> results = rocketMqProducerService.send("topic_dl_fdjz", "tag_dl", msgs, 1000, 0);
        System.out.println(results);

        RocketMqLitePullConsumerService rocketMqLitePullConsumerService =  new RocketMqLitePullConsumerService("cg_dl_topic_dl_fdjz_tag_dl",
                "172.16.10.169:9876",  "topic_dl_fdjz","tag_dl", false);
        rocketMqLitePullConsumerService.pull(System.out::println);

    }

    /**
     * 测试发送
     * */
    @Test
    public void test4() throws Exception {
        // 模拟电力系统主干电网
        RocketMqProducerService rocketMqProducerService = new RocketMqProducerService("sgweg",
                "172.16.10.163:9876", 5000);
//        List<String> msgs = Stream.of(1, 2, 3, 4, 5)
//                .map(i -> "msg" + i)
//                .collect(Collectors.toList());
        String str = "{\"c1\":\"cc\", \"c2\":\"bb\", \"age\":18}";
        // 模拟tag 电压
        List<SendResult> results = rocketMqProducerService.send("yyy_2", "weg", List.of(str));
        System.out.println(results);
    }

}