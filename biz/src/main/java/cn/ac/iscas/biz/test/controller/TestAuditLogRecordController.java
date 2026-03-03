package cn.ac.iscas.biz.test.controller;

import cn.ac.iscas.biz.system.aop.AuditLogRecord;
import cn.ac.iscas.common.template.common.ResponseEntity;
import cn.ac.iscas.common.web.config.apiprefix.ApiV1RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/22 13:45
 */
@ApiV1RestController
@RequestMapping("/test/audit-log-record")
public class TestAuditLogRecordController {


    @GetMapping
    @AuditLogRecord(value = "测试", module = "xxxx")
    public ResponseEntity<String> testLogRecord() {
        return ResponseEntity.ok("success");
    }
}
