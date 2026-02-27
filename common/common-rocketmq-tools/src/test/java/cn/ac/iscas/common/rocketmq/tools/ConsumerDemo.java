package cn.ac.iscas.common.rocketmq.tools;

import cn.ac.iscas.common.rocketmq.tools.config.RocketMQConfig;
import cn.ac.iscas.common.rocketmq.tools.enums.ConsumeMode;
import cn.ac.iscas.common.rocketmq.tools.enums.ConsumeType;
import org.apache.rocketmq.client.consumer.listener.ConsumeConcurrentlyStatus;
import org.apache.rocketmq.common.message.MessageExt;

/**
 *
 * @author zhuquanwen
 * @date 2026/1/26 13:40
 */

public class ConsumerDemo {
    public static void main(String[] args) throws Exception {
        // 配置初始化
        RocketMQConfig config = new RocketMQConfig();
        config.setNameServerAddr("172.16.10.169:9876");
        config.setConsumerGroup("demo_consumer_group");

        // 建 Push 消费者（集群模式）
        RocketMQConsumer pushConsumer = RocketMQSDK.createConsumer(config, ConsumeMode.CLUSTERING, ConsumeType.PUSH);
        // 启动 Push 消费（并发消费）
        pushConsumer.startPushConsume("demo_topic", "*", (msgs, context) -> {
            for (MessageExt msg : msgs) {
                System.out.println("Push 消费消息：" + new String(msg.getBody()));
            }
            // 返回消费成功
            return ConsumeConcurrentlyStatus.CONSUME_SUCCESS;
        });

        // ======================== 可选：Pull 消费者示例 ========================
        // RocketMQConsumer pullConsumer = RocketMQSDK.createConsumer(config, ConsumeMode.CLUSTERING, ConsumeType.PULL);
        // pullConsumer.startPullConsume("demo_topic", "*");
        // // 循环拉取消息
        // while (true) {
        //     List<MessageExt> msgs = pullConsumer.pullMessage(10); // 每次拉取10条
        //     if (!msgs.isEmpty()) {
        //         for (MessageExt msg : msgs) {
        //             System.out.println("Pull 消费消息：" + new String(msg.getBody()));
        //         }
        //         pullConsumer.commitPullOffset(); // 手动提交位点
        //     }
        //     Thread.sleep(1000); // 间隔1秒拉取
        // }

        // 保持消费者运行
        Thread.sleep(Long.MAX_VALUE);
    }
}
