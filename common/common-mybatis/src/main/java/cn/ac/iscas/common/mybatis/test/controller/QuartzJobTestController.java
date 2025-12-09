package cn.ac.iscas.common.mybatis.test.controller;

import cn.ac.iscas.common.mybatis.config.enable.ConditionalOnQuartz;
import cn.ac.iscas.common.mybatis.quartz.service.QuartzJobService;
import cn.ac.iscas.common.mybatis.test.job.MyQuartzJob;
import org.quartz.JobDataMap;
import org.quartz.SchedulerException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/8 15:15
 */
@RestController
@RequestMapping("/test-quartz")
@ConditionalOnQuartz
public class QuartzJobTestController {
    @Autowired
    private QuartzJobService quartzJobService;

    // 添加任务示例
    @GetMapping("/addJob")
    public String addJob() {
        try {
            JobDataMap jobDataMap = new JobDataMap();
            jobDataMap.put("param", "动态添加的任务");
            quartzJobService.addJob("dynamicJob", "dynamicGroup",
                    "dynamicTrigger", "dynamicGroup",
                    MyQuartzJob.class, "0/5 * * * * ?", jobDataMap);
            return "任务添加成功";
        } catch (SchedulerException e) {
            return "任务添加失败：" + e.getMessage();
        }
    }
}
