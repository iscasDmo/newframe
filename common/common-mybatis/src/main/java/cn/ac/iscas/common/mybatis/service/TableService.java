package cn.ac.iscas.common.mybatis.service;

import cn.ac.iscas.common.mybatis.mapper.common.DynamicMapper;
import cn.ac.iscas.common.template.exception.Exceptions;
import cn.ac.iscas.common.template.view.table.*;
import cn.ac.iscas.common.template.view.validator.Rule;
import cn.ac.iscas.common.template.view.validator.RuleCallback;
import cn.ac.iscas.common.tools.core.reflect.ReflectUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.lang.reflect.Field;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 表格通用操作工具类，使用Templet前后台交互协议
 *
 * @author zhuquanwen
 * @date 2018/7/26 16:48
 */
@SuppressWarnings({"unused", "rawtypes"})
@Service
@Slf4j
@Transactional(rollbackFor = Throwable.class)
//@ConditionalOnMybatis
public class TableService {
    @Autowired
    private DynamicMapper dynamicMapper;

    /**
     * 根据TableSearchRequest 生成一个动态SQL
     *
     * @param request            {@link TableSearchRequest} 前端发送的查询条件
     * @param tableName          表名
     * @param extendSqlCondition 扩展SQL名
     * @return java.lang.String
     * @date 2018/8/27
     */
    public String dynamicSql(TableSearchRequest request, String tableName, String extendSqlCondition) {

        //构建SQL
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM ").append(tableName);
        sb.append(" WHERE 1 = 1 ");

        //编写WHERE 后的条件
        String afterWhereSql = getAfterWhereSql(request, extendSqlCondition);
        sb.append(afterWhereSql);
        String sql = sb.toString();
        log.debug("SQL:" + sql);
        return sql;
    }

    public String dynamicCountSql(TableSearchRequest request, String tableName, String extendSqlCondition) {
        //构建SQL
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT COUNT(*) AS COUNT FROM ").append(tableName);
        sb.append(" WHERE 1 = 1 ");

        //编写WHERE 后的条件
        String afterWhereSql = getAfterWhereSql(request, extendSqlCondition);
        sb.append(afterWhereSql);
        String sql = sb.toString();
        log.debug("SQL:" + sql);
        return sql;
    }


    public <T> String dynamicSql(TableSearchRequest request, Class<T> tClass, String extendSqlCondition) {
        return dynamicSql(request, tClass.getSimpleName(), extendSqlCondition);
    }

    public List<Map> dynamicDataResult(TableSearchRequest request, String tableName, String extendSqlCondition) {
        String sql = dynamicSql(request, tableName, extendSqlCondition);
        return dynamicMapper.selectBySql(sql);
    }

    public long dynamicDataCount(TableSearchRequest request, String tableName, String extendSqlCondition) {
        String sql = dynamicCountSql(request, tableName, extendSqlCondition);
        List<Map> countMaps = dynamicMapper.selectBySql(sql);
        long count = 0;
        if (countMaps != null && countMaps.size() > 0) {
            count = (long) countMaps.get(0).get("COUNT");
        }
        return count;
    }

    public TableResponse dynamicResponse(TableSearchRequest request, String tableName, String extendSqlCondition) {
        TableResponse tableResponse = new TableResponse();
        TableResponseData<Map> tableResponseData = new TableResponseData<>();
        long count = dynamicDataCount(request, tableName, extendSqlCondition);
        List<Map> data = dynamicDataResult(request, tableName, extendSqlCondition);
        tableResponseData.setData(data);
        Integer pageSize = request.getPageSize();
//        Long rows = count%pageSize == 0 ? count/pageSize : count/pageSize + 1;
        Long rows = count;
        tableResponseData.setRows(rows);
        tableResponse.setValue(tableResponseData);
        return tableResponse;
    }


    public List<Field> getSaveFields(Object saveData, String tableName, TableHeaderResponseData headerData, boolean superClassProps) {
        if (saveData == null) {
            throw Exceptions.runtimeException("保存的数据不能为空");
        }
        if (headerData == null) {
            throw Exceptions.runtimeException("表头不能为空");
        }
        return ReflectUtils.getDistinctFields(saveData.getClass());
    }


    /**
     * <p>传入带保存的实体，表名，表头信息 保存这个实体到数据库，并按表头配置作校验，
     * 返回受影响的条数<p/>
     *
     * @param saveData        带保存的实体数据
     * @param tableName       表名
     * @param headerData      表头信息
     * @param superClassProps 实体是否读取其父类的属性
     * @param ruleCallback    校验规则回掉函数，可以在这里自定义校验，比如校验重复等
     * @return java.lang.Object 主键
     * @throws Exception 异常
     * @date 2018/9/6
     * 
     */
    public int save(Object saveData, String tableName, TableHeaderResponseData headerData
            , boolean superClassProps, RuleCallback ruleCallback) throws Exception {
        int result;
        //校验
        validateProps(saveData, headerData, ruleCallback);
        //获取保存SQL
        String sql = getSaveSql(saveData, tableName, headerData, superClassProps);
        dynamicMapper.insertBySql(sql);
        return 1;
    }


