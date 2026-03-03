package cn.ac.iscas.common.web.service.satoken;

import cn.ac.iscas.common.template.exception.Exceptions;
import cn.ac.iscas.common.template.exception.LoginException;
import cn.ac.iscas.common.web.util.CacheUtils;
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
    // 密码错误最大次数
    public static final int MAX_ERROR_COUNT = 5;
    // 封禁时间（分钟）
    public static final int LOCK_MINUTES = 10;
    // 存储错误次数的key前缀
    private static final String ERROR_COUNT_KEY = "login_error_count_";
    // 存储首次错误时间的key前缀
    private static final String FIRST_ERROR_TIME_KEY = "login_first_error_time_";


    /**
     * 登录逻辑
     * @date 2026/2/10
     * @param username 用户名
     * @param checkPwd 密码校验逻辑回调
     * @return java.lang.String
     */
    public String login(String username, boolean rememberMe, CheckPwdFunction checkPwd) throws LoginException {
        // 查看账号是否被封禁
        boolean disable = StpUtil.isDisable(username, "login");
        if (disable) {
            long disableTime = StpUtil.getDisableTime(username);
            if (disableTime != -2) {
                throw Exceptions.loginException("账号:[" + username + "]连续登录失败次数过多，已被封禁,剩余封禁时间:[" + disableTime + "]秒");
            }
        }
        boolean checkRes = checkPwd.check(username);
        if (checkRes) {
            // 删除记录的错误次数和时间
            CacheUtils.remove(ERROR_COUNT_KEY + username);
            CacheUtils.remove(FIRST_ERROR_TIME_KEY + username);
            if (rememberMe) {
                // 登录成功，返回token
                StpUtil.login(username);
            } else {
                // 30分钟有效期
                StpUtil.login(username, 30 * 60);
            }
            return StpUtil.getTokenValue();
        } else {
            // 记录错误次数和时间
            int errorCount = recordErrorCount(username);
            if (errorCount >= MAX_ERROR_COUNT) {
                StpUtil.disable(username, "login", LOCK_MINUTES * 60);
                throw Exceptions.loginException("密码错误" + errorCount + "次，账号已被封禁" + LOCK_MINUTES + "分钟");
            }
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

    /**
     * 记录密码错误次数
     * @param username 用户名
     * @return 当前错误次数
     */
    public int recordErrorCount(String username) {
        String countKey = ERROR_COUNT_KEY + username;
        String timeKey = FIRST_ERROR_TIME_KEY + username;

        // 获取当前错误次数，不存在则为0
        Integer count = (Integer) CacheUtils.get(countKey);
        count = count == null ? 0 : count;

        // 如果首次错误时间已经超过封禁时间了，错误次数从头算
        Long firstErrorTime = (Long) CacheUtils.get(timeKey);
        if (firstErrorTime != null && System.currentTimeMillis() - firstErrorTime > LOCK_MINUTES * 60 * 1000) {
            count = 0;
        }

        // 首次错误时记录时间
        if (count == 0) {
            CacheUtils.set(timeKey, System.currentTimeMillis(), (LOCK_MINUTES + 5) * 60);
        }

        // 错误次数+1，设置有效期
        count++;
        CacheUtils.set(countKey, count, (LOCK_MINUTES + 5) * 60);
        return count;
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
