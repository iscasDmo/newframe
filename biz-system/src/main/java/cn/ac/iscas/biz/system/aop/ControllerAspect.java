package cn.ac.iscas.biz.system.aop;

import cn.ac.iscas.common.template.common.ResponseEntity;
import cn.ac.iscas.common.web.config.StaticInfo;
import cn.ac.iscas.common.web.util.SpringUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

/**
 * 这个类没有写在common-web下的原因是AOP 切入点 对应表达式的包名 没法在父模块定义
 *
 * @author zhuquanwen
 * @date 2018/10/9 13:56
 */
@SuppressWarnings({"unused", "rawtypes"})
@Aspect
@Component
@Slf4j
public class ControllerAspect {

    /**
     * 定义拦截规则：拦截cn.ac.iscas.biz.controller..*(..))包下面的所有类中
     */
    @Pointcut("execution(* cn.ac.iscas.biz..controller..*.*(..)) || execution(* cn.ac.iscas.biz.test.controller..*.*(..))")
    public void controllerMethodPointcut() {
    }

    @Around(value = "controllerMethodPointcut()")
    public Object around(final ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        StaticInfo.START_TIME_THREAD_LOCAL.set(start);
        HttpServletRequest request = SpringUtils.getRequest();
        // 记录下请求内容
        if (request != null) {
            log.debug("URL : " + request.getRequestURL().toString());
            log.debug("HTTP_METHOD : " + request.getMethod());
            log.debug("IP : " + request.getRemoteAddr());
            log.debug("CLASS_METHOD : " + joinPoint.getSignature().getDeclaringTypeName() + "." + joinPoint.getSignature().getName());
        }

        Object result = joinPoint.proceed();
        if (request != null) {
            //如果是ResponseEntity类型那么直接注入值
            if (result instanceof ResponseEntity responseEntity) {
                responseEntity.setTookInMillis(System.currentTimeMillis() - start);
                //注入requestURL
                responseEntity.setRequestURL(request.getRequestURI());
            }
        }
        return result;
    }
}
