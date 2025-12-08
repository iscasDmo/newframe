package cn.ac.iscas.common.mybatis.config.quartz;

import com.baomidou.dynamic.datasource.DynamicRoutingDataSource;
import org.quartz.utils.ConnectionProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/8 15:00
 */
@Configuration
public class QuartzDataSourceConfig {
    @Autowired
    @Qualifier("dataSource")
    private DataSource dataSource;

    @Value("${iscas.quartz.datasource-name}")
    private String datasourceName;

    /**
     * 配置Quartz的ConnectionProvider，使用动态数据源
     */
    @Bean
    public ConnectionProvider connectionProvider() {
        return new ConnectionProvider() {
            @Override
            public Connection getConnection() throws SQLException {
                // 切换到Quartz指定的数据源（此处为master）
                DynamicRoutingDataSource dynamicDataSource = (DynamicRoutingDataSource) dataSource;
                DataSource quartzDataSource = dynamicDataSource.getDataSource(datasourceName);
                return quartzDataSource.getConnection();
            }

            @Override
            public void shutdown() {
                // 关闭连接时清空当前数据源
            }

            @Override
            public void initialize() {
                // 初始化无操作
            }
        };
    }

    /**
     * 配置 SchedulerFactoryBean，指定 Quartz 使用的数据源
     */
    @Bean
    public SchedulerFactoryBean schedulerFactoryBean() {
        SchedulerFactoryBean factoryBean = new SchedulerFactoryBean();
        // 设置 Quartz 的数据源为动态数据源中指定的 quartz-db
        factoryBean.setDataSource(((DynamicRoutingDataSource)dataSource).getDataSource(datasourceName));
        // 其他配置（如任务触发器、自动启动等）
        factoryBean.setAutoStartup(true);
        factoryBean.setStartupDelay(1);
        return factoryBean;
    }


//    /**
//     * 配置事务管理器（动态数据源）
//     */
//    @Bean
//    public PlatformTransactionManager transactionManager() {
//        return new DataSourceTransactionManager(dataSource);
//    }
}
