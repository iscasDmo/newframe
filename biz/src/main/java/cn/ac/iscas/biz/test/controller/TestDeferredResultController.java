package cn.ac.iscas.biz.test.controller;

import cn.ac.iscas.common.template.common.ResponseEntity;
import cn.ac.iscas.common.template.exception.BaseRuntimeException;
import cn.ac.iscas.common.web.config.apiprefix.ApiV1RestController;
import cn.ac.iscas.common.web.service.common.DeferredResultService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.async.DeferredResult;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * 测试DeferredResult
 *
 * @author zhuquanwen
 * @date 2021/9/9 21:02
 */
@Slf4j
@ApiV1RestController
@RequestMapping("/test-deferred-result")
@RequiredArgsConstructor
public class TestDeferredResultController {
    private final DeferredResultService deferredResultService;

    /**
     * 模拟一个请求，携带requestMark，并等待异步的结果
     * */
    @GetMapping("/{requestMark}")
    public DeferredResult<ResponseEntity> request1(@PathVariable String requestMark) {
        ScheduledExecutorService es = null;
        DeferredResult<ResponseEntity> deferredResult = new DeferredResult<>(10000L);
        try {
            es = Executors.newScheduledThreadPool(1);
            deferredResultService.process(requestMark, deferredResult);

            es.submit(() -> {
                log.info("----休眠5秒");
                try {
                    TimeUnit.SECONDS.sleep(5);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new BaseRuntimeException(e);
                }
                log.info("----返回结果");
                deferredResultService.setResult(requestMark, ResponseEntity.ok("success"));
            });
        } catch (Exception e) {
            log.error("处理异步请求异常", e);
            deferredResult.setResult(ResponseEntity.ok("error"));
        } finally {
            // 手动关闭线程池
            if (es != null) {
                // 平缓关闭：等待已提交任务执行完毕
                es.shutdown();
            }
        }
        return deferredResult;

    }
}
