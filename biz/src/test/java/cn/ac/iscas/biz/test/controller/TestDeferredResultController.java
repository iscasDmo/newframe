package cn.ac.iscas.biz.test.controller;

import cn.ac.iscas.biz.BizApp;
import cn.ac.iscas.common.template.common.ResponseEntity;
import cn.ac.iscas.common.web.service.common.DeferredResultService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.context.request.async.DeferredResult;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * 测试DeferredResult
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2021/9/9 21:02
 * @since jdk1.8
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, classes = BizApp.class)
@Slf4j
public class TestDeferredResultController {
    @Autowired
    private DeferredResultService deferredResultService;



    /**
     * 模拟一个请求，携带requestMark，并等待RocketMQ的结果
     * */
    @GetMapping("/{requestMark}")
    public DeferredResult<ResponseEntity> request1(@PathVariable String requestMark) {
        ScheduledExecutorService es = Executors.newScheduledThreadPool(1);
        DeferredResult<ResponseEntity> deferredResult = new DeferredResult<>(10000L);
        deferredResultService.process(requestMark, deferredResult);
        es.submit(() -> {
            log.info("----休眠5秒");
            try {
                TimeUnit.SECONDS.sleep(5);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            log.info("----返回结果");
            deferredResultService.setResult(requestMark, ResponseEntity.ok("success"));
        });
        return deferredResult;
    }


}
