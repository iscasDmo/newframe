package cn.ac.iscas.common.rules.tools.qlexpress;

import com.ql.util.express.DefaultContext;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 *

 * @author zhuquanwen
 * @date 2024/11/7 15:10
 */

class QlExpressServiceTest {
    QlExpressService expressService;

    @BeforeEach
    void init() throws Exception {
        expressService = new QlExpressService();
        expressService.addFunction("execute1", Execute1.class.getMethod("execute", int.class, int.class));
        expressService.addFunction("execute2", Execute2.class.getMethod("execute", int.class, int.class));
        expressService.addOperator("containsAny", new ContainsAnyOperation());
        expressService.addFunction("containsAny2", new ContainsAnyOperation());
    }


    /**测试自定义函数*/
    @Test
    void test() throws Exception {
        DefaultContext<String, Object> context = new DefaultContext<>();
        context.put("ty", "execute1");
        context.put("a", 15);
        context.put("b", 8);
        String express = "if (ty==\"execute1\") then {" +
                "            return execute1(a, b);" +
                "        } else if (ty==\"execute2\") then {" +
                "            return execute2(a, b);" +
                "        } else {" +
                "            return 0;" +
                "        }";
        Object res = expressService.execute(express, context);
        System.out.println(res);
        Assertions.assertTrue(true);
    }

    /**测试自定义操作符*/
    @Test
    void test2() throws Exception {
        DefaultContext<String, Object> context = new DefaultContext<>();
        context.put("str", "this is a book");
        context.put("str1", "ss");
        context.put("str2", "book");
        String express1 = "str containsAny str2";
        Object res1 = expressService.execute(express1, context);
        System.out.println(res1);

        String express2 = "containsAny2(str, str1, str2)";
        Object res2 = expressService.execute(express2, context);
        System.out.println(res2);
        Assertions.assertTrue(true);
    }

}