package cn.ac.iscas.biz.test.ws;

import jakarta.annotation.Resource;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

/**
 * https://www.cnblogs.com/ioufev/p/17559480.html
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/1/28 11:37
 */
@Component
@ConditionalOnProperty(name = "spring.cache.type", havingValue = "redis")
public class RedisWsPublisher {

    @Resource
    private RedisTemplate<String, byte[]> redisTemplate;

//    public void publishMessage(String channel, byte[] message) {
//        redisTemplate.convertAndSend(channel, message);
//    }

    public void publishMessage(String username, String message) {
        redisTemplate.convertAndSend(RedisWsConstants.PUB_SUB_TOPIC, (username + "::" + message).getBytes(StandardCharsets.UTF_8));
    }


}
