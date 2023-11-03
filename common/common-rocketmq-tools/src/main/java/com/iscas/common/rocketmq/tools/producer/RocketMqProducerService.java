package com.iscas.common.rocketmq.tools.producer;

import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.acl.common.AclClientRPCHook;
import org.apache.rocketmq.acl.common.SessionCredentials;
import org.apache.rocketmq.client.exception.MQClientException;
import org.apache.rocketmq.client.producer.DefaultMQProducer;
import org.apache.rocketmq.client.producer.MessageQueueSelector;
import org.apache.rocketmq.client.producer.SendCallback;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.common.message.Message;
import org.apache.rocketmq.remoting.common.RemotingHelper;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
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
public class RocketMqProducerService {
    private final String namesrvAddr;
    private final String producerGroup;
    private final int timeout;
    private DefaultMQProducer producer;


    /**
     * 构造函数
     *
     * @param producerGroup 生产者组
     * @param namesrvAddr rocketmq服务地址，多个用;号隔开
     * @param timeout     发送超时时长
     * @param username     用户名
     * @param password     密码
     */
    public RocketMqProducerService(String producerGroup, String namesrvAddr, int timeout, String username, String password) throws MQClientException {
        this.producerGroup = producerGroup;
        this.namesrvAddr = namesrvAddr;
        this.timeout = timeout;
        // 创建生产者z
        this.producer = createProducer(username, password);
    }

    /**
     * 构造函数
     *
     * @param producerGroup 生产者组
     * @param namesrvAddr rocketmq服务地址，多个用;号隔开
     * @param timeout     发送超时时长
     */
    public RocketMqProducerService(String producerGroup, String namesrvAddr, int timeout) throws MQClientException {
        this(producerGroup, namesrvAddr, timeout, null, null);
    }

    /**
     * 获取producer
     *
     * @return org.apache.rocketmq.client.producer.DefaultMQProducer
     */
    public DefaultMQProducer getProducer() {
        return this.producer;
    }

    /**
     * 关闭生产者
     */
    public void shutdown() {
        producer.shutdown();
    }

    /**
     * 创建生产者对象
     *
     * @return DefaultMQProducer
     */
    private DefaultMQProducer createProducer(String username, String password) throws MQClientException {
        //生产者的组名
        if (username != null) {
            AclClientRPCHook aclClientRPCHook = new AclClientRPCHook(new SessionCredentials(username, password));
            producer = new DefaultMQProducer(producerGroup, aclClientRPCHook);
        } else {
            producer = new DefaultMQProducer(producerGroup);
        }
        //指定NameServer地址，多个地址以 ; 隔开
        producer.setNamesrvAddr(namesrvAddr);
        //发送消息超时时长设置
        producer.setSendMsgTimeout(timeout);
        producer.start();
        //发送失败，重试三次
        //producer.setRetryTimesWhenSendFailed(3);
        addShutdownHook(producer);
        return producer;
    }

    /**
     * 同步发送消息
     *
     * @param topic   主题
     * @param tag     标识，多个以||分割
     * @param msgList 消息集合
     * @return List<SendResult>
     * @throws Exception 其他异常
     */
    public List<SendResult> send(String topic, String tag, List<String> msgList) throws Exception {
        return this.send(topic, tag, msgList, null, 0);
    }

    /**
     * 同步发送消息消息，如果orderId不为空，发送顺序消息，如果delayTimeLevel不为0，发送延时消息
     *
     * @param topic          主题
     * @param tag            标识，多个以||分割
     * @param msgList        消息集合
     * @param orderId        顺序编号
     * @param delayTimeLevel 消息等级(延后发送)，为0则立即发送，等级从1到10
     * @return List<SendResult>
     * @throws Exception 异常
     */
    public List<SendResult> send(String topic, String tag, List<String> msgList, Integer orderId, int delayTimeLevel) throws Exception {
        if (msgList == null || msgList.size() == 0) {
            throw new RuntimeException("send rocket topic<" + topic + "> mq message to List<String> is null ...");
        }
        //封装到message对象中
        List<Message> messageList = createMessage(topic, tag, msgList, delayTimeLevel);
        try {
            return this.sendMsg(producer, messageList, orderId);
        } catch (Exception e) {
            log.error("send rocket topic<" + topic + "> rocketMq send msg error:", e);
            throw e;
        }
    }

