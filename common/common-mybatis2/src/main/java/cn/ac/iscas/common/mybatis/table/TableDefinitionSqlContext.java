package cn.ac.iscas.common.mybatis.table;

import cn.ac.iscas.common.mybatis.table.service.creator.ITableDefinitionSqlCreatorService;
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
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.util.HashMap;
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
public class TableDefinitionSqlContext {
    public static final Map<String, DbType> DB_TYPE_MAP = new HashMap<>();

    @Autowired
    private DataSource dataSource;

    @Autowired
    private ObjectProvider<ITableDefinitionSqlCreatorService> tableDefinitionSqlCreatorService;

    @Value("${spring.datasource.dynamic.primary}")
    private String primaryDs;

    @PostConstruct
    public void init() {
        DynamicRoutingDataSource ds = (DynamicRoutingDataSource) dataSource;
        Map<String, DataSource> dataSources = ds.getDataSources();
        dataSources.forEach((dsName, dataSource) -> {
            DruidDataSource realDataSource = (DruidDataSource) ((ItemDataSource) dataSource).getRealDataSource();
            DB_TYPE_MAP.put(dsName, DbTypeUtils.getDatabaseTypeByUrl(realDataSource.getUrl()));
        });
    }


    public TableDefinitionSqlContext() {
    }

    public String getTableByIdentify() {
        return getCreatorService().getTableByIdentifySql();
    }

    public String getHeaderByIdentify() {
        return getCreatorService().getHeaderByIdentifySql();
    }

    public String getRefTable() {
        return getCreatorService().getRefTableSql();
    }

    public String getDataBySql() {
        return getCreatorService().sql();
    }

    public String getCountBySql() {
        return getCreatorService().sql();
    }

    public String getTableColumns() {
        return getCreatorService().getTableColumnsSql();
    }

    public String saveData() {
        return getCreatorService().saveDataSql();
    }

    public String updateData() {
        return getCreatorService().sql();
    }

    public String deleteData() {
        return getCreatorService().deleteDataSql();
    }

    public String batchDeleteData() {
        return getCreatorService().batchDeleteDataSql();
    }

    public String getCountByField() {
        return getCreatorService().getCountByFieldSql();
    }

    public String pageSql(String dataSql, int pageNumber, int pageSize) {
        return getCreatorService().pageSql(dataSql, pageNumber, pageSize);
    }

    private DbType getDsName() {
        String dsName = DynamicDataSourceContextHolder.peek();
        dsName = StringUtils.isBlank(dsName) ? primaryDs : dsName;
        DbType dbType = DB_TYPE_MAP.get(dsName);
        // 如果没有获取到dsName对应的dbType，默认使用mysql
        return Objects.isNull(dbType) ? DbType.MYSQL : dbType;
    }

    private ITableDefinitionSqlCreatorService getCreatorService() {
        return tableDefinitionSqlCreatorService.stream()
                .filter(creatorService -> switch (getDsName()) {
                    case MYSQL -> creatorService instanceof MysqlTableDefinitionSqlCreatorServiceImpl;
                    case ORACLE -> creatorService instanceof OracleTableDefinitionSqlCreatorServiceImpl;
                    case DM -> creatorService instanceof DmTableDefinitionSqlCreatorServiceImpl;
                    case OSCAR -> creatorService instanceof OscarTableDefinitionSqlCreatorServiceImpl;
                    default -> false;
                }).findFirst().orElseThrow(() -> new IllegalArgumentException("未找到对应的TableDefinitionSqlCreatorService"));
    }

}
