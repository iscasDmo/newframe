package com.iscas.common.tools.office.onlyoffice;

import org.junit.jupiter.api.Test;

import java.io.FileOutputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/1/6 21:57
 */
class OnlyOfficeUtilsTest {

    @Test
    public void test() throws NoSuchAlgorithmException, IOException {
        OnlyOfficeUtils.docx2Pdf("http://172.16.10.167:81", "http://192.168.50.49:7901/demo/111.docx",
                new FileOutputStream("d:/tmp/11111.pdf"));
    }

}