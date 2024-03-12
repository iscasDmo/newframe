package com.iscas.templet.view.table;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/3/7 13:24
 */
class TableResponseDataTest {

    @Test
    public void test() {
        Object o = new Object();
        List<Object> ts = new ArrayList<>();
        ts.add(o);

        TableResponseData<Object> responseData = TableResponseData.builder()
                .setRows(1L)
                .setData(ts)
                .build();
        System.out.println(responseData);
        Assertions.assertNotNull(ts);
    }

}