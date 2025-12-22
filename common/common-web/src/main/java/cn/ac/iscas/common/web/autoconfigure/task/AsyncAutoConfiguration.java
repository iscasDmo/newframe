package cn.ac.iscas.common.web.autoconfigure.task;

import cn.ac.iscas.common.web.schedule.CustomThreadPoolTaskExecutor;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;

import java.util.concurrent.ThreadPoolExecutor;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2021/2/26 10:41
 * @since jdk1.8
 */
@SuppressWarnings("unused")
@AutoConfiguration
public class AsyncAutoConfiguration /*implements AsyncConfigurer*/ {
    private static final int ASYNC_KEEPALIVE_SECONDS = 60;

    private static final int  ASYNC_QUEUE_CAPACITY = 20000;


    @Bean
    @Primary
    public ThreadPoolTaskExecutor taskExecutor() {
        ThreadPoolTaskExecutor executor = new CustomThreadPoolTaskExecutor();
//        ThreadFactory virtualThreadFactory = Thread.ofVirtual()
//                .name("custom-async-handler-", 0)
//                .factory();
//        executor.setThreadFactory(virtualThreadFactory);
        executor.setCorePoolSize(Runtime.getRuntime().availableProcessors());
        executor.setMaxPoolSize(Runtime.getRuntime().availableProcessors() * 2);
        executor.setQueueCapacity(20000);
        executor.setKeepAliveSeconds(ASYNC_KEEPALIVE_SECONDS);
        executor.setThreadNamePrefix("custom-async-handler-");
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        executor.initialize();
        return executor;
    }

    @Bean
    public TaskScheduler taskScheduler(ThreadPoolTaskExecutor taskExecutor) {
        ThreadPoolTaskScheduler scheduler = new ThreadPoolTaskScheduler();
        // 复用最大线程数（ThreadPoolTaskScheduler 默认为 Integer.MAX_VALUE，需手动设置）
        scheduler.setPoolSize(taskExecutor.getMaxPoolSize());

        // 复用线程名称前缀
        scheduler.setThreadNamePrefix("custom-task-scheduler-");
        // 初始化
        scheduler.initialize();
        return scheduler;
    }

//    @Bean("asyncExecutor")
//    public AsyncTaskExecutor asyncTaskExecutor() {
//        ThreadFactory virtualThreadFactory = Thread.ofVirtual()
//                .name("custom-async-handler-", 0)
//                .factory();
//        return new TaskExecutorAdapter(Executors.newThreadPerTaskExecutor(virtualThreadFactory));
//    }

}
