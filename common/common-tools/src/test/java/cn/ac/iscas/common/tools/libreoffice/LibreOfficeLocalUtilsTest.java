package cn.ac.iscas.common.tools.libreoffice;

import org.jodconverter.core.document.DefaultDocumentFormatRegistry;
import org.jodconverter.core.office.OfficeException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/**
 * @author zhuquanwen
 * @date 2024/1/6 16:44
 */
class LibreOfficeLocalUtilsTest {


    @BeforeAll
    static void init() throws OfficeException {
        LibreOfficeLocalUtils.init("D:/libreoffice", new int[]{9091, 9092});
    }

    @Test
    void test() throws IOException, OfficeException {
        try (OutputStream os = new FileOutputStream("d:/tmp/111.pdf");
            OutputStream os2 = new FileOutputStream("D:/tmp/222.pdf");
        ) {
            LibreOfficeLocalUtils.convert(new FileInputStream("d:/tmp/test.docx"), DefaultDocumentFormatRegistry.DOCX,
                    os, DefaultDocumentFormatRegistry.PDF);

            LibreOfficeLocalUtils.convert(new FileInputStream("d:/tmp/test2.docx"), DefaultDocumentFormatRegistry.DOCX,
                    os2, DefaultDocumentFormatRegistry.PDF);
        }
        Assertions.assertTrue(true);
    }

    @Test
    void test2() throws IOException, OfficeException {
        try (OutputStream os = new FileOutputStream("d:/tmp/aaa.png")) {
            LibreOfficeLocalUtils.docx2Png(new FileInputStream("d:/tmp/test.docx"), os);
        }
        System.out.println(1111);
        Assertions.assertTrue(true);
    }

}