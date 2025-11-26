package cn.ac.iscas.common.mybatis.mapwrapper.defaults;

import com.baomidou.mybatisplus.autoconfigure.ConfigurationCustomizer;
import org.springframework.context.annotation.Bean;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/12 8:51
 */
public class DefaultMapWrapperConfiguration {

    @Bean
    public ConfigurationCustomizer defaultMapWrapperCustomizer() {
        // 默认方式
        return configuration -> {};
    }
}
