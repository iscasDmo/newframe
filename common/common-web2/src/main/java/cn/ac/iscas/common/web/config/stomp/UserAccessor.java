package cn.ac.iscas.common.web.config.stomp;

import org.springframework.messaging.Message;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;

/**
 * 前后台建立websocket连接时，注册用户信息
 *
 * @author lirenshen
 * @date 2021/1/7 14:32
 *
 */
public interface UserAccessor {
    @SuppressWarnings("AlibabaAbstractMethodOrInterfaceMethodMustUseJavadoc")
    void accessor(Message<?> message, StompHeaderAccessor accessor);
}
