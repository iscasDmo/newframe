package cn.ac.iscas.common.web.config.stomp;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author lirenshen
 * @date 2021/1/7 15:09
 */
@SuppressWarnings("unused")
@Configuration
public class UserAccessorConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public UserAccessor getUser(){
        return new DefaultUserAccessor();
    }
}
