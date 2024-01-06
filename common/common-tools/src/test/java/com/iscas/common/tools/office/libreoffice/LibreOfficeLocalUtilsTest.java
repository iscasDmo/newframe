package com.iscas.common.tools.office.libreoffice;

import org.jodconverter.core.document.DefaultDocumentFormatRegistry;
import org.jodconverter.core.office.OfficeException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/1/6 16:44
 */
class LibreOfficeLocalUtilsTest {


    @BeforeAll
    public static void init() throws OfficeException {
        LibreOfficeLocalUtils.init("D:/libreoffice", new int[]{9091, 9092});
    }

    @Test
    public void test() throws IOException, OfficeException {
        try (OutputStream os = new FileOutputStream("d:/tmp/111.pdf");
            OutputStream os2 = new FileOutputStream("D:/tmp/222.pdf");
        ) {
            LibreOfficeLocalUtils.convert(new FileInputStream("d:/tmp/test.docx"), DefaultDocumentFormatRegistry.DOCX,
                    os, DefaultDocumentFormatRegistry.PDF);

            LibreOfficeLocalUtils.convert(new FileInputStream("d:/tmp/test2.docx"), DefaultDocumentFormatRegistry.DOCX,
                    os2, DefaultDocumentFormatRegistry.PDF);
        }
//        LibreOfficeLocalUtils.getManager().stop();
    }

    @Test
    public void test2() throws IOException, OfficeException {
        try (OutputStream os = new FileOutputStream("d:/tmp/aaa.png")) {
            LibreOfficeLocalUtils.docx2Png(new FileInputStream("d:/tmp/test.docx"), os);
        }
        System.out.println(1111);
//        LibreOfficeLocalUtils.getManager().stop();
    }

}