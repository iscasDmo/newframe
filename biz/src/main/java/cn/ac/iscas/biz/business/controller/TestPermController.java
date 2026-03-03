package cn.ac.iscas.biz.business.controller;

import cn.ac.iscas.biz.common.aop.AuditLogRecord;
import cn.ac.iscas.common.template.common.ResponseEntity;
import cn.ac.iscas.common.web.config.apiprefix.ApiV1RestController;
import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaCheckRole;
import cn.dev33.satoken.annotation.SaCheckSafe;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/15 14:08
 */
@ApiV1RestController
@RequestMapping("/test-perm")
public class TestPermController {
    @AuditLogRecord(module = "test", value = "测试接口")
    @GetMapping("/hello")
    public String hello() {
        return "hello";
    }

    /**
     * 此接口必须登录
     * */
    @GetMapping("/test1")
    @SaCheckLogin
    public ResponseEntity<String> test1() {
        return ResponseEntity.ok("test1");
    }

    /**
     * 此接口必须有权限user:add
     * */
    @GetMapping("/test2")
    @SaCheckPermission("user:add")
    public ResponseEntity<String> test2() {
        return ResponseEntity.ok("test2");
    }

    /**
     * 此接口必须有角色 admin
     * */
    @GetMapping("/test3")
    @SaCheckRole("admin")
    public ResponseEntity<String> test3() {
        return ResponseEntity.ok("test3");
    }

    /**
     * 此接口必须二级认证通过
     * */
    @GetMapping("/test4")
    @SaCheckSafe
    public ResponseEntity<String> test4() {
        return ResponseEntity.ok("test4");
    }

}
