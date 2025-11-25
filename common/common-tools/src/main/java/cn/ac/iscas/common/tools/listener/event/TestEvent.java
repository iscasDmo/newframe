package cn.ac.iscas.common.tools.listener.event;


import cn.ac.iscas.common.tools.listener.CustomEvent;

/**
 * 测试的一个事件
 *
 * @author zhuquanwen
 * @date 2021/8/1 9:21
 */
public class TestEvent extends CustomEvent {
    /**
     * Constructs a prototypical Event.
     *
     * @param source The object on which the Event initially occurred.
     * @throws IllegalArgumentException if source is null.
     */
    public TestEvent(Object source) {
        super(source);
    }
}
