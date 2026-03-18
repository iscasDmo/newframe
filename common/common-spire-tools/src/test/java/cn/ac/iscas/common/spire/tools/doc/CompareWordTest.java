package cn.ac.iscas.common.spire.tools.doc;

import com.spire.doc.Document;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 *
 * @author zhuquanwen

 * @date 2021/11/24 9:51

 */
class CompareWordTest {
    @Test
    void compare() {
        //创建Document实例
        Document doc1 = new Document();
        //加载第一个Word示例文档
        doc1.loadFromFile("d:/111/Output.docx");
        //创建Document实例
        Document doc2 = new Document();
        //加载第二个Word示例文档
        doc2.loadFromFile("d:/111/Output2.docx");
        //比较两个示例文档的内容差异
        doc1.compare(doc2, "author-xxx");
        //保存结果文档
        doc1.saveToFile("d:/111/compare-result.docx");
        Assertions.assertTrue(true);
    }

}
