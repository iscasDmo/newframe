package cn.ac.iscas.common.rules.tools.aviator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

/**
 *

 * @author zhuquanwen
 * @date 2024/11/7 17:32
 */

class AviatorServiceTest {
    private AviatorService aviatorService;
    @BeforeEach
    void init() {
        aviatorService = new AviatorService();
        aviatorService.addFunction(new ContainsAnyFunction());
    }

    @Test
    void test() {
        Object res1 = aviatorService.execute("string.length(a)", new HashMap<>() {{
            put("a", "china");
        }});
        System.out.println(res1);

        Object res2 = aviatorService.execute("containsAny(str, str1, str2)", new HashMap<>() {{
            put("str", "this is china");
            put("str1", "ss");
            put("str2", "is");
        }});
        System.out.println(res2 );
        Assertions.assertTrue(true);
    }

}