package cn.ac.iscas.common.mybatis.quartz.service;

import cn.ac.iscas.common.mybatis.config.enable.ConditionalOnQuartz;
import org.quartz.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/8 15:14
 */
@Service
//@ConditionalOnMybatis
@ConditionalOnQuartz
public class QuartzJobService {
    @Autowired
    private Scheduler scheduler;

    /**
     * 添加定时任务
     */
    public void addJob(String jobName, String jobGroup, String triggerName, String triggerGroup,
                       Class<? extends Job> jobClass, String cron, JobDataMap jobDataMap) throws SchedulerException {
        // 1. 构建 JobDetail
        JobDetail jobDetail = JobBuilder.newJob(jobClass)
                .withIdentity(jobName, jobGroup)
                .usingJobData(jobDataMap)
                .storeDurably()
                .build();

        // 2. 构建 Trigger
        CronTrigger trigger = TriggerBuilder.newTrigger()
                .withIdentity(triggerName, triggerGroup)
                .forJob(jobDetail)
                .withSchedule(CronScheduleBuilder.cronSchedule(cron))
                .build();

        // 3. 注册任务和触发器
        scheduler.scheduleJob(jobDetail, trigger);
        // 启动调度器（如果未启动）
        if (!scheduler.isShutdown()) {
            scheduler.start();
        }
    }

    /**
     * 暂停任务
     */
    public void pauseJob(String jobName, String jobGroup) throws SchedulerException {
        scheduler.pauseJob(JobKey.jobKey(jobName, jobGroup));
    }

    /**
     * 恢复任务
     */
    public void resumeJob(String jobName, String jobGroup) throws SchedulerException {
        scheduler.resumeJob(JobKey.jobKey(jobName, jobGroup));
    }

    /**
     * 修改任务 Cron 表达式
     */
    public void updateJobCron(String triggerName, String triggerGroup, String cron) throws SchedulerException {
        TriggerKey triggerKey = TriggerKey.triggerKey(triggerName, triggerGroup);
        CronTrigger trigger = (CronTrigger) scheduler.getTrigger(triggerKey);
        // 构建新的 Cron 规则
        CronScheduleBuilder scheduleBuilder = CronScheduleBuilder.cronSchedule(cron);
        trigger = trigger.getTriggerBuilder().withIdentity(triggerKey).withSchedule(scheduleBuilder).build();
        // 更新触发器
        scheduler.rescheduleJob(triggerKey, trigger);
    }

    /**
     * 删除任务
     */
    public void deleteJob(String jobName, String jobGroup) throws SchedulerException {
        // 暂停触发器
        scheduler.pauseTrigger(TriggerKey.triggerKey(jobName, jobGroup));
        // 移除触发器
        scheduler.unscheduleJob(TriggerKey.triggerKey(jobName, jobGroup));
        // 删除任务
        scheduler.deleteJob(JobKey.jobKey(jobName, jobGroup));
    }
}
