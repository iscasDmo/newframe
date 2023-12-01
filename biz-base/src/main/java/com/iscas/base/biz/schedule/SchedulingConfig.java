package com.iscas.base.biz.schedule;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;

import java.util.concurrent.ThreadFactory;

/**
 * 定时任务配置类
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2020/2/25 18:14
 * @since jdk1.8
 */
@SuppressWarnings("unused")
@AutoConfiguration
public class SchedulingConfig {
    @Bean
    public TaskScheduler taskScheduler() {
        ThreadFactory virtualThreadFactory = Thread.ofVirtual()
                .name("custom-scheduler-handler-", 0)
                .factory();
        ThreadPoolTaskScheduler taskScheduler = new ThreadPoolTaskScheduler();
        taskScheduler.setThreadFactory(virtualThreadFactory);
        return taskScheduler;
    }
}
