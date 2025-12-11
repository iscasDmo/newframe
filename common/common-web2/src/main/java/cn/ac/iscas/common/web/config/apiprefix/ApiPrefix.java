package cn.ac.iscas.common.web.config.apiprefix;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 *
 * @author zhuquanwen
 * @date 2022/12/29 9:07
 */
@Data
@Component
@ConfigurationProperties(prefix = "iscas.api.prefix")
public class ApiPrefix {
    private String v1;

    private String v2;

    private String v3;

    private String v4;

    private String v5;
}
