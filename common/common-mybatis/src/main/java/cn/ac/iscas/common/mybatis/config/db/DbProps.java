package cn.ac.iscas.common.mybatis.config.db;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/20 13:51
 */
@Component
@ConfigurationProperties(prefix = "db")
@Data
public class DbProps {
    private Map<String, Config> config;

    @Data
    public static class Config {
        private String ip;
        private String port;
        private String schema;
        private List<String> packages;
        private FlywayConfig flyway;
    }

    @Data
    public static class FlywayConfig {
        private Boolean enabled = false;
        private Boolean baselineOnMigrate = true;
        private String encoding = "UTF-8";
        private String location = "classpath:/db/xxx/migration";
        private String baselineVersion = "1.0.0";
    }
}
