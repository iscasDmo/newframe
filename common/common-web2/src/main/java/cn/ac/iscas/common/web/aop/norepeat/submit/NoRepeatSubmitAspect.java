package cn.ac.iscas.common.web.aop.norepeat.submit;

import cn.ac.iscas.common.template.exception.Exceptions;
import cn.ac.iscas.common.web.config.norepeat.submit.NoRepeatSubmitProps;
import cn.ac.iscas.common.web.config.norepeat.submit.NoRepeatSubmits;
import cn.ac.iscas.common.web.service.RedissonService;
import cn.ac.iscas.common.web.util.SpringUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import static cn.ac.iscas.common.web.config.norepeat.submit.NoRepeatSubmitLockType.JVM;
import static cn.ac.iscas.common.web.config.norepeat.submit.NoRepeatSubmitLockType.REDIS;

/**
 * @author zhuquanwen
 * @date 2019/5/27 21:11
 */
@SuppressWarnings("unused")
@Aspect
@Component
@ConditionalOnProperty(prefix = "iscas.norepeat.submit", name = "enabled", havingValue = "true")
@Slf4j
public class NoRepeatSubmitAspect {
    @Autowired
    private ApplicationContext applicationContext;
    @Autowired
    private NoRepeatSubmitProps noRepeatSubmitProps;

    @Pointcut(value = "@annotation(cn.ac.iscas.common.web.aop.norepeat.submit.NoRepeatSubmit) || " +
            "@within(cn.ac.iscas.common.web.aop.norepeat.submit.NoRepeatSubmit)")
    public void pointcut() {
    }

    @Around("pointcut()")
    public Object around(final ProceedingJoinPoint joinPoint) throws Throwable {

//        String token = AuthUtils.getToken();
//        HttpServletRequest request = SpringUtils.getRequest();
//        String key;
//        if (token == null) {
//            //如果token为空，使用HttpSession的ID
//            token = request.getSession().getId();
//        }
        HttpServletRequest request = SpringUtils.getRequest();
        // 绑定一个此次Http请求,多次嵌套调用的次数
        Integer callMethodCount = (Integer) request.getAttribute("callMethodCount");
        callMethodCount = Objects.isNull(callMethodCount) ? 0 : callMethodCount;
        request.setAttribute("callMethodCount", ++callMethodCount);

        HttpSession session = request.getSession();
        if (session == null) {
            return joinPoint.proceed();
        }
        // todo TOKEN
        String token = session.getId();
        String key = "norepeat_submit_" + token + "->" + request.getRequestURI() + "__" + request.getMethod() + "___" + callMethodCount;
        log.debug("----生成复重复提交key为:{}", key);
        if (JVM.equals(noRepeatSubmitProps.getType())) {
            try {
                String cacheValue = UUID.randomUUID().toString();
                String flag = NoRepeatSubmits.REQUESTS.computeIfAbsent(key, k -> cacheValue);
                if (!flag.equals(cacheValue)) {
                    throw Exceptions.repeatSubmitException("重复提交的请求", String.format("请求：[%s]，重复提交", request.getRequestURI()));
                }
                return joinPoint.proceed();
            } finally {
                NoRepeatSubmits.REQUESTS.remove(key);
            }
        } else if (REDIS.equals(noRepeatSubmitProps.getType())) {
            RedissonService redissonService = SpringUtils.getBeanProvider(RedissonService.class).getIfAvailable();
            if (Objects.isNull(redissonService)) {
                throw Exceptions.repeatSubmitException("无法执行防重复提交校验，Redisson未配置或Redis未启用");
            }
            try {
                if (!redissonService.getLock(key).tryLock(20L, 3600000L, TimeUnit.MILLISECONDS)) {
                    throw Exceptions.repeatSubmitException("重复提交的请求", String.format("请求：[%s]，重复提交", request.getRequestURI()));
                }
                return joinPoint.proceed();
            } finally {
                redissonService.unlock(key);
            }
        } else {
            throw Exceptions.repeatSubmitException("不支持的防重复提交类型:" + noRepeatSubmitProps.getType());
        }
    }
}
