package cn.ac.iscas.common.tools.libreoffice;

import org.jodconverter.core.office.OfficeException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.FileOutputStream;

/**
 * @author zhuquanwen
 * @date 2024/1/6 13:50
 */
class LibreOfficeRemoteUtilsTest {


    @BeforeAll
    static void init() throws OfficeException {
        LibreOfficeRemoteUtils.init("http://172.16.10.167:9980");
    }

    @Test
    void test() throws Exception {
        try (FileOutputStream os = new FileOutputStream("D:\\tmp\\aaa.pdf")){
            LibreOfficeRemoteUtils.docx2Pdf(new FileInputStream("D:\\tmp\\新建文件夹\\步骤.docx"), os);
        }
        Assertions.assertTrue(true);
    }

}