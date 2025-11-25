package cn.ac.iscas.common.tools.either;

/**
 *
 * @author zhuquanwen
 * @date 2021/2/18 15:20
 * 
 */
@FunctionalInterface
public interface CheckedFunction<T, R> {

    /**
     * apply
     * @date 2022/4/18
     * @param t t
     * @return R
     * @throws Exception 异常
     */
    R apply(T t) throws Exception;
}