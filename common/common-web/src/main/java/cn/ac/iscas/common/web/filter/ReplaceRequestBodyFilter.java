package cn.ac.iscas.common.web.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jetbrains.annotations.NotNull;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 *
 *  替换请求体过滤器，使得requestbody可以被多次获取使用
 *
 * @author zhuquanwen
 * @date 2022/2/21 15:52
 */
public class ReplaceRequestBodyFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(@NotNull HttpServletRequest request,
                                    @NotNull HttpServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest requestWrapper = new RequestWrapper(request);
        chain.doFilter(requestWrapper, response);
    }
}
