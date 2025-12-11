package cn.ac.iscas.common.web.config.norepeat.submit;

import org.springframework.context.annotation.Bean;

/**
 *
 *
 * @author zhuquanwen
 * @date 2019/5/27 21:58
 */
public class NoRepeatSubmitNoneConfig {
    @Bean
    public NoRepeatSubmitBean bean() {
        return new NoRepeatSubmitBean(NoRepeatSubmitLockType.NONE);
    }
}
