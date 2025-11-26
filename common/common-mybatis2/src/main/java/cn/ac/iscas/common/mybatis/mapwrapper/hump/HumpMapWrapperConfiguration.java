package cn.ac.iscas.common.mybatis.mapwrapper.hump;

import com.baomidou.mybatisplus.autoconfigure.ConfigurationCustomizer;
import com.baomidou.mybatisplus.extension.MybatisMapWrapperFactory;
import org.springframework.context.annotation.Bean;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/12 9:04
 */
public class HumpMapWrapperConfiguration {
    @Bean
    public ConfigurationCustomizer humpMapWrapperCustomizer() {
        return configuration -> configuration.setObjectWrapperFactory(new MybatisMapWrapperFactory());
    }
}
