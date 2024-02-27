package com.iscas.biz.test.controller;

import com.iscas.biz.ws.RedisWsPublisher;
import com.iscas.templet.common.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/1/28 12:08
 */
@RestController
@RequestMapping("/test-redis-ws")
public class TestRedisWsController {
    @Autowired(required = false)
    private RedisWsPublisher redisPublisher;
    @GetMapping("/test")
    public ResponseEntity test() {
        redisPublisher.publishMessage("123", "lalalala");
        return new ResponseEntity();
    }

}
