package cn.ac.iscas.common.web.config.referer;

import cn.ac.iscas.common.web.filter.RefererFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

/**
 *
 * @author zhuquanwen
 * @date 2021/8/7 13:51
 */
@Configuration
@ConditionalOnProperty(prefix = "referer", name = "enabled", havingValue = "true")
@EnableConfigurationProperties(RefererProps.class)
@SuppressWarnings({"unused", "rawtypes", "unchecked"})
public class RefererFilterConfig {

    @Autowired
    private RefererProps refererProps;

    @Bean
    public FilterRegistrationBean refereFilterRegistrationBean() {
//        List<String> allowedDomains = new ArrayList<>();
//        String allowedDomain;
//        int i = 0;
//        while ((allowedDomain = environment.getProperty("referer.allowed.domains[" + i++ + "]")) != null) {
//            allowedDomains.add(allowedDomain);
//        }
        FilterRegistrationBean filterRegistrationBean = new FilterRegistrationBean();
        filterRegistrationBean.setOrder(Ordered.HIGHEST_PRECEDENCE + 4);
        filterRegistrationBean.setFilter(new RefererFilter(refererProps.getAllowedDomains()));
        return filterRegistrationBean;
    }


}
