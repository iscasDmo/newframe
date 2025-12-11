package cn.ac.iscas.common.web.config.referer;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/10 17:27
 */
@ConfigurationProperties(prefix = "iscas.referer")
@Data
public class RefererProps {
    /**
     * 是否开启，默认不开启
     * */
    private boolean enabled = false;

    /**
     * 允许的 referer 列表
     * */
    private List<String> allowedDomains;
}
