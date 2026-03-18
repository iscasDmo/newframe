package cn.ac.iscas.common.aspose.tools;

import com.aspose.words.Bookmark;
import com.aspose.words.Document;
import com.aspose.words.SaveFormat;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * @author zhuquanwen

 * @date 2022/7/11 14:52
 
 */
class WordOperateUtilsTest {

    @Test
    void testAppendAuto() throws Exception {
        LicenseUtils.initLicense();
        Document doc1 = new Document("D:/文档资料/安全认证.docx");
        Document doc2 = new Document("D:/文档资料/平台技术调研.docx");
        Document doc3 = new Document("D:\\文档资料\\中宣部\\应用软件与系统集成-合稿V2.docx");
        doc1 = WordOperateUtils.appendWordAuto(doc1, doc2, doc3);
        Path path = Paths.get("d:/tmp/ceshi2.docx");
        doc1.save(Files.newOutputStream(path), SaveFormat.DOCX);
        Assertions.assertTrue(Files.exists(path));
    }



    /**
     * 测试拼接一个word文档
     */
    @Test
    void testAppendDoc() throws Exception {
        LicenseUtils.initLicense();
        Document doc1 = new Document("D:/文档资料/安全认证.docx");
        Document doc2 = new Document("D:\\文档资料\\中宣部\\应用软件与系统集成-合稿V2.docx");
        doc1 = WordOperateUtils.appendWord(doc1, doc2, true, null);
        Path path = Paths.get("d:/tmp/ceshi.docx");
        doc1.save(Files.newOutputStream(path), SaveFormat.DOCX);
        Assertions.assertTrue(Files.exists(path));
    }

    /**
     * 测试拼接一个word文档
     */
    @Test
    void testAppendDoc2() throws Exception {
        Path path = Paths.get("D:/文档资料/智能menhu.docx");
        try (
                InputStream mainIs = Files.newInputStream(Paths.get("D:/文档资料/安全认证.docx"));
                InputStream addIs = Files.newInputStream(Paths.get("D:/文档资料/智能门户.docx"));
                OutputStream os = Files.newOutputStream(path);
        ) {
            WordOperateUtils.appendWord(mainIs, addIs, os, SaveFormat.DOCX, true, null);
            Assertions.assertTrue(Files.exists(path));
        }
    }

    /**
     * 测试拼接一个word文档
     */
    @Test
    void testAppendDoc3() throws Exception {
        Path path = Paths.get("C:\\Users\\Administrator\\Desktop\\合并结果.docx");
        try (
                InputStream mainIs = Files.newInputStream(Paths.get("C:\\Users\\Administrator\\Desktop\\_指南附件1.技术改进类（方式一）项目申报书_5表单(1).doc"));
                InputStream addIs = Files.newInputStream(Paths.get("C:\\Users\\Administrator\\Desktop\\智能门户.docx"));
                OutputStream os = Files.newOutputStream(path);
        ) {
            WordOperateUtils.appendWord(mainIs, addIs, os, SaveFormat.DOCX, true, "test1");
            Assertions.assertTrue(Files.exists(path));
        }
    }

    /**
     * 测试拼接一个pdf文档
     */
    @Test
    void testAppendDoc4() throws Exception {
        Path path = Paths.get("C:\\Users\\Administrator\\Desktop\\合并结果.docx");
        try (
                InputStream mainIs = Files.newInputStream(Paths.get("C:\\Users\\Administrator\\Desktop\\_指南附件1.技术改进类（方式一）项目申报书_5表单(1).doc"));
                InputStream addIs = Files.newInputStream(Paths.get("D:\\朱全文报销\\舟山汉庭酒店发票.pdf"));
                OutputStream os = Files.newOutputStream(path);
        ) {
            WordOperateUtils.appendPdf(mainIs, addIs, os, SaveFormat.DOCX, true, "test1");
            Assertions.assertTrue(Files.exists(path));
        }
    }

    /**
     * 测试清洁文档，将批注都删除，接受修订
     */
    @Test
    void cleanWord() throws Exception {
        Path path = Paths.get("D:/tmp/clean.docx");
        try (
                InputStream is = Files.newInputStream(Paths.get("D:/tmp/test.docx"));
                OutputStream os = Files.newOutputStream(path);
        ) {
            WordOperateUtils.cleanWord(is, os, SaveFormat.DOCX);
            Assertions.assertTrue(Files.exists(path));
        }
    }

    /**
     * 测试获取所有书签
     */
    @Test
    void testGetBookmarks() throws Exception {
        try (
                InputStream is = Files.newInputStream(Paths.get("D:/tmp/test.docx"));
        ) {
            List<Bookmark> bookMarks = WordOperateUtils.getBookMarks(is);
            bookMarks.forEach(System.out::println);
            Assertions.assertFalse(bookMarks.isEmpty());
        }
    }

    /**
     * 设置书签值
     */
    @Test
    void testSetBookmarkVal() throws Exception {
        try (
                InputStream is = Files.newInputStream(Paths.get("D:/tmp/test.docx"));
                OutputStream os = Files.newOutputStream(Paths.get("D:/tmp/testxx.docx"))
        ) {
            WordOperateUtils.setBookmarkVal(is, os, SaveFormat.DOCX, "你好你好", "哇啦啦啦");
        }
        try (
                InputStream is2 = Files.newInputStream(Paths.get("D:/tmp/testxx.docx"))
        ) {
            WordOperateUtils.getBookMarks(is2).forEach(bookmark -> {
                Assertions.assertNotNull(bookmark);
                try {
                    System.out.println("bookmark:" + bookmark.getName() + "," + bookmark.getText());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }

    /**
     * 测试复制列
     * */
    @Test
    void copyCell3() throws Exception {
        String dstFilePath = "C:\\Users\\Administrator\\Desktop\\三亚测试\\yyy.docx";
        WordOperateUtils.copyCell(new WordOperateUtils.CpCellParams(0, 0, "C:\\Users\\Administrator\\Desktop\\三亚测试\\xxx.docx",
                dstFilePath, 21, 4 , 3, 5, 4));
        Assertions.assertTrue(Files.exists(Paths.get(dstFilePath)));
    }

    /**
     * 生成目录
     * */
    @Test
    void insertCatalogue() throws Exception {
        LicenseUtils.initWordsLicense();
        Document doc = new Document("C:\\Users\\Administrator\\Documents\\WeChat Files\\zhuquanwen\\FileStorage\\File\\2023-02\\文件合并测试申报书.docx");
        WordOperateUtils.insertCatalogue(doc);
        String fileName = "d:/test.docx";
        doc.save(fileName, SaveFormat.DOCX);
        Assertions.assertTrue(Files.exists(Paths.get(fileName)));
    }
}