package com.iscas.common.clamav.tools;

import com.iscas.common.clamav.tools.exception.ClamAVClientException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/8/7 10:00
 */
class ClamAVUtilsTest {
    @BeforeAll
    public static void init() {
        ClamAVUtils.init("172.16.10.161", 3310, 600000);
    }

    /**
     * 扫描一个文件
     * */
    @Test
    public void scan() throws IOException, ClamAVClientException {
        try (InputStream is = new FileInputStream("d:/tmp/dmo_test.sql")) {
            ClamAVResEnum scan = ClamAVUtils.scan(is);
            System.out.println(scan);
            Assertions.assertEquals(scan, ClamAVResEnum.OK);
        }
    }

}