    /**
     * <p>传入带保存的实体，表名，表头信息 保存这个实体到数据库，并按表头配置作校验，
     * 返回插入数据的主键
     * 这里返回主键仅支持MYSQL<p/>
     *
     * @param saveData        带保存的实体数据
     * @param tableName       表名
     * @param headerData      表头信息
     * @param superClassProps 实体是否读取其父类的属性
     * @param ruleCallback    校验规则回掉函数，可以在这里自定义校验，比如校验重复等
     * @return java.lang.Object 主键
     * @throws Exception 异常
     * @date 2018/9/6
     * 
     */
    @Transactional(rollbackFor = Exception.class)
    public Object saveForMysql(Object saveData, String tableName, TableHeaderResponseData headerData
            , boolean superClassProps, RuleCallback ruleCallback) throws Exception {
        Object result;

        //校验
        validateProps(saveData, headerData, ruleCallback);
        //获取保存SQL
        String sql = getSaveSql(saveData, tableName, headerData, superClassProps);
        dynamicMapper.insertBySql(sql);
        String getIdSql = "SELECT LAST_INSERT_ID() as id";
        List<Map> ids = dynamicMapper.selectBySql(getIdSql);
        Map map = ids.get(0);
        Object idObj = map.get("id");
        if (idObj instanceof BigInteger bigInteger) {
            result = bigInteger.intValue();
        } else {
            result = idObj;
        }
        return result;
    }

    /**
     * 校验
     *
     * @param saveData     带保存的实体数据
     *                     //     * @param tableName 表名
     * @param headerData   表头信息
     *                     //     * @param superClassProps 实体是否读取其父类的属性
     * @param ruleCallback 校验规则回掉函数，可以在这里自定义校验，比如校验重复等
     * @throws Exception 异常
     * @date 2018/9/6
     * 
     */
    public void validateProps(Object saveData, TableHeaderResponseData headerData
            , RuleCallback ruleCallback) throws Exception {

        if (saveData == null) {
            throw Exceptions.runtimeException("保存的数据不能为空");
        }
        if (headerData == null) {
            throw Exceptions.runtimeException("表头不能为空");
        }
        List<TableField> tableFields = headerData.getCols();
        List<Map<String, Object>> serverValidateList = new ArrayList<>();

        for (TableField tableField : tableFields) {
            if (tableField.getRule() != null) {
                Rule rule = tableField.getRule();
                if (rule != null) {
                    Object value;
                    if (saveData instanceof Map saveDataMap) {
                        value = saveDataMap.get(tableField.getField());
                    } else {
                        value = ReflectUtils.invokeGet(saveData, tableField.getField());
                    }

                    if (rule.isRequired() && ObjectUtils.isEmpty(value)) {
                        //必须有值
                        throw Exceptions.validDataException(tableField.getHeader() + "不能为空");
                    }
                    if (rule.getReg() != null && !ObjectUtils.isEmpty(value)
                            && !String.valueOf(value).matches(rule.getReg())) {
                        //正则表达式校验
                        throw Exceptions.validDataException(tableField.getHeader() + "格式校验未通过");
                    }
                    if (rule.getLength() != null && !ObjectUtils.isEmpty(value)) {
                        //长度校验
                        Map<String, Integer> lengthMap = rule.getLength();
                        if (lengthMap.containsKey("min")) {
                            if (String.valueOf(value).length() < lengthMap.get("min")) {
                                throw Exceptions.validDataException(tableField.getHeader() + "长度不得小于" + lengthMap.get("min"));
                            }
                            if (String.valueOf(value).length() > lengthMap.get("max")) {
                                throw Exceptions.validDataException(tableField.getHeader() + "长度不得大于" + lengthMap.get("max"));
                            }
                        }
                    }
                    //校验回调函数
                    if (ruleCallback != null) {
                        ruleCallback.validate(saveData, tableField);
                    }
                }
            }
        }
    }