    /**
     * 发送异步消息
     *
     * @param topic        主题
     * @param tag          标识，多个以||分割
     * @param msgList      消息内容
     * @param orderId      顺序编号
     * @param sendCallback 发送消息的回调
     */
    public void sendAsync(String topic, String tag, List<String> msgList, Integer orderId, SendCallback sendCallback) throws Exception {
        if (msgList == null || msgList.size() == 0) {
            throw new RuntimeException("send rocket topic<" + topic + "> mq message to List<String> is null ...");
        }
        List<Message> messageList = createMessage(topic, tag, msgList, 0);
        try {
            if (orderId != null) {
                //对所有队例总数取模计算，获得索引位上的队列
                MessageQueueSelector messageQueueSelector = (list1, message, o) -> list1.get(orderId % list1.size());
                for (Message message : messageList) {
                    producer.send(message, messageQueueSelector, orderId, sendCallback);
                }
            } else {
                producer.send(messageList, sendCallback);
            }
        } catch (Exception e) {
            log.error("send rocket topic<" + topic + "> rocketMq client error:", e);
            throw e;
        }
    }


    /**
     * 发送MQ消息(单个消息可使用此方法)
     *
     * @param topic 主题
     * @param tag   标识，多个以||分割
     * @param msg   消息
     * @return SendResult
     * @throws Exception 异常
     */
    public SendResult send(String topic, String tag, String msg) throws Exception {
        return this.send(topic, tag, Arrays.asList(msg)).get(0);
    }


    private List<Message> createMessage(String topic, String tag, List<String> msgList, int delayTimeLevel) throws UnsupportedEncodingException {
        List<Message> messageList = new ArrayList<>();
        for (String msg : msgList) {
            //delayTimeLevel：定时消息等级，指定的时间后才能传递，不支持任意精度时间。按level等级划分，默认从level=1开始,如果level=0则不延时，具体如messageDelayLevel值
            //messageDelayLevel=1s 5s 10s 30s 1m 2m 3m 4m 5m 6m 7m 8m 9m 10m 20m 30m 1h 2h
            Message message = new Message(topic, tag, msg.getBytes(RemotingHelper.DEFAULT_CHARSET));
            if (delayTimeLevel != 0) {
                message.setDelayTimeLevel(delayTimeLevel);
            }
            messageList.add(message);
            log.info("send message body:{}", message);
        }
        return messageList;
    }

    /**
     * 批量或批量顺序发送消息
     * 使用限制:同一批次的消息应具有：相同的主题，相同的waitStoreMsgOK，并且不支持计划。一批消息的总大小不得超过1M
     *
     * @param producer    生产者
     * @param messageList 消息内容5
     * @param orderId     顺序编号
     * @return
     * @throws Exception
     */
    private List<SendResult> sendMsg(DefaultMQProducer producer, List<Message> messageList, Integer orderId) throws Exception {
        if (orderId != null) {
            //对所有队例总数取模计算，获得索引位上的队列
            MessageQueueSelector messageQueueSelector = (list1, message, o) -> list1.get(orderId % list1.size());
            List<SendResult> results = new ArrayList<>();
            for (Message message : messageList) {
                SendResult sendResult = producer.send(message, messageQueueSelector, orderId);
                results.add(sendResult);
            }
            return results;
        } else {
            return Arrays.asList(producer.send(messageList));
        }
    }

    /**
     * 注册虚拟机器关机钩子事件
     * @param producer
     */
    private void addShutdownHook(DefaultMQProducer producer){
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            log.info("jvm shutdown hook: close rocketMq consumer server ...");
            producer.shutdown();
        }));
    }


}
