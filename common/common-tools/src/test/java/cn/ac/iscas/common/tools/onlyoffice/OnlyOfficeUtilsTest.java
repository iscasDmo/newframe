package cn.ac.iscas.common.tools.onlyoffice;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.FileOutputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;

/**
 * @author zhuquanwen
 * @date 2024/1/6 21:57
 */
class OnlyOfficeUtilsTest {

    @Test
    void test() throws NoSuchAlgorithmException, IOException {
        OnlyOfficeUtils.docx2Pdf("http://172.16.10.167:81", "http://192.168.50.49:7901/demo/111.docx",
                new FileOutputStream("d:/tmp/11111.pdf"));
        Assertions.assertTrue(true);
    }

}