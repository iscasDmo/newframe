package cn.ac.iscas.common.mybatis.config.db;

import cn.ac.iscas.common.mybatis.extension.aop.DynamicDatasourcePackageAdvisor;
import cn.ac.iscas.common.mybatis.extension.aop.DynamicDatasourcePackageInterceptor;
import org.springframework.aop.Advisor;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.context.properties.bind.Bindable;
import org.springframework.boot.context.properties.bind.Binder;
import org.springframework.context.EnvironmentAware;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.util.CollectionUtils;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/25 9:59
 */
@EnableConfigurationProperties(DbProps.class)
@Configuration
public class DynamicDatasourceAdvisorBeanGenerator implements BeanDefinitionRegistryPostProcessor, EnvironmentAware {
    private Environment environment;


    @Override
    public void postProcessBeanDefinitionRegistry(BeanDefinitionRegistry registry) throws BeansException {
        DbProps dbProps = new DbProps();
        Binder.get(environment).bind("db", Bindable.ofInstance(dbProps));

        // 根据配置动态生成Advisor
        if (!CollectionUtils.isEmpty(dbProps.getConfig())) {
            dbProps.getConfig().forEach((k, v) -> v.getPackages()
                    .forEach(pack -> {
                        BeanDefinition beanDefinition = BeanDefinitionBuilder.genericBeanDefinition(Advisor.class,
                                () -> new DynamicDatasourcePackageAdvisor(new DynamicDatasourcePackageInterceptor(k), pack)).getBeanDefinition();
                        registry.registerBeanDefinition(DynamicDatasourcePackageAdvisor.class.getSimpleName() + "_" + k, beanDefinition);
                    }));
        }
    }


    @Override
    public void setEnvironment(Environment environment) {
        this.environment = environment;
    }
}
