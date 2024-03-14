package com.iscas.biz.mp.config.mapwrapper.uppercase;

import org.springframework.context.annotation.Bean;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/12 8:59
 */
public class UppercaseMapWrapperConfiguration {
    @Bean
    public UppercaseMapWrapperCustomizer uppercaseMapWrapperCustomizer() {
        return new UppercaseMapWrapperCustomizer();
    }

}
