package cn.ac.iscas.common.markdown.tools;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/**
 * @author zhuquanwen

 * @date 2023/4/18 19:19
 */
class MarkdownUtilsTest {

    @Test
    void markdownToHtml() throws IOException {
        InputStream is = this.getClass().getClassLoader().getResourceAsStream("guid.md");
        byte[] bytes = is.readAllBytes();
        String s = new String(bytes, StandardCharsets.UTF_8);
        String s1 = MarkdownUtils.markdownToHtml(s);
        System.out.println(s1);
        Assertions.assertTrue(true);
    }

    @Test
    void markdownToHtml2() throws IOException {
        InputStream is = this.getClass().getClassLoader().getResourceAsStream("guid.md");
        byte[] bytes = is.readAllBytes();
        String s = new String(bytes, StandardCharsets.UTF_8);
        String s1 = MarkdownUtils.markdownToHtml(s, new MarkdownUtils.CustomAttributeProvider());
        System.out.println(s1);
        Assertions.assertTrue(true);
    }

    @Test
    void markdownToHtml3() throws IOException {
        InputStream is = new FileInputStream("C:\\Users\\Administrator\\Documents\\WeChat Files\\zhuquanwen\\FileStorage\\File\\2024-08\\test.md");
        byte[] bytes = is.readAllBytes();
        String s = new String(bytes, StandardCharsets.UTF_8);
        String s1 = MarkdownUtils.markdownToHtml(s);
        System.out.println(s1);
        Assertions.assertTrue(true);
    }
}