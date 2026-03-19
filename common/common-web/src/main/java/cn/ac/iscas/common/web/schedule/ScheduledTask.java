package cn.ac.iscas.common.web.schedule;

import java.util.concurrent.ScheduledFuture;

/**
 * 定时任务控制类
 *
 * @author zhuquanwen
 * @date 2020/2/25 18:18
 */
public final class ScheduledTask {

    public ScheduledFuture<?> future;
    /**
     * 取消定时任务
     */
    public synchronized void cancel() {
        if (future != null) {
            future.cancel(true);
        }
    }
}
