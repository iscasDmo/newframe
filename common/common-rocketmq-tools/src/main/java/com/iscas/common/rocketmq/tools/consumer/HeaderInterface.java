package com.iscas.common.rocketmq.tools.consumer;

import org.apache.rocketmq.common.message.MessageExt;

import java.io.IOException;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/8/22 13:24
 */
@FunctionalInterface
public interface HeaderInterface {

    /**
     * 处理消息的回调
     *
     * @param message 消息
     */
    void execute(MessageExt message) throws IOException;
}
