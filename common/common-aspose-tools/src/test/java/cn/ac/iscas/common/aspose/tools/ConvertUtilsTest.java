package cn.ac.iscas.common.aspose.tools;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @author zhuquanwen

 * @date 2022/7/9 12:39
 
 */
class ConvertUtilsTest {

    /**
     * 测试word转为PDF
     */
    @Test
    void testWord2Pdf() throws Exception {
        Path path = Paths.get("D:/tmp/test.pdf");
        try (
                InputStream is = Files.newInputStream(Paths.get("C:\\Users\\Administrator\\Desktop\\test.docx"));
                OutputStream os = Files.newOutputStream(path)
        ) {
            ConvertUtils.word2pdf(is, os);
            Assertions.assertTrue(Files.exists(path));
        }
    }

    /**
     * 测试word转为HTML
     */
    @Test
    void testWord2Html() throws Exception {
        Path path = Paths.get("D:/tmp/test.html");
        try (
                InputStream is = Files.newInputStream(Paths.get("D:\\文档资料\\_部署安装\\离线安装k8s\\1、安装k8s集群\\离线安装k8s集群.docx"));
                OutputStream os = Files.newOutputStream(path)
        ) {
            ConvertUtils.word2html(is, os);
            Assertions.assertTrue(Files.exists(path));
        }
    }

    /**
     * 测试HTML转为word
     */
    @Test
    void testHtml2Docx() throws Exception {
        Path path = Paths.get("D:/tmp/test.docx");
        try (
                InputStream is = Files.newInputStream(Paths.get("D:/tmp/test.html"));
                OutputStream os = Files.newOutputStream(path)
        ) {
            ConvertUtils.html2docx(new String(is.readAllBytes(), StandardCharsets.UTF_8), os);
            Assertions.assertTrue(Files.exists(path));
        }
    }

    /**
     * 测试docx转为doc
     */
    @Test
    void testDocx2Doc() throws Exception {
        Path path = Paths.get("D:/tmp/test.doc");
        try (
                InputStream is = Files.newInputStream(Paths.get("D:/tmp/test.docx"));
                OutputStream os = Files.newOutputStream(path)
        ) {
            ConvertUtils.docx2doc(is, os);
            Assertions.assertTrue(Files.exists(path));
        }
    }

    /**
     * 测试doc转为docx
     */
    @Test
    void testDoc2Docx() throws Exception {
        Path path = Paths.get("D:/tmp/testdocx.docx");
        try (
                InputStream is = Files.newInputStream(Paths.get("D:/tmp/test.doc"));
                OutputStream os = Files.newOutputStream(path)
        ) {
            ConvertUtils.docx2doc(is, os);
            Assertions.assertTrue(Files.exists(path));
        }
    }

    /**
     * 测试EXCEL转为pdf
     */
    @Test
    void testExcel2Pdf() throws Exception {
        Path path = Paths.get("D:/tmp/test210.pdf");
        try (
                InputStream is = Files.newInputStream(Paths.get("D:\\文档资料\\数据中台\\数据中台2022-05-31功能修改.xlsx"));
                OutputStream os = Files.newOutputStream(path)
        ) {
            ConvertUtils.excel2pdf(is, os);
            Assertions.assertTrue(Files.exists(path));
        }
    }

    /**
     * 测试pdf转为word
     */
    @Test
    void testPdf2docx() throws Exception {
        Path path = Paths.get("C:\\Users\\Administrator\\Desktop\\test.docx");
        try (
                InputStream is = Files.newInputStream(Paths.get("D:\\朱全文报销\\舟山汉庭酒店发票.pdf"));
                OutputStream os = Files.newOutputStream(path)
        ) {
            ConvertUtils.pdf2docx(is, os);
            Assertions.assertTrue(Files.exists(path));
        }
    }

}