package cn.ac.iscas.biz.common.config;

import cn.ac.iscas.common.web.config.apiprefix.*;
import cn.ac.iscas.common.web.config.satoken.SaTokenGlobalLoginProps;
import cn.ac.iscas.common.web.interceptor.AccessLogInterceptor;
import cn.dev33.satoken.interceptor.SaInterceptor;
import cn.dev33.satoken.stp.StpUtil;
import org.springframework.beans.factory.annotation.Autowired;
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
    private ThreadPoolTaskExecutor asyncExecutor;

    @Autowired
    private ApiPrefix apiPrefix;

    @Autowired
    private SaTokenGlobalLoginProps saTokenGlobalLoginProps;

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

        if (saTokenGlobalLoginProps.isEnabled()) {
            // 注册 Sa-Token 拦截器，校验规则为 StpUtil.checkLogin() 登录校验。
            registry.addInterceptor(new SaInterceptor(handle -> StpUtil.checkLogin()))
                    .addPathPatterns("/**")
                    .excludePathPatterns(saTokenGlobalLoginProps.getExcludePathPatterns());
        }
        // 注册 Sa-Token 拦截器，打开注解式鉴权功能
        registry.addInterceptor(new SaInterceptor()).addPathPatterns("/**");

        // 注册 Sa-Token 拦截器，自定义认证规则
//        registry.addInterceptor(new SaInterceptor(handle -> {
//            // 定义路由规则：
//            //    - 登录接口、静态资源、开放接口 放行
//            //    - 其他接口需要登录
//            //    - 特定接口需要指定权限/角色
//            SaRouter.match("/**")  // 匹配所有路由
//                    // 放行的路由（无需登录）
//                    .notMatch("/user/login", "/user/register", "/static/**", "/public/**")
//                    // 要求登录的路由（未登录会抛出 NotLoginException）
//                    .check(r -> StpUtil.checkLogin())
//
//                    // 单独为 /admin/** 路由添加权限校验（需要 admin 角色）
//                    .match("/admin/**")
//                    .check(r -> StpUtil.checkRole("admin"))
//
//                    // 单独为 /order/edit/** 路由添加权限校验（需要 order:edit 权限）
//                    .match("/order/edit/**")
//                    .check(r -> StpUtil.checkPermission("order:edit"));
//        })).addPathPatterns("/**"); // 拦截所有请求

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

