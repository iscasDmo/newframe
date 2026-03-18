package cn.ac.iscas.common.tools.core.io.file;


import cn.ac.iscas.common.tools.enums.FileTypeEnum;
import lombok.Cleanup;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Base64;

/**
 * 判断文件的类型
 *
 * @author zhuquanwen
 * @date 2019/8/6 9:11
 */
class FileTypeUtilsTests {
    private static byte[] testPicBytes = null;
    /**
     * 准备一张图片
     * */
    @BeforeAll
    static void init1() {
        testPicBytes = Base64.getDecoder().decode(TestFileTypeConstants.TEST_PIC_BASE64);
    }
    @Test
    void test() throws IOException {

        System.out.println("-------FileTypeUtils#getFileType(String path) begin---------");
        File picFile = File.createTempFile("test", ".jpg");
        picFile.deleteOnExit();
        @Cleanup FileOutputStream fos = new FileOutputStream(picFile);
        fos.write(testPicBytes);
        fos.close();
        FileTypeEnum fileType = FileTypeUtils.getFileType(picFile.getAbsolutePath());
        System.out.println(fileType);
        Files.delete(picFile.toPath());
        System.out.println("-------FileTypeUtils#getFileType(String path) end---------");
        Assertions.assertTrue(true);
    }
}
