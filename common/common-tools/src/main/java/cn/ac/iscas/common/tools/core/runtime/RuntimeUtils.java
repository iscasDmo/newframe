package cn.ac.iscas.common.tools.core.runtime;

import java.lang.management.ManagementFactory;

/**
 *
 * @author zhuquanwen
 * @date 2021/7/31 13:21
 * 
 */
@SuppressWarnings("unused")
public class RuntimeUtils {
    private RuntimeUtils() {}

    /**
     * 获取当前的进程号
     * */
    public static Integer getCurrentPid() {
        String name = ManagementFactory.getRuntimeMXBean().getName();
        String[] names = name.split("@");
        return Integer.parseInt(names[0]);
    }
}