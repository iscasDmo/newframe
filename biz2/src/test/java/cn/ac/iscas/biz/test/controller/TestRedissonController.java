package cn.ac.iscas.biz.test.controller;

import cn.ac.iscas.biz.BizApp;
import cn.ac.iscas.common.web.service.RedissonService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.TimeUnit;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/9 15:58
 */
@SpringBootTest(classes = BizApp.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Slf4j
public class TestRedissonController {
    @Autowired
    private RedissonService redissonService;

    /**测试分布式锁*/
    @Test
    public void testTryLock() {
        String lockKey = "lock:user:create:1001";
        // 尝试获取锁（等待5秒，锁超时10秒）
        boolean locked = redissonService.tryLock(lockKey, 5, 10);
        if (locked) {
            try {
                // 执行业务逻辑
                log.info("-----执行业务逻辑...");
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } finally {
                // 释放锁
                redissonService.unlock(lockKey);
            }
        } else {
            log.error("获取锁失败");
        }
    }

    /**测试分布式锁，自动续期*/
    @Test
    public void testLock() {
        String lockKey = "lock:user:create:1001";
        try {
            redissonService.lock(lockKey);
            log.info("-----执行业务逻辑...");
            try {
                TimeUnit.SECONDS.sleep(20);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        } finally {
            redissonService.unlock(lockKey);
        }
    }

    /**测试缓存*/
    @Test
    public void testCache() {
        String cacheKey = "cache:user:create:1001";
        String cacheVal = "1";
        redissonService.setCache(cacheKey, cacheVal, 100);
        String value = redissonService.getCache(cacheKey);
        log.info("-----value = {}", value);
        Assertions.assertEquals(value, cacheVal);
        boolean deleted = redissonService.deleteCache(cacheKey);
        Assertions.assertTrue(deleted);
        Assertions.assertNull(redissonService.getCache(cacheKey));
    }

    /**测试分布式map*/
    @Test
    public void testMap() {
        String cacheKey = "map:user:create:1001";
        String cacheVal = "1";
        String cacheField = "a";
        redissonService.putMap(cacheKey, cacheField, cacheVal);
        redissonService.expireCache(cacheKey, 100);
        String val = redissonService.getMap(cacheKey, cacheField);
        Assertions.assertEquals(cacheVal, val);
    }

}
