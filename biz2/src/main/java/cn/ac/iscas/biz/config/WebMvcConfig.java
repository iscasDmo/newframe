package cn.ac.iscas.biz.config;

import cn.ac.iscas.common.web.config.apiprefix.*;
import cn.ac.iscas.common.web.interceptor.AccessLogInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.servlet.config.annotation.*;

/**
 *
 * @author zhuquanwen
 * @date 2020/8/28 21:02
 */
@SuppressWarnings("unused")
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    @Autowired
    @Qualifier("asyncExecutor")
    private ThreadPoolTaskExecutor asyncExecutor;

    @Autowired
    private ApiPrefix apiPrefix;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/webjars/**")
                .addResourceLocations("classpath:/META-INF/resources/webjars/");
    }

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/swagger-ui/")
                .setViewName("forward:/swagger-ui/index.html");
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 添加拦截器，配置拦截地址
        registry.addInterceptor(new AccessLogInterceptor())
                .addPathPatterns("/**")
                .excludePathPatterns("/404");
//                .excludePathPatterns("/login","/userLogin")
//                .excludePathPatterns("/image/**");
    }


    @Override
    public void configureAsyncSupport(AsyncSupportConfigurer configurer) {
        configurer.setTaskExecutor(asyncExecutor);
    }

    @Override
    public void configurePathMatch(PathMatchConfigurer configurer) {
        configurer.addPathPrefix(apiPrefix.getV1(), c -> c.isAnnotationPresent(ApiV1RestController.class));
        configurer.addPathPrefix(apiPrefix.getV2(), c -> c.isAnnotationPresent(ApiV2RestController.class));
        configurer.addPathPrefix(apiPrefix.getV3(), c -> c.isAnnotationPresent(ApiV3RestController.class));
        configurer.addPathPrefix(apiPrefix.getV4(), c -> c.isAnnotationPresent(ApiV4RestController.class));
        configurer.addPathPrefix(apiPrefix.getV5(), c -> c.isAnnotationPresent(ApiV5RestController.class));
    }
}

