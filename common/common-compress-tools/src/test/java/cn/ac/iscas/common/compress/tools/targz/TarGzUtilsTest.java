package cn.ac.iscas.common.compress.tools.targz;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

/**
 * tarGz 解压缩
 *
 * @author zhuquanwen

 * @date 2022/12/27 13:32

 */
class TarGzUtilsTest {

    @Test
    void uncompress() throws IOException {
        File targetDir = new File("C:\\Users\\Administrator\\Desktop\\数据中台后台\\test\\test");
        TarGzUtils.uncompress(new File("C:\\Users\\Administrator\\Desktop\\数据中台后台\\test\\apache-tomcat-8.5.84.tar.gz"),
                targetDir);
        Assertions.assertTrue(targetDir.exists());
    }

    @Test
    void compress() throws IOException {
        File targetFile = new File("C:\\Users\\Administrator\\Desktop\\数据中台后台\\test\\apache-tomcat-8.5.84.tar.gz");
        TarGzUtils.compress(new File("C:\\Users\\Administrator\\Desktop\\数据中台后台\\test\\apache-tomcat-8.5.84"),
                targetFile);
        Assertions.assertTrue(targetFile.exists());
    }
}