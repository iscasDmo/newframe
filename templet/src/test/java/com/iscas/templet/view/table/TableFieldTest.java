package com.iscas.templet.view.table;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/3/7 11:08
 */
class TableFieldTest {

    @Test
    void test() {
        TableField tableField = TableField.builder()
                .setField("name")
                .setHeader("名字")
                .build();
        System.out.println(tableField);
        Assertions.assertNotNull(tableField);
    }

}