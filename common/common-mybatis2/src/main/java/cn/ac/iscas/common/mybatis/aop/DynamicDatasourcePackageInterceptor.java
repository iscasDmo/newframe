package cn.ac.iscas.common.mybatis.aop;


import com.baomidou.dynamic.datasource.toolkit.DynamicDataSourceContextHolder;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;

import java.util.Map;


/**
 * 自定义实现基于包名的动态数据源切换拦截器
 * @author zhuquanwen
 * @date 2025/11/20 15:22
 */
@Data
@Slf4j
public class DynamicDatasourcePackageInterceptor implements MethodInterceptor {
    private Map<String, String> packageDsMap;
    private String defaultDsName;

    public DynamicDatasourcePackageInterceptor(Map<String, String> packageDsMap,  String defaultDsName) {
        this.packageDsMap = packageDsMap;
        this.defaultDsName = defaultDsName;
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
        String dsName = defaultDsName;
        // 找到包名和数据源的映射关系，如果没有匹配到则使用默认数据源
        for (Map.Entry<String, String> entry : packageDsMap.entrySet()) {
            if (packageName.startsWith(entry.getKey())) {
                dsName = entry.getValue();
                break;
            }
        }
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
