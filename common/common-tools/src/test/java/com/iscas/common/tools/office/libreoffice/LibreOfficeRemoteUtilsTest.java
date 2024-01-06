package com.iscas.common.tools.office.libreoffice;

import org.jodconverter.core.office.OfficeException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.FileOutputStream;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/1/6 13:50
 */
class LibreOfficeRemoteUtilsTest {


    @BeforeAll
    public static void init() throws OfficeException {
        LibreOfficeRemoteUtils.init("http://172.16.10.167:9980");
    }

    @Test
    public void test() throws Exception {
        try (FileOutputStream os = new FileOutputStream("D:\\tmp\\aaa.pdf")){
            LibreOfficeRemoteUtils.docx2Pdf(new FileInputStream("D:\\tmp\\新建文件夹\\步骤.docx"), os);
        }
    }

}