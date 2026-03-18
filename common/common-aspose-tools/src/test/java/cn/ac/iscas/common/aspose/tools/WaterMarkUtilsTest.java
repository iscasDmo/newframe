package cn.ac.iscas.common.aspose.tools;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @author zhuquanwen

 * @date 2022/7/9 13:15
 
 */
class WaterMarkUtilsTest {
    @Test
    void test() throws Exception {
        Path path = Paths.get("D:\\test.docx");
        try (
                InputStream is = Files.newInputStream(Paths.get("D:\\文档资料\\_部署安装\\离线安装k8s\\1、安装k8s集群\\离线安装k8s集群.docx"));
                OutputStream os =Files.newOutputStream(path)
        ) {
            WaterMarkUtils.addDocxWatermarkText(is, "中国科学院软件研究所", os);
            Assertions.assertTrue(Files.exists(path));
        }
    }

    @Test
    void test2() throws Exception {
        Path path = Paths.get("D:\\test.docx");
        try (
                InputStream is = Files.newInputStream(Paths.get("D:\\文档资料\\_部署安装\\离线安装k8s\\1、安装k8s集群\\离线安装k8s集群.docx"));
                OutputStream os =Files.newOutputStream(path)
        ) {
            WaterMarkUtils.addDocxWaterMarkTextMore(is, "中国科学院软件研究所", os);
            Assertions.assertTrue(Files.exists(path));
        }
    }
}