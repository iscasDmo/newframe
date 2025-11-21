package cn.ac.iscas.common.compress.tools.zip;


import org.junit.jupiter.api.Test;

import java.io.File;

/**
 * zip工具测试
 *
 * @author zhuquanwen
 * @date 2019/4/30 13:59
 *
 */
public class ZipUtilsTests {

    /**
     * 压缩
     * */
    @Test
//    @Disabled
    public void test() throws Exception {
        long start = System.currentTimeMillis();
        ZipUtils.toZip("c:/tmp/test", "c:/tmp/testZip.zip", "gbk");
        System.out.println("耗时:" + (System.currentTimeMillis() - start) + "毫秒");
    }

    /**
     * 解压缩
     * */
    @Test
//    @Disabled
    public void test2() throws Exception {
        long start = System.currentTimeMillis();
        ZipUtils.unZip(new File("c:/tmp/testZip.zip/test.zip"), "c:/tmp/testZip2", "gbk");
        System.out.println("耗时:" + (System.currentTimeMillis() - start) + "毫秒");
    }
}
