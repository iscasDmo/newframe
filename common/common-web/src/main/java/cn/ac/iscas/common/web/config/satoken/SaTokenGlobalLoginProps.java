package cn.ac.iscas.common.web.config.satoken;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2026/2/10 10:30
 */
@Data
@ConfigurationProperties(prefix = "sa-token.global-login")
@Component
public class SaTokenGlobalLoginProps {
    private boolean enabled = true;
    private List<String> excludePathPatterns = new ArrayList<>();
}
