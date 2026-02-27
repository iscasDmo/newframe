package cn.ac.iscas.common.rocketmq.tools;

import cn.ac.iscas.common.rocketmq.tools.config.RocketMQConfig;
import cn.ac.iscas.common.rocketmq.tools.enums.ConsumeMode;
import cn.ac.iscas.common.rocketmq.tools.enums.ConsumeType;
import org.apache.rocketmq.client.consumer.DefaultLitePullConsumer;
import org.apache.rocketmq.client.consumer.DefaultMQPushConsumer;
import org.apache.rocketmq.client.consumer.listener.MessageListenerConcurrently;
import org.apache.rocketmq.client.consumer.listener.MessageListenerOrderly;
import org.apache.rocketmq.client.exception.MQClientException;
import org.apache.rocketmq.common.consumer.ConsumeFromWhere;
import org.apache.rocketmq.common.message.MessageExt;
import org.apache.rocketmq.common.protocol.heartbeat.MessageModel;

import java.util.List;

/**
 *
 * @author zhuquanwen
 * @date 2026/1/26 13:19
 */

public class RocketMQConsumer {
    private final DefaultMQPushConsumer pushConsumer;
    private final DefaultLitePullConsumer pullConsumer;

    /**
     * 初始化消费者
     */
    public RocketMQConsumer(RocketMQConfig config, ConsumeMode consumeMode, ConsumeType consumeType) throws MQClientException {
        if (ConsumeType.PUSH.equals(consumeType)) {
            // Push 消费者（推模式，主流方式）
            pushConsumer = new DefaultMQPushConsumer(config.getConsumerGroup());
            pushConsumer.setNamesrvAddr(config.getNameServerAddr());
            // 设置消费模式：集群/广播
            pushConsumer.setMessageModel(
                    ConsumeMode.CLUSTERING.equals(consumeMode) ? MessageModel.CLUSTERING : MessageModel.BROADCASTING
            );
            // 设置从哪里开始消费（首次启动从队列头部，非首次从上次位点）
            pushConsumer.setConsumeFromWhere(ConsumeFromWhere.CONSUME_FROM_LAST_OFFSET);
            pullConsumer = null;
        } else {
            // Pull 消费者（拉模式，手动控制拉取）
            pullConsumer = new DefaultLitePullConsumer(config.getConsumerGroup());
            pullConsumer.setNamesrvAddr(config.getNameServerAddr());
            pullConsumer.setMessageModel(
                    ConsumeMode.CLUSTERING.equals(consumeMode) ? MessageModel.CLUSTERING : MessageModel.BROADCASTING
            );
            pushConsumer = null;
        }
    }

    // ======================== Push 消费（推模式） ========================
    /**
     * 订阅主题并启动 Push 消费（并发消费，默认）
     */
    public void startPushConsume(String topic, String tags, MessageListenerConcurrently listener) throws MQClientException {
        if (pushConsumer == null) {
            throw new IllegalArgumentException("当前消费者类型为 Pull，无法启动 Push 消费");
        }
        pushConsumer.subscribe(topic, tags);
        pushConsumer.registerMessageListener(listener);
        pushConsumer.start();
    }

    /**
     * 订阅主题并启动 Push 顺序消费
     */
    public void startPushOrderlyConsume(String topic, String tags, MessageListenerOrderly listener) throws MQClientException {
        if (pushConsumer == null) {
            throw new IllegalArgumentException("当前消费者类型为 Pull，无法启动 Push 消费");
        }
        pushConsumer.subscribe(topic, tags);
        pushConsumer.registerMessageListener(listener);
        pushConsumer.start();
    }

    // ======================== Pull 消费（拉模式） ========================
    /**
     * 订阅主题并启动 Pull 消费（手动拉取）
     */
    public void startPullConsume(String topic, String tags) throws MQClientException {
        if (pullConsumer == null) {
            throw new IllegalArgumentException("当前消费者类型为 Push，无法启动 Pull 消费");
        }
        pullConsumer.subscribe(topic, tags);
        pullConsumer.start();
    }

    /**
     * 手动拉取消息（Pull 消费核心方法）
     */
    public List<MessageExt> pullMessage(int batchSize) {
        if (pullConsumer == null) {
            throw new IllegalArgumentException("当前消费者类型为 Push，无法拉取消息");
        }
        return pullConsumer.poll(batchSize);
    }

    /**
     * 提交 Pull 消费位点（手动提交）
     */
    public void commitPullOffset() {
        if (pullConsumer != null) {
            pullConsumer.commitSync();
        }
    }

    /**
     * 关闭消费者
     */
    public void shutdown() {
        if (pushConsumer != null) {
            pushConsumer.shutdown();
        }
        if (pullConsumer != null) {
            pullConsumer.shutdown();
        }
    }
}
