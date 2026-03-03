package cn.ac.iscas.biz.business.controller.auth;

import cn.ac.iscas.biz.system.model.SysUser;
import cn.ac.iscas.biz.system.service.SysUserService;
import cn.ac.iscas.common.security.tools.BCryptUtils;
import cn.ac.iscas.common.template.common.ResponseEntity;
import cn.ac.iscas.common.template.exception.LoginException;
import cn.ac.iscas.common.web.config.apiprefix.ApiV1RestController;
import cn.ac.iscas.common.web.service.satoken.LoginService;
import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.stp.StpUtil;
import io.swagger.v3.oas.annotations.Operation;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2026/2/10 9:01
 */
@ApiV1RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final LoginService loginService;
    private final SysUserService userService;


    @Operation(summary = "登录")
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserPwd userPwd) throws LoginException {
        // 这里根据实际项目情况修改回调函数，这里只是简单判断用户名密码是否正确
        String token = loginService.login(userPwd.getUsername(), userPwd.isRememberMe(), username -> {
            // 校验用户名和密码,校验成功返回true,校验失败返回false
            SysUser user = userService.lambdaQuery().eq(SysUser::getUsername, username).one();
            if (user == null) {
                return false;
            }
            boolean matches = BCryptUtils.matches(userPwd.getPassword(), user.getPassword());
            if (!matches) {
                return false;
            }
            return true;
        });
        return ResponseEntity.ok(token);
    }

    @Operation(summary = "开启二级认证")
    @SaCheckLogin
    @PostMapping("/open-safe-auth")
    public ResponseEntity<Boolean> safeAuth(String verifyCode) throws LoginException {
        // 模拟一个校验规则，校验验证码是否为666666，实际按需修改
        loginService.openSafeAuth(10 * 60, verifyCode, "666666"::equals);
        return ResponseEntity.ok(true);
    }

    @Operation(summary = "当前会话关闭二级认证")
    @SaCheckLogin
    @PostMapping("/close-safe-auth")
    public ResponseEntity<Boolean> closeSafeAuth() {
        loginService.closeSafeAuth();
        return ResponseEntity.ok(true);
    }

    @Operation(summary = "查看二级认证有效期(秒)")
    @SaCheckLogin
    @PostMapping("/remaining-safe-auth")
    public ResponseEntity<Long> remainingSafeAuth() {
        return ResponseEntity.ok(loginService.remainingSafeAuth());
    }

    @Operation(summary = "根据用户名踢人下线", description = "踢掉当前用户的所有登录会话")
    @SaCheckLogin
    @PostMapping("/kick-user/{username}")
    public ResponseEntity<Boolean> kickUser(@PathVariable String username) {
        loginService.kickUser(username);
        return ResponseEntity.ok(true);
    }

    @Operation(summary = "根据token踢人下线")
    @SaCheckLogin
    @PostMapping("/kick-token")
    public ResponseEntity<Boolean> kickToken(@RequestParam String token) {
        return ResponseEntity.ok(loginService.kickToken(token));
    }

    @Operation(summary = "获取指定用户的登录token")
    @SaCheckLogin
    @PostMapping("/list-token/{username}")
    public ResponseEntity<List<String>> listToken(@PathVariable String username) {
        return ResponseEntity.ok(loginService.listToken(username));
    }

    @Operation(summary = "登出")
    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {
        StpUtil.logout();
        return ResponseEntity.ok();
    }

    @Data
    public static class UserPwd {
        String username;
        String password;
        boolean rememberMe = true;
    }
}
