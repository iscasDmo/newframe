//package cn.ac.iscas.common.web.autoconfigure.task;
//
//import org.springframework.boot.autoconfigure.AutoConfiguration;
//import org.springframework.context.annotation.Bean;
//import org.springframework.scheduling.TaskScheduler;
//import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
//
//import java.util.concurrent.ThreadFactory;
//
///**
// * 定时任务配置类
// *
// * @author zhuquanwen
// * @date 2020/2/25 18:14
// */
//@SuppressWarnings("unused")
//@AutoConfiguration
//public class SchedulingAutoConfiguration {
//    @Bean
//    public TaskScheduler taskScheduler() {
//        ThreadFactory virtualThreadFactory = Thread.ofVirtual()
//                .name("custom-scheduler-handler-", 0)
//                .factory();
//        ThreadPoolTaskScheduler taskScheduler = new ThreadPoolTaskScheduler();
//        taskScheduler.setThreadFactory(virtualThreadFactory);
//        return taskScheduler;
//    }
//}
