package com.iscas.biz.mp.config.mapwrapper.hump;

import org.springframework.context.annotation.Bean;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/12 9:04
 */
public class HumpMapWrapperConfiguration {
    @Bean
    public HumpMapWrapperCustomizer humpMapWrapperCustomizer() {
        return new HumpMapWrapperCustomizer();
    }
}
