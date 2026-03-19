package cn.ac.iscas.common.rocketmq.tools;

import cn.ac.iscas.common.rocketmq.tools.config.RocketMQConfig;
import org.apache.rocketmq.client.exception.MQClientException;
import org.apache.rocketmq.client.producer.*;
import org.apache.rocketmq.common.message.Message;
import org.apache.rocketmq.remoting.common.RemotingHelper;

/**
 * 生产者
 * @author zhuquanwen
 * @date 2026/1/26 13:14
 */

public class RocketMQProducer {
    private final DefaultMQProducer defaultProducer;
    private final TransactionMQProducer transactionProducer;

    /**
     * 初始化生产者
     */
    public RocketMQProducer(RocketMQConfig config) throws MQClientException {
        // 普通生产者（支持普通/顺序/延时消息）
        defaultProducer = new DefaultMQProducer(config.getProducerGroup());
        defaultProducer.setNamesrvAddr(config.getNameServerAddr());
        defaultProducer.setRetryTimesWhenSendFailed(config.getRetryTimes());
        defaultProducer.start();

        // 事务生产者（仅支持事务消息）
        transactionProducer = new TransactionMQProducer(config.getProducerGroup());
        transactionProducer.setNamesrvAddr(config.getNameServerAddr());
        transactionProducer.setRetryTimesWhenSendFailed(config.getRetryTimes());
        transactionProducer.start();
    }

    // ======================== 基础消息构建 ========================

    /**
     * 构建基础消息
     */
    private Message buildBaseMessage(String topic, String tags, String keys, String body) throws Exception {
        return new Message(
                topic,
                tags,
                keys,
                body.getBytes(RemotingHelper.DEFAULT_CHARSET)
        );
    }

    /**
     * 构建延时消息（设置延时级别，1-18级对应不同延时时间）
     */
    private Message buildDelayMessage(String topic, String tags, String keys, String body, int delayLevel) throws Exception {
        Message message = buildBaseMessage(topic, tags, keys, body);
        message.setDelayTimeLevel(delayLevel); // 延时级别：1=1s，2=5s，3=10s...18=2h
        return message;
    }

    // ======================== 同步发送 ========================

    /**
     * 同步发送普通消息
     */
    public SendResult sendSync(String topic, String tags, String keys, String body) throws Exception {
        return defaultProducer.send(buildBaseMessage(topic, tags, keys, body));
    }

    /**
     * 同步发送顺序消息（指定消息队列，保证同一队列消息顺序）
     */
    public SendResult sendSyncOrderly(String topic, String tags, String keys, String body, String shardingKey) throws Exception {
        return defaultProducer.send(
                buildBaseMessage(topic, tags, keys, body),
                (mqs, msg, arg) -> {
                    // 根据分片键选择队列（保证同一shardingKey的消息进入同一队列）
                    int hash = arg.hashCode();
                    int index = Math.abs(hash) % mqs.size();
                    return mqs.get(index);
                },
                shardingKey
        );
    }

    /**
     * 同步发送延时消息
     */
    public SendResult sendSyncDelay(String topic, String tags, String keys, String body, int delayLevel) throws Exception {
        return defaultProducer.send(buildDelayMessage(topic, tags, keys, body, delayLevel));
    }

    // ======================== 异步发送 ========================

    /**
     * 异步发送普通消息
     */
    public void sendAsync(String topic, String tags, String keys, String body, SendCallback callback) throws Exception {
        defaultProducer.send(buildBaseMessage(topic, tags, keys, body), callback);
    }

    /**
     * 异步发送顺序消息
     */
    public void sendAsyncOrderly(String topic, String tags, String keys, String body, String shardingKey, SendCallback callback) throws Exception {
        defaultProducer.send(
                buildBaseMessage(topic, tags, keys, body),
                (mqs, msg, arg) -> {
                    int hash = arg.hashCode();
                    int index = Math.abs(hash) % mqs.size();
                    return mqs.get(index);
                },
                shardingKey,
                callback
        );
    }

    // ======================== 单向发送（无返回，仅用于日志等非核心场景） ========================
    /**
     * 单向发送普通消息
     */
    public void sendOneway(String topic, String tags, String keys, String body) throws Exception {
        defaultProducer.sendOneway(buildBaseMessage(topic, tags, keys, body));
    }

    // ======================== 事务消息 ========================

    /**
     * 发送事务消息
     */
    public TransactionSendResult sendTransaction(String topic, String tags, String keys, String body, Object arg, TransactionListener listener) throws Exception {
        transactionProducer.setTransactionListener(listener);
        return transactionProducer.sendMessageInTransaction(
                buildBaseMessage(topic, tags, keys, body),
                arg
        );
    }

    /**
     * 关闭生产者
     */
    public void shutdown() {
        if (defaultProducer != null) {
            defaultProducer.shutdown();
        }
        if (transactionProducer != null) {
            transactionProducer.shutdown();
        }
    }
}
