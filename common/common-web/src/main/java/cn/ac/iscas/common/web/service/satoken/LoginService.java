package cn.ac.iscas.common.web.service.satoken;

import cn.ac.iscas.common.template.exception.LoginException;
import cn.dev33.satoken.stp.StpUtil;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2026/2/10 8:49
 */
@Service
public class LoginService {

    /**
     * 登录逻辑
     * @date 2026/2/10
     * @param username 用户名
     * @param checkPwd 密码校验逻辑回调
     * @return java.lang.String
     */
    public String login(String username, boolean rememberMe, CheckPwdFunction checkPwd) throws LoginException {
        boolean checkRes = checkPwd.check(username);
        if (checkRes) {
            if (rememberMe) {
                // 登录成功，返回token
                StpUtil.login(username);
            } else {
                // 30分钟有效期
                StpUtil.login(username, 30 * 60);
            }
            return StpUtil.getTokenValue();
        } else {
            throw new LoginException("用户名或密码错误");
        }
    }

    /**
     * 开启二级认证
     * @date 2026/03/03
     * @param timeout 二级认证有效期(秒)
     * @param verifyCode 二级认证的验证码或二级密码
     * @param checkSafeAuth 二级认证校验逻辑回调
     * @return java.lang.String
     */
    public void openSafeAuth(int timeout, String verifyCode, CheckSafeAuthCodeFunction checkSafeAuth) throws LoginException {
        boolean check = checkSafeAuth.check(verifyCode);
        // 模拟验证码校验,实际需对接短信/邮箱等验证系统,或者也可以设置二级密码
        if (check) {
            // 开启二级认证，有效期300秒（10分钟）
            StpUtil.openSafe(timeout);
        } else {
            throw new LoginException("验证码错误，二级认证失败");
        }
    }

    public void closeSafeAuth() {
        StpUtil.closeSafe();
    }

    public long remainingSafeAuth() {
        return StpUtil.getSafeTime();
    }

    public void kickUser(String username) {
        // 踢掉指定账号ID的所有登录会话
        StpUtil.kickout(username);
    }

    public boolean kickToken(String token) {
        //直接注销指定的Token
        StpUtil.logoutByTokenValue(token);
        // 可选：验证Token是否已失效
        return !StpUtil.isLogin(token);
    }

    public List<String> listToken(String username) {
        return StpUtil.getTokenValueListByLoginId(username);
    }

    @FunctionalInterface
    public interface CheckPwdFunction {
        boolean check(String username) throws LoginException;
    }

    @FunctionalInterface
    public interface CheckSafeAuthCodeFunction {
        boolean check(String verifyCode) throws LoginException;
    }
}
