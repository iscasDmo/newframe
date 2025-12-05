package cn.ac.iscas.common.mybatis.toolkit;

import org.springframework.context.EnvironmentAware;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/3 10:33
 */
@Component
public class EnvironmentHolder implements EnvironmentAware {
    private static Environment env;

    @Override
    public void setEnvironment(Environment environment) {
        env = environment;
    }

    public static Environment getEnvironment() {
        return env;
    }
}
