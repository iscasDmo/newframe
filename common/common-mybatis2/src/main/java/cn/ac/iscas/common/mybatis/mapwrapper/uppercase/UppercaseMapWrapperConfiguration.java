package cn.ac.iscas.common.mybatis.mapwrapper.uppercase;

import com.baomidou.mybatisplus.autoconfigure.ConfigurationCustomizer;
import org.springframework.context.annotation.Bean;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/12 8:59
 */
public class UppercaseMapWrapperConfiguration {
    @Bean
    public ConfigurationCustomizer uppercaseMapWrapperCustomizer() {
        return configuration -> configuration.setObjectWrapperFactory(new UppercaseMapWrapperFactory());
    }

}
