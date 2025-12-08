package cn.ac.iscas.common.mybatis.extension.injector.methods;

import cn.ac.iscas.common.mybatis.extension.injector.CustomSqlMethod;
import com.baomidou.mybatisplus.core.injector.AbstractMethod;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.mapping.SqlSource;

/**
 * truncate表
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2021/12/23 13:57
 * @since jdk1.8
 */
@SuppressWarnings("unused")
public class TruncateMethod extends AbstractMethod {
    protected TruncateMethod(String methodName) {
        super(methodName);
    }

    public TruncateMethod() {
        super("truncate");
    }

    @Override
    public MappedStatement injectMappedStatement(Class<?> mapperClass, Class<?> modelClass, TableInfo tableInfo) {
        CustomSqlMethod sqlMethod = CustomSqlMethod.TRUNCATE;
        String sql = String.format(sqlMethod.getSql(), tableInfo.getTableName());
        SqlSource sqlSource = languageDriver.createSqlSource(configuration, sql, modelClass);
        return addDeleteMappedStatement(mapperClass, sqlMethod.getMethod(), sqlSource);
    }
}
