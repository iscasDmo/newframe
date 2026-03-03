package cn.ac.iscas.common.web.service.satoken;

import cn.ac.iscas.common.template.exception.LoginException;
import cn.dev33.satoken.stp.StpUtil;
import org.springframework.stereotype.Service;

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


    @FunctionalInterface
    public interface CheckPwdFunction {
        boolean check(String username) throws LoginException;
    }
}
