package cn.ac.iscas.common.mybatis.extension.aop;

import org.aopalliance.aop.Advice;
import org.aopalliance.intercept.MethodInterceptor;
import org.springframework.aop.Pointcut;
import org.springframework.aop.aspectj.AspectJExpressionPointcut;
import org.springframework.aop.support.AbstractPointcutAdvisor;

import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * 自定义实现基于包名的动态数据源切面
 * @author zhuquanwen
 * @date 2025/11/20 15:22
 */
public class DynamicDatasourcePackageAdvisor extends AbstractPointcutAdvisor {

    private final Advice advice;
    private final Pointcut pointcut;
    private final String packageName;


    public DynamicDatasourcePackageAdvisor(MethodInterceptor advice, String packageName) {
        this.advice = advice;
        this.packageName = packageName;
        pointcut = buildPointcut();
    }

    private Pointcut buildPointcut() {
        AspectJExpressionPointcut pointcut = new AspectJExpressionPointcut();
        String expressionFormatter = "execution(* %s..*.*(..))";
        // 将多个包名转换为AspectJ表达式
        String expression = Arrays.stream(packageName.split(","))
                .map(key -> String.format(expressionFormatter, key))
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
