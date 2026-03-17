package cn.ac.iscas.common.rocksdb.tools;

import java.util.Collection;

/**
 *
 * @author zhuquanwen

 * @date 2022/12/27 17:25
 
 */
public class CollectionUtils {
    private CollectionUtils() {}

    public static boolean isEmpty(Collection collection) {
        return collection == null || collection.size() == 0;
    }
}
