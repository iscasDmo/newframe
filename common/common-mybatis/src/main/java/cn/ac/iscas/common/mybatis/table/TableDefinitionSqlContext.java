package cn.ac.iscas.common.mybatis.table;

import cn.ac.iscas.common.mybatis.table.service.creator.TableDefinitionSqlCreatorService;
import cn.ac.iscas.common.mybatis.table.service.creator.impl.DmTableDefinitionSqlCreatorServiceImpl;
import cn.ac.iscas.common.mybatis.table.service.creator.impl.MysqlTableDefinitionSqlCreatorServiceImpl;
import cn.ac.iscas.common.mybatis.table.service.creator.impl.OracleTableDefinitionSqlCreatorServiceImpl;
import cn.ac.iscas.common.mybatis.table.service.creator.impl.OscarTableDefinitionSqlCreatorServiceImpl;
import cn.ac.iscas.common.mybatis.toolkit.DbTypeUtils;
import cn.ac.iscas.common.tools.core.string.StringUtils;
import com.alibaba.druid.pool.DruidDataSource;
import com.baomidou.dynamic.datasource.DynamicRoutingDataSource;
import com.baomidou.dynamic.datasource.ds.ItemDataSource;
import com.baomidou.dynamic.datasource.toolkit.DynamicDataSourceContextHolder;
import com.baomidou.mybatisplus.annotation.DbType;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 生成TableDefinition需要的SQL
 * @author zhuquanwen
 * @date 2021/12/2 13:27
 *
 */
@SuppressWarnings("unused")
@Component
public class TableDefinitionSqlContext implements CommandLineRunner {
    public static final Map<String, DbType> DB_TYPE_MAP = new HashMap<>();
    private static List<TableDefinitionSqlCreatorService> tableDefinitionSqlCreatorServices;
    private static String pDs;

    @Autowired
    private DataSource dataSource;

    @Autowired
    private ObjectProvider<TableDefinitionSqlCreatorService> tableDefinitionSqlCreatorServiceObjectProvider;

    @Value("${spring.datasource.dynamic.primary}")
    private String primaryDs;


    public TableDefinitionSqlContext() {
    }

    public String getRefTableSql() {
        return getCreatorService().getRefTableSql();
    }

    public String getDataBySql() {
        return getCreatorService().sql();
    }

    public String getCountBySql() {
        return getCreatorService().sql();
    }

    public String pageSql(String dataSql, int pageNumber, int pageSize) {
        return getCreatorService().pageSql(dataSql, pageNumber, pageSize);
    }

    private DbType getDsName() {
        String dsName = DynamicDataSourceContextHolder.peek();
        dsName = StringUtils.isBlank(dsName) ? pDs : dsName;
        DbType dbType = DB_TYPE_MAP.get(dsName);
        // 如果没有获取到dsName对应的dbType，默认使用mysql
        return Objects.isNull(dbType) ? DbType.MYSQL : dbType;
    }

    private TableDefinitionSqlCreatorService getCreatorService() {
        return tableDefinitionSqlCreatorServices.stream()
                .filter(creatorService -> switch (getDsName()) {
                    case MYSQL -> creatorService instanceof MysqlTableDefinitionSqlCreatorServiceImpl;
                    case ORACLE -> creatorService instanceof OracleTableDefinitionSqlCreatorServiceImpl;
                    case DM -> creatorService instanceof DmTableDefinitionSqlCreatorServiceImpl;
                    case OSCAR -> creatorService instanceof OscarTableDefinitionSqlCreatorServiceImpl;
                    default -> false;
                }).findFirst().orElseThrow(() -> new IllegalArgumentException("未找到对应的TableDefinitionSqlCreatorService"));
    }

    @Override
    public void run(String... args) {
        DynamicRoutingDataSource ds = (DynamicRoutingDataSource) dataSource;
        Map<String, DataSource> dataSources = ds.getDataSources();
        dataSources.forEach((dsName, dataSource) -> {
            DruidDataSource realDataSource = (DruidDataSource) ((ItemDataSource) dataSource).getRealDataSource();
            DB_TYPE_MAP.put(dsName, DbTypeUtils.getDatabaseTypeByUrl(realDataSource.getUrl()));
        });
        tableDefinitionSqlCreatorServices = tableDefinitionSqlCreatorServiceObjectProvider.stream().toList();
        pDs = primaryDs;
    }
}
