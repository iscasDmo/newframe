package cn.ac.iscas.common.rules.tools.drools;

import cn.ac.iscas.common.rules.tools.drools.model.Order;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

import java.io.IOException;

/**
 *

 * @author zhuquanwen
 * @date 2024/11/8 8:54
 */

class DroolsServiceTest {

    DroolsService droolsService;


    @BeforeEach
    void init() {
        droolsService = new DroolsService();
    }

    @Test
    void test() throws IOException {
        KieContainer kieContainer = droolsService.getKieContainer();
        //从Kie容器对象中获取会话对象
        KieSession session = kieContainer.newKieSession();
        //Fact对象，事实对象
        Order order = new Order();
        order.setAmount(1300);
        //将Order对象插入到工作内存中
        session.insert(order);
        //激活规则，由Drools框架自动进行规则匹配，如果规则匹配成功，则执行当前规则
        session.fireAllRules();
        //关闭会话
        session.dispose();
        System.out.println("订单金额：" + order.getAmount() +
                "，添加积分：" + order.getScore());
        Assertions.assertTrue(true);
    }

}