package cn.ac.iscas.common.rocketmq.tools;

import cn.ac.iscas.common.rocketmq.tools.config.RocketMQConfig;
import cn.ac.iscas.common.rocketmq.tools.enums.ConsumeMode;
import cn.ac.iscas.common.rocketmq.tools.enums.ConsumeType;
import org.apache.rocketmq.client.exception.MQClientException;

/**
 *
 * @author zhuquanwen
 * @date 2026/1/26 13:21
 */

public class RocketMQSDK {
    /**
     * 创建生产者
     */
    public static RocketMQProducer createProducer(RocketMQConfig config) throws MQClientException {
        return new RocketMQProducer(config);
    }

    /**
     * 创建消费者
     */
    public static RocketMQConsumer createConsumer(RocketMQConfig config, ConsumeMode consumeMode, ConsumeType consumeType) throws MQClientException {
        return new RocketMQConsumer(config, consumeMode, consumeType);
    }
}
