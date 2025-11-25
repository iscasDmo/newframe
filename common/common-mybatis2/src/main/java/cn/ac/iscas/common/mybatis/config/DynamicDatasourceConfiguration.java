package cn.ac.iscas.common.mybatis.config;

import cn.ac.iscas.common.mybatis.extension.aop.DynamicTableNameHolder;
import cn.ac.iscas.common.mybatis.extension.injector.CustomSqlInjector;
import com.baomidou.mybatisplus.core.injector.ISqlInjector;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.DynamicTableNameInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.EnvironmentAware;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/20 16:45
 */
@Configuration
@Slf4j
//@Import(DynamicDatasourceAdvisorBeanGenerator.class)
public class DynamicDatasourceConfiguration implements EnvironmentAware {
    @Autowired
    private DbProps dbProps;
    @Value("${spring.datasource.dynamic.primary}")
    private String defaultPrimary;
    private Environment environment;

//    /**
//     * 扩展dynamic-datasource的切面，支持按照包名切换数据源
//     * */
//    @Bean
//    public Advisor dynamicDatasourcePackageAdvisor() {
//        log.info("===注册动态数据源包名切面===");
//        Map<String, String> packageDsMap = new HashMap<>();
//        if (!CollectionUtils.isEmpty(dbProps.getConfig())) {
//            dbProps.getConfig().forEach((k, v) -> v.getPackages()
//                    .forEach(pack -> packageDsMap.put(pack, k)));
//        }
//        Advisor advisor = new DynamicDatasourcePackageAdvisor1(new DynamicDatasourcePackageInterceptor1(packageDsMap, defaultPrimary), packageDsMap);
//        log.info("===注册动态数据源包名切面完成===");
//        return advisor;
//    }

    /**
     * 配置Mybatis-Plus拦截器
     * */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();


        // 构建一个动态表名插件并添加到拦截器中
        DynamicTableNameInnerInterceptor dynamicTableNameInnerInterceptor = getDynamicTableNameInterceptor();
        interceptor.addInnerInterceptor(dynamicTableNameInnerInterceptor);

        // 构建一个分页插件并添加到拦截器中
        PaginationInnerInterceptor paginationInnerInterceptor = buildPagination();
        interceptor.addInnerInterceptor(paginationInnerInterceptor);

        return interceptor;
    }

    @Bean
    public ISqlInjector sqlInjector() {
        return new CustomSqlInjector();
    }

    private PaginationInnerInterceptor buildPagination() {
//        Map<String, DbType> dbTypeMap = new HashMap<>();
//        dbProps.getConfig().forEach((dsName, dbType) -> {
//            String propKey = "spring.datasource.dynamic.datasource." + dsName + ".url";
//            String url = environment.getProperty(propKey);
//            if (url == null || url.isEmpty()) {
//                dbTypeMap.put(dsName, DbType.OTHER);
//            } else {
//                dbTypeMap.put(dsName, DbTypeUtils.getDatabaseTypeByUrl(url));
//            }
//        });
//        DynamicPaginationInnerInterceptor paginationInnerInterceptor = new DynamicPaginationInnerInterceptor(dbTypeMap, defaultPrimary);
//        return paginationInnerInterceptor;
        PaginationInnerInterceptor paginationInterceptor = new PaginationInnerInterceptor();
        return paginationInterceptor;
    }

    private DynamicTableNameInnerInterceptor getDynamicTableNameInterceptor() {
        DynamicTableNameInnerInterceptor dynamicTableNameInnerInterceptor = new DynamicTableNameInnerInterceptor();
        dynamicTableNameInnerInterceptor.setTableNameHandler((sql, tableName) -> {
            String tableName1 = DynamicTableNameHolder.get();
            return StringUtils.isNotEmpty(tableName1) ? tableName1 : tableName;
        });
        return dynamicTableNameInnerInterceptor;
    }

    @Override
    public void setEnvironment(Environment environment) {
        this.environment = environment;
    }
}
