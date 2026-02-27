package cn.ac.iscas.biz.test.controller;

import cn.ac.iscas.common.web.aop.norepeat.submit.NoRepeatSubmit;
import cn.ac.iscas.common.web.config.apiprefix.ApiV1RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.concurrent.TimeUnit;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/11 14:11
 */
@ApiV1RestController
@RequestMapping("/test/no-repeat-submit")
public class TestNoRepeatSubmitController {

    @GetMapping("/test")
    @NoRepeatSubmit
    public String test() throws InterruptedException {
        TimeUnit.SECONDS.sleep(20);
        return "test";
    }
}