    /**
     * 获取保存的SQL
     *
     * @param saveData        带保存的实体数据
     * @param tableName       表名
     * @param headerData      表头信息
     * @param superClassProps 实体是否读取其父类的属性
     * @return java.lang.String
     * @throws IllegalAccessException IllegalAccessException
     * @date 2018/9/6
     * 
     */
    public String getSaveSql(Object saveData, String tableName, TableHeaderResponseData headerData, boolean superClassProps) throws IllegalAccessException {

        String sql;
        List<Field> fields = getSaveFields(saveData, tableName, headerData, superClassProps);
        StringBuilder sb = new StringBuilder();
        sb.append("INSERT INTO ");
        sb.append(tableName).append(" ( ");
        for (Field field : fields) {
            Object obj = ReflectUtils.getValue(field, saveData);
            if (obj != null) {
                sb.append(field.getName()).append(" ,");
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append(" ) ").append(" VALUES( ");
        //构建插入SQL
        for (Field field : fields) {
            Object obj = ReflectUtils.getValue(field, saveData);
            if (obj != null) {
                sb.append("'");
                sb.append(obj);
                sb.append("',");
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append(")");
        sql = sb.toString();
        log.debug("insert sql:" + sql);
        return sql;
    }

    public String getUpdateSql(Object saveData, String tableName, TableHeaderResponseData headerData, boolean superClassProps) throws IllegalAccessException {

        String sql;
        List<Field> fields = getSaveFields(saveData, tableName, headerData, superClassProps);
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE ");
        sb.append(tableName).append(" SET ");
        for (Field field : fields) {
            Object obj = ReflectUtils.getValue(field, saveData);
            if (obj != null) {
                sb.append(field.getName()).append(" ,");
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append(" ) ").append(" VALUES( ");
        //构建插入SQL
        for (Field field : fields) {
            Object obj = ReflectUtils.getValue(field, saveData);
            if (obj != null) {
                sb.append("'");
                sb.append(obj);
                sb.append("',");
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append(")");
        sql = sb.toString();
        log.debug("insert sql:" + sql);
        return sql;
    }

    protected String getAfterWhereSql(TableSearchRequest request, String extendSqlCondition) {
        Integer pageNumber = request.getPageNumber();
        Integer pageSize = request.getPageSize();
        Map<String, List> filter = request.getFilter();
        Map<String, TableSearchType> searchType = request.getSearchType();
        String sortField = request.getSortField();
        TableSortType sortOrder = request.getSortOrder();
        StringBuilder sb = new StringBuilder();
        if (filter != null) {
            for (Map.Entry<String, List> entry : filter.entrySet()) {
                //拼接各个字段查询
                String field = entry.getKey();
                List value = entry.getValue();
                if (CollectionUtils.isNotEmpty(value)) {
                    sb.append(" AND ").append(field);
                    if (searchType != null) {
                        if (searchType.get(field) != null) {
                            //构建查询方式(like prefix 等)
                            switch (searchType.get(field)) {
                                case like -> {
                                    //如果模糊匹配
                                    sb.append(" like '%");
                                    sb.append(value.get(0)).append("%'");
                                }
                                case prefix -> {
                                    //如果是前缀查询
                                    sb.append(" like '");
                                    sb.append(value.get(0)).append("%'");
                                }
                                case range -> {
                                    //如果是范围查询
                                    Object v1 = value.get(0);
                                    Object v2 = value.get(1);
                                    if (v1 == null || Objects.equals("null", v1)) {
                                        sb.append(" < '");
                                        sb.append(v2).append("'");
                                    } else if (v2 == null || Objects.equals("null", v2)) {
                                        sb.append(" > '");
                                        sb.append(v1).append("'");
                                    } else if (v1 != null && !Objects.equals("null", v1)
                                            && v2 != null && !Objects.equals("null", v2)) {
                                        sb.append(" > '");
                                        sb.append(v1).append("'");
                                        sb.append(" AND ");
                                        sb.append(field);
                                        sb.append(" < '");
                                        sb.append(v2).append("'");
                                    }
                                }
                                case exact -> {}
                                default -> {
                                    //如果是精确查询
                                    sb.append(" = '");
                                    sb.append(value.get(0)).append("'");
                                }
                            }
                        }
                    } else {
                        //默认就是精确查询
                        sb.append(" = '");
                        sb.append(value.get(0)).append("'");


                    }
                }
            }
        }

        //扩展SQL条件
        if (extendSqlCondition != null) {
            sb.append(" AND ");
            sb.append(extendSqlCondition);
        }

        //排序
        if (sortField != null) {
            sb.append(" ORDER BY ");
            sb.append(sortField);

            if (sortOrder != null) {
                sb.append(sortOrder.toString().toUpperCase());
            } else {
                sb.append(" ASC ");
            }
        }

        //分页
        int start = (pageNumber - 1) * pageSize;
        int end = pageSize * pageNumber;
        sb.append(" LIMIT ");
        sb.append(start);
        sb.append(" , ");
        sb.append(end);
        return sb.toString();
    }

}
