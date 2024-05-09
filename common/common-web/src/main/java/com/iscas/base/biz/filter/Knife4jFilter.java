package com.iscas.base.biz.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/5/9 8:40
 */
@Component
public class Knife4jFilter extends OncePerRequestFilter {
    @Value("${springdoc.swagger-ui.enabled: true}")
    private boolean swaggerEnabled;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {
        String servletPath = request.getServletPath();
        String contextPath = request.getContextPath();
        if (!swaggerEnabled && servletPath.startsWith("/doc.html")) {
            response.sendRedirect((contextPath + "/404").replaceAll("//+", "/"));
            return;
        }
        chain.doFilter(request, response);
    }
}
