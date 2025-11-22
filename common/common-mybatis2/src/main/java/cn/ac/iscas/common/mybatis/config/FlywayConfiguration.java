package cn.ac.iscas.common.mybatis.config;

import com.baomidou.dynamic.datasource.DynamicRoutingDataSource;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.util.MapUtil;
import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.configuration.FluentConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.CollectionUtils;

import javax.sql.DataSource;
import java.util.Map;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/21 15:20
 */
@Configuration
@Slf4j
public class FlywayConfiguration {
    @Autowired
    private DataSource dataSource;
    @Autowired
    private DbProps dbProps;

    @PostConstruct
    public void init(){
        log.info("===初始化flyway配置===");
        DynamicRoutingDataSource dynamicRoutingDataSource = (DynamicRoutingDataSource) dataSource;
        Map<String, DataSource> dataSources = dynamicRoutingDataSource.getDataSources();
        Map<String, DbProps.Config> configMap = dbProps.getConfig();
        if (!CollectionUtils.isEmpty(configMap)){
            for (Map.Entry<String, DataSource> entry : dataSources.entrySet()) {
                String dsName  = entry.getKey();
                DataSource dataSource = entry.getValue();
                DbProps.Config config = configMap.get(dsName);
                if (config != null){
                    DbProps.FlywayConfig flyway = config.getFlyway();
                    if (flyway != null && flyway.getEnabled()){
                        // 初始化flyway
                        FluentConfiguration configure = Flyway.configure();
                        configure.dataSource(dataSource);
                        configure.locations(flyway.getLocation());
                        configure.baselineOnMigrate(flyway.getBaselineOnMigrate());
                        configure.encoding(flyway.getEncoding());
                        configure.baselineVersion(flyway.getBaselineVersion());
                        // 不创建schema
                        configure.createSchemas(false);
                        configure.load().migrate();
                    }
                }
            }
        }
        log.info("===初始化flyway配置完成===");
    }
}
