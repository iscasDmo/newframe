package cn.ac.iscas.common.web.config;

import org.springframework.boot.autoconfigure.AutoConfigurationImportFilter;
import org.springframework.boot.autoconfigure.AutoConfigurationMetadata;
import org.springframework.context.EnvironmentAware;
import org.springframework.core.env.Environment;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2026/2/9 13:20
 */

public class ExcludeAutoConfigurationFilter implements AutoConfigurationImportFilter, EnvironmentAware {
    private Environment environment;

    @Override
    public boolean[] match(String[] autoConfigurationClasses, AutoConfigurationMetadata autoConfigurationMetadata) {

        boolean[] matches = new boolean[autoConfigurationClasses.length];
        for (int i = 0; i < matches.length; i++) {
            matches[i] = true;
            if ("org.springframework.boot.autoconfigure.data.redis.LettuceConnectionConfiguration".equals(autoConfigurationClasses[i])) {
                String cacheType = environment.getProperty("spring.cache.type");
                if ("simple".equals(cacheType)) {
                    matches[i] = false;
                }
            } else if ("cn.dev33.satoken.dao.SaTokenDaoForRedisTemplate".equals(autoConfigurationClasses[i])) {
                String cacheType = environment.getProperty("spring.cache.type");
                if ("simple".equals(cacheType)) {
                    matches[i] = false;
                }
            }
        }
        return matches;
    }

    @Override
    public void setEnvironment(Environment environment) {
        this.environment = environment;
    }
}
