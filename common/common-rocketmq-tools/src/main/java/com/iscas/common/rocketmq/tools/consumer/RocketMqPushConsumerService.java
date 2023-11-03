package com.iscas.common.rocketmq.tools.consumer;

import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.acl.common.AclClientRPCHook;
import org.apache.rocketmq.acl.common.SessionCredentials;
import org.apache.rocketmq.client.consumer.DefaultMQPushConsumer;
import org.apache.rocketmq.client.consumer.listener.*;
import org.apache.rocketmq.client.exception.MQClientException;
import org.apache.rocketmq.common.consumer.ConsumeFromWhere;
import org.apache.rocketmq.common.message.MessageExt;
import org.apache.rocketmq.common.protocol.heartbeat.MessageModel;

import java.util.List;

/**
 * rocketmq操作工具类
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2021/6/22 17:53
 * @since jdk1.8
 */
@Slf4j
public class RocketMqPushConsumerService {
    private final String namesrvAddr;
    private final String consumerGroup;
    private final boolean isBroadcasting;
    private final String topic;
    private final String tag;

    private DefaultMQPushConsumer consumer;


    /**
     * 构造函数
     *
     * @param consumerGroup  消费者组
     * @param namesrvAddr    rocketmq服务地址，多个用;号隔开
     * @param topic          主题
     * @param tag            标签
     * @param isBroadcasting 是否为广播消息
     */
    public RocketMqPushConsumerService(String consumerGroup, String namesrvAddr, String topic, String tag,
                                       boolean isBroadcasting) throws MQClientException {
        this(consumerGroup, namesrvAddr, topic, tag, isBroadcasting, null, null);
    }

    /**
     * 构造函数
     *
     * @param consumerGroup  消费者组
     * @param namesrvAddr    rocketmq服务地址，多个用;号隔开
     * @param topic          主题
     * @param tag            标签
     * @param isBroadcasting 是否为广播消息
     * @param username 用户名
     * @param password 密码
     */
    public RocketMqPushConsumerService(String consumerGroup, String namesrvAddr, String topic, String tag,
                                       boolean isBroadcasting, String username, String password) throws MQClientException {
        this.consumerGroup = consumerGroup;
        this.namesrvAddr = namesrvAddr;
        this.topic = topic;
        this.tag = tag;
        this.isBroadcasting = isBroadcasting;
        // 构建pushConsumer
        consumer = createMqPushConsumer(username, password);
    }

    /**
     * 获取consumer
     *
     * @return org.apache.rocketmq.client.producer.DefaultMQProducer
     */
    public DefaultMQPushConsumer getConsumer() {
        return this.consumer;
    }

    /**
     * 关闭消费者
     */
    public void shutdown() {
        consumer.shutdown();
    }

    /**
     * 创建消费对象
     */
    private DefaultMQPushConsumer createMqPushConsumer(String username, String password) throws MQClientException {
        DefaultMQPushConsumer consumer;
        if (username != null) {
            AclClientRPCHook aclClientRPCHook = new AclClientRPCHook(new SessionCredentials(username, password));
            consumer = new DefaultMQPushConsumer(null, consumerGroup, aclClientRPCHook);
        } else {
            consumer = new DefaultMQPushConsumer(consumerGroup);
        }
        //指定NameServer地址，多个地址以 ; 隔开
        consumer.setNamesrvAddr(namesrvAddr);
        // 订阅
        consumer.subscribe(topic, tag);
        //设置Consumer第一次启动是从队列头部开始消费还是队列尾部开始消费
        //如果非第一次启动，那么按照上次消费的位置继续消费
        consumer.setConsumeFromWhere(ConsumeFromWhere.CONSUME_FROM_FIRST_OFFSET);

        //设置消费模式为广播模式，即每个消费者都能接收到所有消息
        if (isBroadcasting) {
            consumer.setMessageModel(MessageModel.BROADCASTING);
        }
        addShutdownHook(consumer);
        return consumer;
    }


    /**
     * 监听MQ队列，拉取MQ消息并进行消费
     *
     * @param headerInterface 回调方法
     */
    public void push(HeaderInterface headerInterface) throws Exception {
        this.push(headerInterface, false);
    }

    /**
     * 监听MQ队列，拉取MQ消息并进行消费(支持广播消费模式)
     *
     * @param headerInterface 回调方法
     * @param isOrder         是否为顺序消息
     * @throws Exception 异常
     */
    public void push(HeaderInterface headerInterface, boolean isOrder) throws Exception {
        try {
            if (isOrder) {
                //顺序消费
                consumer.registerMessageListener(this.setOrderlyConsumeMessage(headerInterface));
            } else {
                //普通消费
                consumer.registerMessageListener(this.setConcurrentlyConsumeMessage(headerInterface));
            }
            consumer.start();
        } catch (Exception e) {
            log.error("rocketMq pull msg error:", e);
            throw e;
        }
    }


    /**
     * 消费端默认消息
     *
     * @param headerInterface 消费消息的回调
     * @return MessageListenerConcurrently
     */
    private MessageListenerConcurrently setConcurrentlyConsumeMessage(HeaderInterface headerInterface) {
        return (List<MessageExt> list, ConsumeConcurrentlyContext context) -> {
            try {
                for (MessageExt message : list) {
                    headerInterface.execute(message);
                }
            } catch (Exception e) {
                log.error("rocketMq consumer pull msg error:", e);
                //稍后再试
                return ConsumeConcurrentlyStatus.RECONSUME_LATER;
            }
            //消费成功
            return ConsumeConcurrentlyStatus.CONSUME_SUCCESS;
        };
    }

    /**
     * 消费端顺序消息
     *
     * @param headerInterface 消费消息的回调
     * @return MessageListenerOrderly
     */
    private MessageListenerOrderly setOrderlyConsumeMessage(HeaderInterface headerInterface) {
        return (list, context) -> {
            try {
                for (MessageExt message : list) {
                    headerInterface.execute(message);
                }
            } catch (Exception e) {
                log.error("rocketMq consumer pull msg error:", e);
                //稍后再试
                return ConsumeOrderlyStatus.SUSPEND_CURRENT_QUEUE_A_MOMENT;
            }
            //消费成功
            return ConsumeOrderlyStatus.SUCCESS;
        };
    }

    /**
     * 注册虚拟机器关机钩子事件
     *
     * @param consumer
     */
    private void addShutdownHook(DefaultMQPushConsumer consumer) {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            log.info("jvm shutdown hook: close rocketMq consumer server ...");
            consumer.shutdown();
        }));
    }

}
