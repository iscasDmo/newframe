package cn.ac.iscas.common.web.filter;

import cn.dev33.satoken.stp.StpUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.*;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2026/2/10 11:08
 */
@Component
@ConditionalOnProperty(prefix = "sa-token", name = "simulate-admin", havingValue = "true")
public class SimulateAdminFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {
        // 模拟admin用户
        StpUtil.login("admin");
        String tokenValue = StpUtil.getTokenValue();

        CustomHeaderRequestWrapper wrapper = new CustomHeaderRequestWrapper(request);
        wrapper.addHeader("Authorization", tokenValue);
        chain.doFilter(wrapper, response);
    }

    /**
     * 自定义请求包装类，用于添加/修改请求头
     */
    public class CustomHeaderRequestWrapper extends HttpServletRequestWrapper {

        // 存储自定义的header
        private final Map<String, String> customHeaders = new HashMap<>();

        // 构造方法：传入原始request和自定义header
        public CustomHeaderRequestWrapper(HttpServletRequest request) {
            super(request);
            Enumeration<String> headerNames = request.getHeaderNames();
            while (headerNames.hasMoreElements()) {
                String headerName = headerNames.nextElement();
                String headerValue = request.getHeader(headerName);
                customHeaders.put(headerName, headerValue);
            }
        }

        public void addHeader(String name, String value) {
            customHeaders.put(name, value);
        }

        // 重写获取单个header的方法
        @Override
        public String getHeader(String name) {
            // 先查自定义header，没有则查原始request
            String customHeader = customHeaders.get(name);
            if (customHeader != null) {
                return customHeader;
            }
            return super.getHeader(name);
        }

        // 重写获取多个同名header的方法
        @Override
        public Enumeration<String> getHeaders(String name) {
            // 合并自定义header和原始header
            List<String> headers = new ArrayList<>();
            if (customHeaders.containsKey(name)) {
                headers.add(customHeaders.get(name));
            }
            Enumeration<String> originalHeaders = super.getHeaders(name);
            while (originalHeaders.hasMoreElements()) {
                headers.add(originalHeaders.nextElement());
            }
            return Collections.enumeration(headers);
        }

        // 重写获取所有header名称的方法
        @Override
        public Enumeration<String> getHeaderNames() {
            // 合并自定义header名称和原始header名称
            Set<String> headerNames = new HashSet<>(customHeaders.keySet());
            Enumeration<String> originalHeaderNames = super.getHeaderNames();
            while (originalHeaderNames.hasMoreElements()) {
                headerNames.add(originalHeaderNames.nextElement());
            }
            return Collections.enumeration(headerNames);
        }
    }

}
