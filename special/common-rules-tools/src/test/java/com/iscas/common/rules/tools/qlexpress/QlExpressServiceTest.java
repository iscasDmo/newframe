package com.iscas.common.rules.tools.qlexpress;

import com.ql.util.express.DefaultContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 *
 * @version 1.0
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
    }

    @Test
    void test() throws Exception {
        try {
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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


//    public static void main(String[] args) {
//        String type = "execute1";
//
//        if (type.equals("execute1")) {
//            return execute1.execute(a, b);
//        } else if (type.equals("execute2")) {
//            return execute2.execute(a, b);
//        } else {
//            return 0;
//        }
//
//    }

}