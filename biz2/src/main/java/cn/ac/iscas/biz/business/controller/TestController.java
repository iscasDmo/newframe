package cn.ac.iscas.biz.business.controller;

import cn.ac.iscas.biz.common.aop.AuditLogRecord;
import cn.ac.iscas.common.web.config.apiprefix.ApiV1RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/15 14:08
 */
@ApiV1RestController
@RequestMapping("/test-test")
public class TestController {
    @AuditLogRecord(module = "test", value = "测试接口")
    @GetMapping("/hello")
    public String hello() {
        return "hello";
    }
}
