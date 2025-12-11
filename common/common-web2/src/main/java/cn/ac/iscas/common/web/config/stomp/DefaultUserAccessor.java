package cn.ac.iscas.common.web.config.stomp;

import cn.ac.iscas.common.web.model.auth.BaseUser;
import org.springframework.http.HttpHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;

import java.util.List;
import java.util.Map;

/**
 * @author lirenshen
 * @version 1.0
 * @date 2021/1/7 14:34
 * @since jdk1.8
 * 注册用户信息的默认方式
 */
@SuppressWarnings("rawtypes")
public class DefaultUserAccessor implements UserAccessor {
    @Override
    public void accessor(Message<?> message, StompHeaderAccessor accessor) {
        Object raw = message.getHeaders().get(SimpMessageHeaderAccessor.NATIVE_HEADERS);
        if (raw instanceof Map) {
            //这里就是token
            Object name = ((Map) raw).get(HttpHeaders.AUTHORIZATION);
            if (name instanceof List) {
                BaseUser user = new BaseUser();
                user.setUsername(((List) name).getFirst().toString());
                accessor.setUser(user);
            }
        }
    }
}
