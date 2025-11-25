package cn.ac.iscas.common.mybatis.extension.aop;


import com.baomidou.dynamic.datasource.toolkit.DynamicDataSourceContextHolder;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;


/**
 * 自定义实现基于包名的动态数据源切换拦截器
 * @author zhuquanwen
 * @date 2025/11/20 15:22
 */
@Data
@Slf4j
public class DynamicDatasourcePackageInterceptor implements MethodInterceptor {
    private String dsName;


    public DynamicDatasourcePackageInterceptor(String dsName) {
        this.dsName = dsName;
    }

    @Override
    public Object invoke(MethodInvocation invocation) throws Throwable {
        Object aThis = invocation.getThis();
        if (aThis == null) {
            return invocation.proceed();
        }
        Class<?> aClass = aThis.getClass();
        String packageName = aClass.getPackageName();
        String className = aClass.getName();
        String methodName = invocation.getMethod().getName();

        log.debug("切换到数据源 {} 执行方法 {}.{}", dsName, className, methodName);
        DynamicDataSourceContextHolder.push(dsName);
        try {
            return invocation.proceed();
        } catch (Exception e) {
            log.error("【自定义Advisor】方法 {}.{} 执行异常: {}", className, methodName, e.getMessage(), e);
            throw e;
        } finally {
            DynamicDataSourceContextHolder.poll();
            log.debug("清除数据源 {} 执行方法 {}.{}", dsName, className, methodName);
        }
    }
}
