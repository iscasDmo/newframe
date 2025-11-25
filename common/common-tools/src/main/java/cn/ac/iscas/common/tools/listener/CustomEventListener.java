package cn.ac.iscas.common.tools.listener;

import java.util.EventListener;

/**
 * 自定义监听接口
 * @author zhuquanwen
 * @date 2021/7/31 17:25
 * 
 */
@FunctionalInterface
public interface CustomEventListener<E extends CustomEvent> extends EventListener {
    /**
     * handleEvent
     * @date 2022/4/18
     * @param e 事件
     */
    void handleEvent(E e);
}
