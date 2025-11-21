package cn.ac.iscas.common.mybatis.aop;

import org.aopalliance.aop.Advice;
import org.aopalliance.intercept.MethodInterceptor;
import org.springframework.aop.Pointcut;
import org.springframework.aop.aspectj.AspectJExpressionPointcut;
import org.springframework.aop.support.AbstractPointcutAdvisor;

import java.util.Map;
import java.util.stream.Collectors;

/**
 * 自定义实现基于包名的动态数据源切面
 * @author zhuquanwen
 * @date 2025/11/20 15:22
 */
public class DynamicDatasourcePackageAdvisor extends AbstractPointcutAdvisor {

    private final Advice advice;
    private final Pointcut pointcut;
    private Map<String, String> packageDsMap;


    public DynamicDatasourcePackageAdvisor(MethodInterceptor advice, Map<String, String> packageDsMap) {
        this.advice = advice;
        this.packageDsMap = packageDsMap;
        pointcut = buildPointcut();
    }

    private Pointcut buildPointcut() {
        AspectJExpressionPointcut pointcut = new AspectJExpressionPointcut();
        String expressionFormatter = "execution(* %s..*.*(..))";
        // 将多个包名转换为AspectJ表达式
        String expression = packageDsMap.keySet().stream().map(key -> String.format(expressionFormatter, key))
                .collect(Collectors.joining(" || "));
        pointcut.setExpression(expression);
        return pointcut;
    }

    @Override
    public Pointcut getPointcut() {
        return pointcut;
    }

    @Override
    public Advice getAdvice() {
        return advice;
    }
}
