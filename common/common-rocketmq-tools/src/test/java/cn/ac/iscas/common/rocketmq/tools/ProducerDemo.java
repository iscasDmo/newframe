package cn.ac.iscas.common.rocketmq.tools;

import cn.ac.iscas.common.rocketmq.tools.config.RocketMQConfig;
import org.apache.rocketmq.client.producer.*;
import org.apache.rocketmq.common.message.Message;
import org.apache.rocketmq.common.message.MessageExt;

/**
 *
 * @author zhuquanwen
 * @date 2026/1/26 13:39
 */

public class ProducerDemo {
    public static void main(String[] args) throws Exception {
        // 配置初始化
        RocketMQConfig config = new RocketMQConfig();
        config.setNameServerAddr("172.16.10.169:9876");
        config.setProducerGroup("demo_producer_group");

        // 创建生产者
        RocketMQProducer producer = RocketMQSDK.createProducer(config);

        try {
            // 发送普通同步消息
            SendResult syncResult = producer.sendSync("demo_topic", "demo_tag", "demo_key", "普通同步消息");
            System.out.println("普通同步消息发送成功：" + syncResult);

            // 发送顺序消息（按 shardingKey 保证顺序）
            SendResult orderResult = producer.sendSyncOrderly("demo_topic", "demo_tag", "demo_key", "顺序消息", "user_123");
            System.out.println("顺序消息发送成功：" + orderResult);

            // 发送延时消息（延时级别3=10秒）
            SendResult delayResult = producer.sendSyncDelay("demo_topic", "demo_tag", "demo_key", "延时消息", 3);
            System.out.println("延时消息发送成功：" + delayResult);

            // 异步发送消息
            producer.sendAsync("demo_topic", "demo_tag", "demo_key", "异步消息", new SendCallback() {
                @Override
                public void onSuccess(SendResult sendResult) {
                    System.out.println("异步消息发送成功：" + sendResult);
                }

                @Override
                public void onException(Throwable e) {
                    System.err.println("异步消息发送失败：" + e.getMessage());
                }
            });

            // 单向发送消息（无返回）
            producer.sendOneway("demo_topic", "demo_tag", "demo_key", "单向消息");
            System.out.println("单向消息发送完成（无返回）");

            // 发送事务消息
            TransactionListener listener = new TransactionListener() {
                @Override
                public LocalTransactionState executeLocalTransaction(Message msg, Object arg) {
                    // 执行本地事务（如数据库操作）
                    System.out.println("执行本地事务：" + new String(msg.getBody()));
                    // 模拟事务成功，返回 COMMIT_MESSAGE
                    return LocalTransactionState.COMMIT_MESSAGE;
                }

                @Override
                public LocalTransactionState checkLocalTransaction(MessageExt msg) {
                    // 事务回查（补偿逻辑）
                    return LocalTransactionState.COMMIT_MESSAGE;
                }
            };
            TransactionSendResult txResult = producer.sendTransaction("demo_topic", "demo_tag", "demo_key", "事务消息", null, listener);
            System.out.println("事务消息发送结果：" + txResult);

            // 等待异步消息处理完成
            Thread.sleep(3000);
        } finally {
            // 关闭生产者
            producer.shutdown();
        }
    }
}
