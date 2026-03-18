package cn.ac.iscas.common.aspose.tools;

import com.aspose.pdf.Document;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/**
 *
 * @author zhuquanwen

 * @date 2022/11/29 15:17

 */
class PdfOperateUtilsTest {

    @Test
    void test() throws FileNotFoundException {
        String out = "C:\\Users\\Administrator\\Desktop\\三亚测试\\合并结果.pdf";
        PdfOperateUtils.merge(new Document("C:\\Users\\Administrator\\Desktop\\三亚测试\\一.pdf"),
                new Document("C:\\Users\\Administrator\\Desktop\\三亚测试\\二.pdf"), new FileOutputStream(out));
        Assertions.assertTrue(new File(out).exists());
    }
}