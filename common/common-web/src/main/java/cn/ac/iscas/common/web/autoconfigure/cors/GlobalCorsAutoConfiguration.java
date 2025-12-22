package cn.ac.iscas.common.web.autoconfigure.cors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/9 10:03
 */
@AutoConfiguration
@EnableConfigurationProperties(CorsProps.class)
public class GlobalCorsAutoConfiguration implements WebMvcConfigurer {
    @Autowired
    private CorsProps corsProps;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // 配置所有接口的跨域规则
        registry.addMapping("/**")
                // 允许的跨域源（如 "https://www.xxx.com"）
                .allowedOriginPatterns(corsProps.getAllowedOriginPatterns())
                // 允许的请求方法
                .allowedMethods(corsProps.getAllowedMethods())
                // 允许响应头
                .exposedHeaders(corsProps.getAllowedExposedHeaders())
                // 允许的请求头（* 表示所有）
                .allowedHeaders(corsProps.getAllowedHeaders())
                // 是否允许携带 Cookie（true 时 allowedOriginPatterns 不能为 *，需指定具体源）
                .allowCredentials("true".equals(corsProps.getAllowedCredentials()))
                // 预检请求缓存时间（秒），避免频繁发 OPTIONS 请求
                .maxAge(Long.parseLong(corsProps.getMaxAge()));
    }
}
