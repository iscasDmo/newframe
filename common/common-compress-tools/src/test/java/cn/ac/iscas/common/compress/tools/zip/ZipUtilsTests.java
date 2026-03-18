package cn.ac.iscas.common.compress.tools.zip;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.File;

/**
 * zip工具测试
 *
 * @author zhuquanwen
 * @date 2019/4/30 13:59
 *
 */
class ZipUtilsTests {

    /**
     * 压缩
     * */
    @Test
    void test() throws Exception {
        long start = System.currentTimeMillis();
        String destinationPath = "c:/tmp/testZip.zip";
        ZipUtils.toZip("c:/tmp/test", destinationPath, "gbk");
        System.out.println("耗时:" + (System.currentTimeMillis() - start) + "毫秒");
        Assertions.assertTrue(new File(destinationPath).exists());
    }

    /**
     * 解压缩
     * */
    @Test
    void test2() throws Exception {
        long start = System.currentTimeMillis();
        String destDirPath = "c:/tmp/testZip2";
        ZipUtils.unZip(new File("c:/tmp/testZip.zip/test.zip"), destDirPath, "gbk");
        System.out.println("耗时:" + (System.currentTimeMillis() - start) + "毫秒");
        Assertions.assertTrue(new File(destDirPath).exists());
    }
}
