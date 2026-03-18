package cn.ac.iscas.common.tools.libreoffice;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.File;

/**
 * @author zhuquanwen
 * @date 2024/1/6 16:18
 */
class LibreOfficeCommandUtilsTest {

    @Test
    void test() throws Exception {
        File convert = LibreOfficeCommandUtils.convertToPdf("D:\\libreoffice\\program", new File("d:/tmp/test.docx"));
        System.out.println(convert.getAbsolutePath());
        Assertions.assertTrue(true);
    }

}