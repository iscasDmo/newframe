package cn.ac.iscas.common.mybatis.test.job;

import lombok.extern.slf4j.Slf4j;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/8 15:17
 */
@Slf4j
public class MyQuartzJob implements Job {
    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        // 获取任务参数（可选）
        String param = context.getJobDetail().getJobDataMap().getString("param");
        log.info("Quartz 任务执行中，参数：{}，当前时间：{}", param, System.currentTimeMillis());
    }
}
