package com.iscas.common.tools.office.pdfbox;

import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.IOException;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/1/6 21:10
 */
class PdfboxUtilsTest {

    @Test
    public void test() throws IOException {
        PdfboxUtils.pdf2Png(new FileInputStream("d:/tmp/test2.pdf"), "d:/tmp/test");
    }

}