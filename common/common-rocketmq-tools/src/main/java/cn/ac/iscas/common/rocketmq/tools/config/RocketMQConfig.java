package cn.ac.iscas.common.rocketmq.tools.config;

import lombok.Data;

/**
 *
 * @author zhuquanwen
 * @date 2026/1/26 11:29
 */
@Data
public class RocketMQConfig {

    /** NameServer 地址，格式：ip1:port1;ip2:port2 */
    private String nameServerAddr;
    /** 生产者组 */
    private String producerGroup;
    /** 消费者组 */
    private String consumerGroup;
    /** 超时时间（毫秒） */
    private int timeout = 3000;
    /** 重试次数 */
    private int retryTimes = 3;

}
