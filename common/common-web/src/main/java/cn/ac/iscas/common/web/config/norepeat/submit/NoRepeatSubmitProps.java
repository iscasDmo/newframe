package cn.ac.iscas.common.web.config.norepeat.submit;

import lombok.Data;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/11 10:56
 */
@Data
@Component
@ConditionalOnProperty(prefix = "iscas.norepeat.submit", name = "enabled", havingValue = "true")
@ConfigurationProperties(prefix = "iscas.norepeat.submit")
public class NoRepeatSubmitProps {

    /**
     * 是否开启,默认false
     * */
    private boolean enabled = false;

    /**
     * 锁类型,默认JVM
     * */
    private NoRepeatSubmitLockType type = NoRepeatSubmitLockType.JVM;

}
