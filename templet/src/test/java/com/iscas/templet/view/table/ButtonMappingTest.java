package com.iscas.templet.view.table;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/3/6 10:39
 */
class ButtonMappingTest {

    @Test
    void testBuilder() {
        ButtonMapping buttonMapping = ButtonMapping.builder()
                .setUrl("111")
                .setMethod(HttpMethod.DELETE)
                .setLabel("111")
                .build();
        System.out.println(buttonMapping);
        Assertions.assertNotNull(buttonMapping);
    }

}