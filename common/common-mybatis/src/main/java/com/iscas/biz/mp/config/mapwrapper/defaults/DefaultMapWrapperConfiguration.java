package com.iscas.biz.mp.config.mapwrapper.defaults;

import com.iscas.biz.mp.config.db.SqlSessionFactoryCustomizer;
import org.springframework.context.annotation.Bean;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/12 8:51
 */
public class DefaultMapWrapperConfiguration {

    @Bean
    public DefaultMapWrapperCustomizer defaultMapWrapperCustomizer() {
        return new DefaultMapWrapperCustomizer();
    }
}
