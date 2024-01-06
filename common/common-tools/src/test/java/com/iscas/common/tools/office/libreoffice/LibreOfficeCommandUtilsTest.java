package com.iscas.common.tools.office.libreoffice;

import org.junit.jupiter.api.Test;

import java.io.File;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/1/6 16:18
 */
class LibreOfficeCommandUtilsTest {

    @Test
    public void test() throws Exception {
        File convert = LibreOfficeCommandUtils.convertToPdf("D:\\libreoffice\\program", new File("d:/tmp/test.docx"));
        System.out.println(convert.getAbsolutePath());
    }

}