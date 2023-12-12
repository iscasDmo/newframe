package com.iscas.biz.mp.config.mapwrapper.lowercase;

import org.springframework.context.annotation.Bean;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/12 8:59
 */
public class LowercaseMapWrapperConfiguration {
    @Bean
    public LowercaseMapWrapperCustomizer lowercaseMapWrapperCustomizer() {
        return new LowercaseMapWrapperCustomizer();
    }

}
