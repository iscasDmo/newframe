package cn.ac.iscas.common.tools.listener.support;

import cn.ac.iscas.common.tools.listener.CustomEventListener;
import cn.ac.iscas.common.tools.listener.CustomListener;
import cn.ac.iscas.common.tools.listener.event.TestEvent;

/**
 *
 * @author zhuquanwen
 * @date 2021/7/31 17:40
 */
@SuppressWarnings("unused")
@CustomListener(name = "testListener", order = 10)
public class TestListener implements CustomEventListener<TestEvent> {

    @Override
    public void handleEvent(TestEvent testEvent) {
        System.out.println(testEvent);
    }
}
