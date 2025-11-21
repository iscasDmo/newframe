package cn.ac.iscas.common.mybatis.config;

import cn.ac.iscas.common.mybatis.aop.DynamicDatasourcePackageAdvisor;
import cn.ac.iscas.common.mybatis.aop.DynamicDatasourcePackageInterceptor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.aop.Advisor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.CollectionUtils;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/20 16:45
 */
@Configuration
@Slf4j
public class DynamicDatasourceConfiguration {
    @Autowired
    private DbProps dbProps;
    @Value("${spring.datasource.dynamic.primary}")
    private String defaultPrimary;

    /**
     * 扩展dynamic-datasource的切面，支持按照包名切换数据源
     * */
    @Bean
    public Advisor dynamicDatasourcePackageAdvisor() {
        log.info("===注册动态数据源包名切面===");
        Map<String, String> packageDsMap = new HashMap<>();
        if (!CollectionUtils.isEmpty(dbProps.getConfig())) {
            dbProps.getConfig().forEach((k, v) -> v.getPackages()
                    .forEach(pack -> packageDsMap.put(pack, k)));
        }
        Advisor advisor = new DynamicDatasourcePackageAdvisor(new DynamicDatasourcePackageInterceptor(packageDsMap, defaultPrimary), packageDsMap);
        log.info("===注册动态数据源包名切面完成===");
        return advisor;
    }
}
