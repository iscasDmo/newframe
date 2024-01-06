package com.iscas.common.tools.linux;


import com.iscas.common.tools.office.jacob.Word2Pdf;
import com.iscas.common.tools.pdfword.linux.LinuxWord2Pdf;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.io.IOException;

/**
 * linux下word转PDF测试
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2020/12/22 18:07
 * @since jdk1.8
 */
public class LinuxWord2PDFTests {

    @Test
    @Disabled
    public void test() throws IOException, InterruptedException {
        LinuxWord2Pdf.wordToPdf("C:\\Users\\Administrator\\Desktop\\test.docx", "d:/tmp/test.pdf");
    }

    @Test
    public void testConvert() {
        Word2Pdf.wordToPdf("C:\\Users\\Administrator\\Desktop\\test.docx", "C:\\Users\\Administrator\\Desktop\\test2.pdf");
    }

}
