package com.iscas.templet.view.table;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/3/7 8:34
 */
class ComboboxResponseTest {
    @Test
    void test() {
        List<ComboboxData<Void>> comboboxDatas = ComboboxData.commonCombobox(new String[]{"1", "2", "3"});
        ComboboxResponse comboboxResponse = ComboboxResponse.ok(comboboxDatas);
        System.out.println(comboboxResponse);
        Assertions.assertNotNull(comboboxResponse);
    }

}