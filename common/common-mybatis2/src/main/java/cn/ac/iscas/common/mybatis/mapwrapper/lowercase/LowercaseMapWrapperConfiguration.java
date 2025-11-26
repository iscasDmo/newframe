package cn.ac.iscas.common.mybatis.mapwrapper.lowercase;

import com.baomidou.mybatisplus.autoconfigure.ConfigurationCustomizer;
import org.springframework.context.annotation.Bean;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/12 8:59
 */
public class LowercaseMapWrapperConfiguration {
    @Bean
    public ConfigurationCustomizer lowercaseMapWrapperCustomizer() {
        return configuration -> configuration.setObjectWrapperFactory(new LowercaseMapWrapperFactory());
    }
}
