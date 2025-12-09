package cn.ac.iscas.common.mybatis.service;

import cn.ac.iscas.common.mybatis.table.TableDefinitionSqlContext;
import cn.ac.iscas.common.mybatis.toolkit.DbTypeUtils;
import com.alibaba.druid.pool.DruidDataSource;
import com.baomidou.dynamic.datasource.DynamicRoutingDataSource;
import com.baomidou.dynamic.datasource.creator.DataSourceProperty;
import com.baomidou.dynamic.datasource.creator.druid.DruidDataSourceCreator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;

/**
 * 动态注册数据源
 * @author zhuquanwen
 * @date 2025/11/20 17:20
 */
@Service
//@ConditionalOnMybatis
public class DynamicDatasourceService {
    @Autowired
    private DataSource dataSource;
    @Autowired
    private DruidDataSourceCreator druidDataSourceCreator;

    /**
     * 动态添加一个数据源
     * @date 2025/11/21
     * @param dsName 数据源名称
     * @param dataSourceProperty 数据源属性
     */
    public void addDatasource(String dsName, DataSourceProperty dataSourceProperty) {
        DynamicRoutingDataSource ds = (DynamicRoutingDataSource) dataSource;
        DataSource dataSource = druidDataSourceCreator.createDataSource(dataSourceProperty);
        ds.addDataSource(dsName, dataSource);
        DruidDataSource druidDataSource = (DruidDataSource) dataSource;
        String url = druidDataSource.getUrl();
        TableDefinitionSqlContext.DB_TYPE_MAP.put(dsName, DbTypeUtils.getDatabaseTypeByUrl(url));
    }

    /**
     * 动态删除一个数据源
     * @date 2025/11/21
     * @param dsName 数据源名称
     */
    public void removeDatasource(String dsName) {
        DynamicRoutingDataSource ds = (DynamicRoutingDataSource) dataSource;
        ds.removeDataSource(dsName);
        TableDefinitionSqlContext.DB_TYPE_MAP.remove(dsName);
    }
}
