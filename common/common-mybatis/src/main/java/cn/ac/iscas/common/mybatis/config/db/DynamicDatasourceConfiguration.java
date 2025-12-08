package cn.ac.iscas.common.mybatis.config.db;

import cn.ac.iscas.common.mybatis.extension.aop.DynamicTableNameHolder;
import cn.ac.iscas.common.mybatis.extension.enable.EnableMapWrapperFactory;
import cn.ac.iscas.common.mybatis.extension.injector.CustomSqlInjector;
import cn.ac.iscas.common.mybatis.mapwrapper.MapWrapperType;
import com.baomidou.mybatisplus.core.injector.ISqlInjector;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.DynamicTableNameInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.OptimisticLockerInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/20 16:45
 */
@Configuration
@EnableMapWrapperFactory(type = MapWrapperType.LOWERCASE)
@Slf4j
public class DynamicDatasourceConfiguration {

    @Autowired
    private TableDefinitionConfig tableDefinitionConfig;

    /**
     * 配置Mybatis-Plus拦截器
     * */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();


        // 构建一个动态表名插件并添加到拦截器中
        DynamicTableNameInnerInterceptor dynamicTableNameInnerInterceptor = getDynamicTableNameInterceptor();
        interceptor.addInnerInterceptor(dynamicTableNameInnerInterceptor);

        // 添加乐观锁插件
        interceptor.addInnerInterceptor(new OptimisticLockerInnerInterceptor());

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
        return new DynamicTableNameInnerInterceptor((sql, tableName) -> {
            tableName = handleXxTableName(tableName);
            String tableName1 = DynamicTableNameHolder.get();
            return StringUtils.isNotEmpty(tableName1) ? tableName1 : tableName;
        });
    }

    private String handleXxTableName(String tableName) {
        if ("table_definition".equalsIgnoreCase(tableName)) {
            return tableDefinitionConfig.getTableDefinitionTableName();
        } else if ("column_definition".equalsIgnoreCase(tableName)) {
            return tableDefinitionConfig.getHeaderDefinitionTableName();
        }
        return tableName;
    }

}
