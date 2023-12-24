package com.iscas.base.biz.service.common;

import com.iscas.base.biz.autoconfigure.okhttp.OkHttpProps;

import java.io.IOException;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/10 19:17
 */
public class Test {
    public static void main(String[] args) throws IOException {
        OkHttpCustomClient okHttpCustomClient = new OkHttpCustomClient(new OkHttpProps());
        String res = okHttpCustomClient.doGet("https://123.56.27.6/lifebook/apis/v1/sms-code?phone=18500971310");
        System.out.println(res);
    }
}
