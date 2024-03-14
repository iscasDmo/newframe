package com.iscas.templet.view.table;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/3/7 8:25
 */
class ComboboxDataTest {

    @Test
    void test1() {
        ComboboxData comboboxData1 = ComboboxData.wrapper("开始", 1);
        Assertions.assertNotNull(comboboxData1);

        ComboboxData comboboxData2 = ComboboxData.builder()
                .setLabel("开始")
                .setValue(1)
                .build();
        Assertions.assertNotNull(comboboxData2);
    }

}