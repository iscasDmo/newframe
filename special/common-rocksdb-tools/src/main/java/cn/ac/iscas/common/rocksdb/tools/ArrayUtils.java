package cn.ac.iscas.common.rocksdb.tools;

/**
 *
 * @author zhuquanwen

 * @date 2022/12/27 17:06

 */
public class ArrayUtils {
    private ArrayUtils() {}

    public static boolean isEmpty(byte[] ts) {
        return ts == null || ts.length == 0;
    }
}
