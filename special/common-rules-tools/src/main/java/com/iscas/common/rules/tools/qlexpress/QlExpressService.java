package com.iscas.common.rules.tools.qlexpress;

import com.ql.util.express.ExpressRunner;
import com.ql.util.express.IExpressContext;

import java.lang.reflect.Method;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2024/11/7 14:53
 */

public class QlExpressService {
    private ExpressRunner runner;

    public QlExpressService() {
        runner = new ExpressRunner();
    }

    /**
     * 添加自定义函数
     * @since jdk1.8
     * @date 2024/11/7
     * @param name 名
     * @param method Method对象
     */
    public void addFunction(String name, Method method) throws Exception {
        runner.addFunctionOfClassMethod(name, method.getDeclaringClass().getName(), method.getName(), method.getParameterTypes(), null);
    }

    /**
     * 执行表达式
     * @since jdk1.8
     * @date 2024/11/7
     * @param express 表达式
     * @param context 上下文信息
     * @return java.lang.Object
     */
    public Object execute(String express, IExpressContext<String, Object> context) throws Exception {
        return runner.execute(express, context, null, true, false);
    }

}
