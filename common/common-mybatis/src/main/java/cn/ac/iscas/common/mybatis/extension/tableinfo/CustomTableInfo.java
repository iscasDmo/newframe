//package cn.ac.iscas.common.mybatis.extension.tableinfo;
//
//import cn.ac.iscas.common.tools.core.reflect.ReflectUtils;
//import cn.hutool.core.convert.Convert;
//import com.baomidou.mybatisplus.annotation.IdType;
//import com.baomidou.mybatisplus.annotation.KeySequence;
//import com.baomidou.mybatisplus.core.metadata.OrderFieldInfo;
//import com.baomidou.mybatisplus.core.metadata.TableFieldInfo;
//import com.baomidou.mybatisplus.core.metadata.TableInfo;
//import org.apache.ibatis.reflection.Reflector;
//import org.apache.ibatis.session.Configuration;
//
//import java.util.List;
//import java.util.function.Predicate;
//
///**
// *
// * @version 1.0
// * @author zhuquanwen
// * @date 2026/2/24 15:53
// */
//public class CustomTableInfo extends TableInfo {
//    public static ThreadLocal<Boolean> ignoreLogicDelete = new ThreadLocal<>();
//
//    private final TableInfo originalTableInfo;
//
//    public CustomTableInfo(TableInfo originalTableInfo) {
//        super(originalTableInfo.getConfiguration(), originalTableInfo.getEntityType());
//        this.originalTableInfo = originalTableInfo;
//    }
//
//
//    @Override
//    public String getTableName() {
//        return originalTableInfo.getTableName();
//    }
//
//    @Override
//    public String getSqlStatement(String sqlMethod) {
//        return originalTableInfo.getSqlStatement(sqlMethod);
//    }
//
//    @Override
//    public boolean havePK() {
//        return originalTableInfo.havePK();
//    }
//
//    @Override
//    public String getKeySqlSelect() {
//        return originalTableInfo.getKeySqlSelect();
//    }
//
//    @Override
//    public String getAllSqlSelect() {
//        return originalTableInfo.getAllSqlSelect();
//    }
//
//    @Override
//    public String chooseSelect(Predicate<TableFieldInfo> predicate) {
//        return originalTableInfo.chooseSelect(predicate);
//    }
//
//    @Override
//    public String chooseSelect(Predicate<TableFieldInfo> predicate, List<String> noSelectProperty) {
//        return originalTableInfo.chooseSelect(predicate, noSelectProperty);
//    }
//
//    @Override
//    public String getKeyInsertSqlProperty(boolean batch, String prefix, boolean newLine) {
//        return originalTableInfo.getKeyInsertSqlProperty(batch, prefix, newLine);
//    }
//
//    @Override
//    public String getKeyInsertSqlColumn(boolean batch, String prefix, boolean newLine) {
//        return originalTableInfo.getKeyInsertSqlColumn(batch, prefix, newLine);
//    }
//
//    @Override
//    public String getAllInsertSqlPropertyMaybeIf(String prefix) {
//        return originalTableInfo.getAllInsertSqlPropertyMaybeIf(prefix);
//    }
//
//    @Override
//    public String getAllInsertSqlPropertyMaybeIf(String prefix, boolean ignoreAutoIncrementColumn) {
//        return originalTableInfo.getAllInsertSqlPropertyMaybeIf(prefix, ignoreAutoIncrementColumn);
//    }
//
//    @Override
//    public String getAllInsertSqlColumnMaybeIf(String prefix) {
//        return originalTableInfo.getAllInsertSqlColumnMaybeIf(prefix);
//    }
//
//    @Override
//    public String getAllInsertSqlColumnMaybeIf(String prefix, boolean ignoreAutoIncrementColumn) {
//        return originalTableInfo.getAllInsertSqlColumnMaybeIf(prefix, ignoreAutoIncrementColumn);
//    }
//
//    @Override
//    public String getAllSqlWhere(boolean fistAnd, boolean ignoreLogicDelFiled, boolean withId, String prefix) {
//        return originalTableInfo.getAllSqlWhere(fistAnd, ignoreLogicDelFiled, withId, prefix);
//    }
//
//    @Override
//    public String getAllSqlSet(boolean ignoreLogicDelFiled, String prefix) {
//        return originalTableInfo.getAllSqlSet(ignoreLogicDelFiled, prefix);
//    }
//
//    @Override
//    public List<TableFieldInfo> getFieldList() {
//        return originalTableInfo.getFieldList();
//    }
//
//    @Override
//    public List<OrderFieldInfo> getOrderByFields() {
//        return originalTableInfo.getOrderByFields();
//    }
//
//    @Override
//    public boolean isLogicDelete() {
//        return originalTableInfo.isLogicDelete();
//    }
//
//    @Override
//    public Object getPropertyValue(Object entity, String property) {
//        return originalTableInfo.getPropertyValue(entity, property);
//    }
//
//    @Override
//    public void setPropertyValue(Object entity, String property, Object... values) {
//        originalTableInfo.setPropertyValue(entity, property, values);
//    }
//
//    @Override
//    public <T> T newInstance() {
//        return originalTableInfo.newInstance();
//    }
//
//    @Override
//    public Class<?> getEntityType() {
//        return originalTableInfo.getEntityType();
//    }
//
//    @Override
//    public IdType getIdType() {
//        return originalTableInfo.getIdType();
//    }
//
//    @Override
//    public String getResultMap() {
//        return originalTableInfo.getResultMap();
//    }
//
//    @Override
//    public boolean isAutoInitResultMap() {
//        return originalTableInfo.isAutoInitResultMap();
//    }
//
//    @Override
//    public boolean isKeyRelated() {
//        return originalTableInfo.isKeyRelated();
//    }
//
//    @Override
//    public String getKeyColumn() {
//        return originalTableInfo.getKeyColumn();
//    }
//
//    @Override
//    public String getKeyProperty() {
//        return originalTableInfo.getKeyProperty();
//    }
//
//    @Override
//    public Class<?> getKeyType() {
//        return originalTableInfo.getKeyType();
//    }
//
//    @Override
//    public KeySequence getKeySequence() {
//        return originalTableInfo.getKeySequence();
//    }
//
//    @Override
//    public String getCurrentNamespace() {
//        return originalTableInfo.getCurrentNamespace();
//    }
//
//    @Override
//    public boolean isUnderCamel() {
//        return originalTableInfo.isUnderCamel();
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        return originalTableInfo.equals(o);
//    }
//
//
//
//    @Override
//    public int hashCode() {
//        return originalTableInfo.hashCode();
//    }
//
//    @Override
//    public Configuration getConfiguration() {
//        return originalTableInfo.getConfiguration();
//    }
//
//    @Override
//    public boolean isWithInsertFill() {
//        return originalTableInfo.isWithInsertFill();
//    }
//
//    @Override
//    public boolean isWithUpdateFill() {
//        return originalTableInfo.isWithUpdateFill();
//    }
//
//    @Override
//    public boolean isWithLogicDelete() {
//        return originalTableInfo.isWithLogicDelete();
//    }
//
//    @Override
//    public TableFieldInfo getLogicDeleteFieldInfo() {
//        return originalTableInfo.getLogicDeleteFieldInfo();
//    }
//
//    @Override
//    public boolean isWithVersion() {
//        return originalTableInfo.isWithVersion();
//    }
//
//    @Override
//    public TableFieldInfo getVersionFieldInfo() {
//        return originalTableInfo.getVersionFieldInfo();
//    }
//
//    @Override
//    public TableInfo setOrderByFields(List<OrderFieldInfo> orderByFields) {
//        return originalTableInfo.setOrderByFields(orderByFields);
//    }
//
//    @Override
//    public Reflector getReflector() {
//        return originalTableInfo.getReflector();
//    }
//
//    //    /**
////     * @param configuration 配置对象
////     * @param entityType    实体类型
////     * @since 3.4.4
////     */
////    public CustomTableInfo(Configuration configuration, Class<?> entityType) {
////        super(configuration, entityType);
////    }
//
//    /**
//     * 获取逻辑删除字段的 sql 脚本
//     *
//     * @param startWithAnd 是否以 and 开头
//     * @param isWhere      是否需要的是逻辑删除值
//     * @return sql 脚本
//     */
//    public String getLogicDeleteSql(boolean startWithAnd, boolean isWhere) {
//        if (originalTableInfo.isWithLogicDelete() && ignoreLogicDelete.get() == null) {
//            String logicDeleteSql = formatLogicDeleteSql(isWhere);
//            if (startWithAnd) {
//                logicDeleteSql = " AND " + logicDeleteSql;
//            }
//            return logicDeleteSql;
//        }
//        return EMPTY;
//    }
//
//    @Override
//    public String toString() {
//        return originalTableInfo.toString();
//    }
//}
