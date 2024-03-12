package com.iscas.templet.view.table;

import com.iscas.templet.dynamic.TestBean;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/3/6 10:31
 */
class TableResponseTest {

    @Test
    void emptyResponse() {
    }

    @Test
    void wrapper() {
        TestBean testBean = new TestBean();
        List<TestBean> list = new ArrayList<>();
        list.add(testBean);
        TableResponse<TestBean> response = TableResponse.ok(10, list);
        System.out.println(response);
    }
}