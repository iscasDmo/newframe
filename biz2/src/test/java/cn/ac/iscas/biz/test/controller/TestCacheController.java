package cn.ac.iscas.biz.test.controller;

import cn.ac.iscas.biz.BizApp;
import cn.ac.iscas.biz.test.service.TestCacheService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.TimeUnit;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/9 15:34
 */
@SpringBootTest(classes = {BizApp.class},  webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Slf4j
public class TestCacheController {
    @Autowired
    private TestCacheService testCacheService;

    @Test
    public void testCache() {
        String info1 = testCacheService.cacheable("xxx");
        log.info("生成缓存:{}>{}", "xxx", info1);
        String info2 = testCacheService.cacheable("xxx");
        log.info("读取缓存:{}>{}", "xxx", info2);
        Assertions.assertEquals(info1, info2);
        log.info("等待5秒...");
        try {
            TimeUnit.SECONDS.sleep(5);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        String info3 = testCacheService.cacheable("xxx");
        log.info("读取缓存:{}>{}", "xxx", info3);
        Assertions.assertNotEquals(info1, info3);
    }
}
