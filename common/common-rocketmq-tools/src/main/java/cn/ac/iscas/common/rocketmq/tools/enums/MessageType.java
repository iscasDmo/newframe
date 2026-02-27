package cn.ac.iscas.common.rocketmq.tools.enums;

/**
 *
 * @author zhuquanwen
 * @date 2026/1/26 11:30
 */

public enum MessageType {
    /** 普通消息 */
    NORMAL,
    /** 顺序消息 */
    ORDERLY,
    /** 事务消息 */
    TRANSACTION,
    /** 延时消息 */
    DELAY
}
