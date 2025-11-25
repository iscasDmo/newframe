package cn.ac.iscas.common.tools.exception.lambda;

/**
 * Lambda表达式能够抛出异常的supplier
 *
 * @author zhuquanwen
 * @date 2021/2/17 14:07
 */
@FunctionalInterface
public interface ThrowingSupplier<T> {
    /**
     * get
     * @date 2022/4/18
     * @return T
     * @throws Exception e
     */
    T get() throws Exception;
}