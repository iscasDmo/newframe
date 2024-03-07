package com.iscas.templet.view.table;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/3/6 17:25
 */
class ButtonSettingTest {

    @Test
    void test() {
        ButtonSetting bs = ButtonSetting.builder()
                .setField("11")
                .build();
        System.out.println(bs);
        Assertions.assertNotNull(bs);
    }

}