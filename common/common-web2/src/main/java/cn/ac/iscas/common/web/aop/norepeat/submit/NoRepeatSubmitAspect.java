package cn.ac.iscas.common.web.aop.norepeat.submit;

import cn.ac.iscas.common.web.config.norepeat.submit.NoRepeatSubmitBean;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

/**
 * @author zhuquanwen
 * @date 2019/5/27 21:11
 */
@SuppressWarnings("unused")
@Aspect
@Component
@Slf4j
public class NoRepeatSubmitAspect {
    @Autowired
    private ApplicationContext applicationContext;

    @Pointcut(value = "@annotation(cn.ac.iscas.common.web.aop.norepeat.submit.NoRepeatSubmit)")
    public void pointcut() {
    }

    @Around("pointcut()")
    public Object around(final ProceedingJoinPoint joinPoint) throws Throwable {
        return joinPoint.proceed();

//        NoRepeatSubmitBean noRepeatSubmitBean = null;
//        try {
//            noRepeatSubmitBean = applicationContext.getBean(NoRepeatSubmitBean.class);
//        } catch (Exception e) {
//            log.warn("获取NoRepeatSubmitBean出错", e);
//        }
//        String token = AuthUtils.getToken();
//        HttpServletRequest request = SpringUtils.getRequest();
//        String key;
//        if (token == null) {
//            //如果token为空，使用HttpSession的ID
//            token = request.getSession().getId();
//        }
//        key = token + "->" + request.getRequestURI();
//        if (noRepeatSubmitBean != null) {
//            switch (noRepeatSubmitBean.getLockType()) {
//                case JVM ->  {
//                    synchronized (key.intern()) {
//                        if (CaffCacheUtils.get(key) != null) {
//                            throw Exceptions.repeatSubmitException("重复提交的请求", String.format("请求：[%s]，重复提交", request.getRequestURI()));
//                        }
//                        CaffCacheUtils.set(key, new Object());
//                    }
//                }
//                case REDIS -> {
//                    INoRepeatSubmitRedisHandler redisHandler = applicationContext.getBean(INoRepeatSubmitRedisHandler.class);
//                    if (!redisHandler.check(key)) {
//                        throw Exceptions.repeatSubmitException("重复提交的请求", String.format("请求：[%s]，重复提交", request.getRequestURI()));
//                    }
//                }
//                default -> throw Exceptions.formatRepeatSubmitException("不支持的类型:[{}]", noRepeatSubmitBean.getLockType());
//            }
//        }
//
//        try {
//            Object obj = joinPoint.proceed();
//            removeKey(noRepeatSubmitBean, key);
//            return obj;
//        } catch (RepeatSubmitException e) {
//            throw e;
//        } catch (Throwable e) {
//            removeKey(noRepeatSubmitBean, key);
//            throw e;
//        }
    }


//    private void removeKey(NoRepeatSubmitBean noRepeatSubmitBean, String key) {
//        if (noRepeatSubmitBean != null && key != null) {
//            switch (noRepeatSubmitBean.getLockType()) {
//                case JVM -> {
//                    synchronized (key.intern()) {
//                        CaffCacheUtils.remove(key);
//                    }
//                }
//                case REDIS -> applicationContext.getBean(INoRepeatSubmitRedisHandler.class).remove(key);
//                default -> {}
//            }
//        }
//    }

}
