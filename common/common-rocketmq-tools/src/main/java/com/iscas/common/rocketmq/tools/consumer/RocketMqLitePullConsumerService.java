package com.iscas.common.rocketmq.tools.consumer;

import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.acl.common.AclClientRPCHook;
import org.apache.rocketmq.acl.common.SessionCredentials;
import org.apache.rocketmq.client.consumer.DefaultLitePullConsumer;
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
public class RocketMqLitePullConsumerService {

    private final String namesrvAddr;
    private final String consumerGroup;
    private final boolean isBroadcasting;
    private final String topic;
    private final String tag;

    private DefaultLitePullConsumer consumer;


    /**
     * 构造函数
     *
     * @param consumerGroup 消费组名称
     * @param namesrvAddr   rocketmq服务地址，多个用;号隔开
     * @param topic         主题
     * @param tag           标识,多个用||号隔开
     */
    public RocketMqLitePullConsumerService(String consumerGroup, String namesrvAddr, String topic, String tag,
                                           boolean isBroadcasting) throws MQClientException {
        this(consumerGroup, namesrvAddr, topic, tag, isBroadcasting, null, null);
    }

    /**
     * 构造函数
     *
     * @param consumerGroup 消费组名称
     * @param namesrvAddr   rocketmq服务地址，多个用;号隔开
     * @param topic         主题
     * @param tag           标识,多个用||号隔开
     * @param username      用户名
     * @param password      密码
     */
    public RocketMqLitePullConsumerService(String consumerGroup, String namesrvAddr, String topic, String tag,
                                           boolean isBroadcasting, String username, String password) throws MQClientException {
        this.consumerGroup = consumerGroup;
        this.namesrvAddr = namesrvAddr;
        this.topic = topic;
        this.tag = tag;
        this.isBroadcasting = isBroadcasting;
        // 构建pushConsumer
        consumer = createMqPullConsumer(isBroadcasting, username, password);
        consumer.start();
        addShutdownHook(consumer);
    }

    /**
     * 创建消费对象
     *
     * @param isBroadcasting 是否为广播消费模式
     * @return DefaultLitePullConsumer
     * @throws MQClientException 异常
     */
    private DefaultLitePullConsumer createMqPullConsumer(boolean isBroadcasting, String username, String password) throws MQClientException {
        DefaultLitePullConsumer consumer;
        if (username != null) {
            AclClientRPCHook aclClientRPCHook = new AclClientRPCHook(new SessionCredentials(username, password));
            consumer = new DefaultLitePullConsumer(consumerGroup, aclClientRPCHook);
        } else {
            consumer = new DefaultLitePullConsumer(consumerGroup);
        }
        //指定NameServer地址，多个地址以 ; 隔开
        consumer.setNamesrvAddr(namesrvAddr);
        //订阅PushTopic下Tag为push的消息
        consumer.subscribe(topic, tag);
        //设置Consumer第一次启动是从队列头部开始消费还是队列尾部开始消费
        //如果非第一次启动，那么按照上次消费的位置继续消费
        consumer.setConsumeFromWhere(ConsumeFromWhere.CONSUME_FROM_FIRST_OFFSET);
        consumer.setAutoCommit(true);
        //设置消费模式为广播模式，即每个消费者都能接收到所有消息
        if (isBroadcasting) {
            consumer.setMessageModel(MessageModel.BROADCASTING);
        }
        return consumer;
    }

    /**
     * 监听MQ队列，拉取MQ消息并进行消费(支持广播消费模式)
     *
     * @param headerInterface 回调方法
     * @throws Exception 异常
     */
    public void pull(HeaderInterface headerInterface) throws Exception {
        try {
            while (true) {
                List<MessageExt> messageExts = consumer.poll();
                for (MessageExt messageExt : messageExts) {
                    headerInterface.execute(messageExt);
                }
            }
        } catch (Exception e) {
            log.error("rocketMq pull msg error:", e);
            throw e;
        }
    }

    /**
     * 注册虚拟机器关机钩子事件
     *
     * @param consumer 消费者
     */
    private void addShutdownHook(DefaultLitePullConsumer consumer) {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            log.info("jvm shutdown hook: close rocketMq consumer server ...");
            consumer.shutdown();
        }));
    }

}
