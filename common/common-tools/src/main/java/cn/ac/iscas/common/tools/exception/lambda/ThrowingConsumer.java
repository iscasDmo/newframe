package cn.ac.iscas.common.tools.exception.lambda;

/**
 * Lambda表达式能够抛出异常的consumer
 *
 * @author zhuquanwen
 * @date 2021/2/17 14:07
 * 
 */
@FunctionalInterface
public interface ThrowingConsumer<T> {
    /**
     * accept
     * @date 2022/4/18
     * @param t t
     * @throws Exception 异常
     */
    void accept(T t) throws Exception;
}