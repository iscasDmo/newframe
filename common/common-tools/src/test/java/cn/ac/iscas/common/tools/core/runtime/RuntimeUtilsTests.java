package cn.ac.iscas.common.tools.core.runtime;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 *
 *
 * @author zhuquanwen
 * @date 2021/7/31 16:32
 */
class RuntimeUtilsTests {
    @Test
    void pidTest() {
        Integer currentPid = RuntimeUtils.getCurrentPid();
        System.out.println(currentPid);
        Assertions.assertNotNull(currentPid);
    }
}
