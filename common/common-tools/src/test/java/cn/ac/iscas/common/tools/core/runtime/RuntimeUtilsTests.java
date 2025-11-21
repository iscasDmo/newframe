package cn.ac.iscas.common.tools.core.runtime;

import org.junit.jupiter.api.Test;

/**
 *
 *
 * @author zhuquanwen
 * @date 2021/7/31 16:32
 */
public class RuntimeUtilsTests {
    @Test
    public void pidTest() {
        System.out.println(RuntimeUtils.getCurrentPid());
    }
}
