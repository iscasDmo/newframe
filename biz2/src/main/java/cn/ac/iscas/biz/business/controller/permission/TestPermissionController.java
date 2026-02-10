package cn.ac.iscas.biz.business.controller.permission;

import cn.ac.iscas.common.template.common.ResponseEntity;
import cn.ac.iscas.common.template.exception.LoginException;
import cn.ac.iscas.common.web.config.apiprefix.ApiV1RestController;
import cn.ac.iscas.common.web.service.satoken.LoginService;
import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaCheckRole;
import cn.dev33.satoken.stp.StpUtil;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2026/2/10 9:01
 */
@ApiV1RestController
@RequestMapping("/test-permission")
@RequiredArgsConstructor
public class TestPermissionController {
    private final LoginService loginService;
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserPwd userPwd) throws LoginException {
        // 这里根据实际项目情况修改回调函数，这里只是简单判断用户名密码是否正确
        String token = loginService.login(userPwd.getUsername(), username -> "admin".equals(username) &&
                "admin".equals(userPwd.getPassword()));
        return ResponseEntity.ok(token);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {
        StpUtil.logout();
        return ResponseEntity.ok();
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

    @Data
    public static class UserPwd {
        String username;
        String password;
    }
}
