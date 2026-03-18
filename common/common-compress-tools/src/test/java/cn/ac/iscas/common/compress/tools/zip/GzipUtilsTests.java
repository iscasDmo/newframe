package cn.ac.iscas.common.compress.tools.zip;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

/**
 * gzip工具测试
 *
 * @author zhuquanwen

 * @date 2019/7/12 15:00
 
 */
class GzipUtilsTests {
    @Test
    void test1() throws IOException {
        System.out.println("--------Gzip压缩 begin---------");
        String str = new StringBuilder().append("中国为各位各位个我我国围观围观围观威尔和人品【黄坤鹏【wgwegweg<>          ")
                .append("\nwegwegwe\nwgweeeeeeeeeeeee                       wegwe              \n\r                ")
                .toString();
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        byte[] compress = GzipUtils.compress(str);
        String str2 = GzipUtils.uncompress(compress);
        System.out.println("原来大小:" + bytes.length + ";压缩后大小:" + compress.length);
        System.out.println(str);
        System.out.println(str2);

        System.out.println("===============================下面直接压缩bytes==============================");
        byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
        byte[] compress2 = GzipUtils.compressFromBytes(bytes2);
        byte[] result2 = GzipUtils.uncompressToBytes(compress2);
        System.out.println("原来大小:" + bytes2.length + ";压缩后大小:" + compress2.length);
        System.out.println(bytes2);
        System.out.println(result2);
        System.out.println("--------Gzip压缩 end---------");
        Assertions.assertNotNull(result2);
    }

    @Test
    void test4() throws IOException {
        System.out.println("--------Gzip压缩 begin---------");
        String str = Files.readString(Path.of(new File("d:/tmp/新建文件夹2/aaa.json").toURI()), StandardCharsets.UTF_8);
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        byte[] compress = GzipUtils.compress(str);
        System.out.println(bytes.length);
        System.out.println(compress.length);
        System.out.println(str.length());
        System.out.println(Base64.getEncoder().encodeToString(compress).length());
        System.out.println("--------Gzip压缩 end---------");
        Assertions.assertNotNull(compress);
    }
}
