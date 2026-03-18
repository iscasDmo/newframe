package cn.ac.iscas.common.security.tools;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * 编码工具类测试
 * @author zhuquanwen
 **/
class EscapeUtilsTests {
    /**
     * 编码
    * */
    @Test
    void encode(){
        String xx = EscapeUtils.escape("人生得意需尽欢~112fw\"");
        System.out.println(xx);
        Assertions.assertNotNull(xx);
    }
    /**
     * 解码
     * */
    @Test
    void decode(){
        String unescape = EscapeUtils.unescape(EscapeUtils.escape("人生得意需尽欢~112fw\""));
        System.out.println(unescape);
        Assertions.assertNotNull(unescape);
    }
}
