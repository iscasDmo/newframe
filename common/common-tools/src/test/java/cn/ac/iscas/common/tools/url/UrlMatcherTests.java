package cn.ac.iscas.common.tools.url;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 *
 * @author zhuquanwen
 * @date 2019/7/4 17:27
 * 
 */
class UrlMatcherTests {
    @Test
    void test() {
        UrlMatcher matcher = new UrlMatcher();
        String pattern = "/abc/**/a.jsp";
        System.out.println("pattern:"+pattern);
        System.out.println("/abc/aa/bb/a.jsp:"+matcher.match(pattern,"/abc/aa/bb/a.jsp"));
        System.out.println("/aBc/aa/bb/a.jsp:"+matcher.match(pattern,"/aBc/aa/bb/a.jsp"));
        System.out.println("/abc/a.jsp:"+matcher.match(pattern,"/abc/a.jsp"));
        Assertions.assertTrue(true);
    }
}
