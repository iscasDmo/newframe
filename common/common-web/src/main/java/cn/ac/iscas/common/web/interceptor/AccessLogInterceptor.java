package cn.ac.iscas.common.web.interceptor;

import cn.ac.iscas.common.web.config.Constants;
import cn.ac.iscas.common.web.util.AccessLogUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jetbrains.annotations.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.lang.Nullable;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.util.Objects;

/**
 * 访问/审计日志
 * @author zhuquanwen
 * @version 1.0
 * @date 2021/8/29 20:42
 * @since jdk1.8
 */
public class AccessLogInterceptor implements HandlerInterceptor, Constants {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, @NotNull Object handler) {
        //将信息绑定在request中
        request.setAttribute(KEY_REQUEST_START_TIME, System.currentTimeMillis());
        return true;
    }

    @Override
    public void postHandle(@NotNull HttpServletRequest request, HttpServletResponse response, @NotNull Object handler,
                           @Nullable ModelAndView modelAndView) {
        boolean condition = Objects.equals(response.getStatus(), HttpStatus.OK.value()) ||
                Objects.equals(response.getStatus(), HttpStatus.NOT_FOUND.value());
        if (condition) {
            AccessLogUtils.log(request, response.getStatus());
        }
    }
}
