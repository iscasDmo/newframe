package cn.ac.iscas.common.web.autoconfigure.requestbody.replaced;

import cn.ac.iscas.common.web.filter.ReplaceRequestBodyFilter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.core.Ordered;

/**
 *
 * @author zhuquanwen
 * @date 2022/2/21 16:38
 */
@SuppressWarnings({"rawtypes", "unused", "unchecked"})
@Slf4j
@AutoConfiguration
@ConditionalOnProperty(value = "iscas.requestbody.replaced.enabled", havingValue = "true")
public class RequestBodyReplacedAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(ReplaceRequestBodyFilter.class)
    public ReplaceRequestBodyFilter replaceRequestBodyFilter() {
        return new ReplaceRequestBodyFilter();
    }

    @Bean
    public FilterRegistrationBean requestbodyReplacedFilterRegistrationBean() {
        log.info("-----注册替换requestbody过滤器-------");
        FilterRegistrationBean frb = new FilterRegistrationBean();
        frb.setFilter(replaceRequestBodyFilter());
        frb.setOrder(Ordered.HIGHEST_PRECEDENCE);
        frb.addUrlPatterns("/*");
        frb.setName("requestbodyReplacedFilter");
        log.info("-----注册替换requestbody过滤器结束-------");
        return frb;

    }
}
