package cn.ac.iscas.common.mybatis.table.service;

import cn.ac.iscas.common.mybatis.config.db.TableDefinitionConfig;
import cn.ac.iscas.common.mybatis.table.TableDefinitionSqlContext;
import cn.ac.iscas.common.mybatis.table.mapper.ColumnDefinitionMapper;
import cn.ac.iscas.common.mybatis.table.mapper.TableDefinitionMapper;
import cn.ac.iscas.common.mybatis.table.model.ColumnDefinition;
import cn.ac.iscas.common.mybatis.table.model.TableDefinition;
import cn.ac.iscas.common.mybatis.toolkit.EnvironmentHolder;
import cn.ac.iscas.common.mybatis.toolkit.MapperUtils;
import cn.ac.iscas.common.template.annotation.table.TbField;
import cn.ac.iscas.common.template.annotation.table.TbFieldRule;
import cn.ac.iscas.common.template.annotation.table.TbSetting;
import cn.ac.iscas.common.template.common.ResponseEntity;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.Exceptions;
import cn.ac.iscas.common.template.exception.HeaderException;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.helper.HeaderHelper;
import cn.ac.iscas.common.template.helper.ReflectHelper;
import cn.ac.iscas.common.template.view.table.*;
import cn.ac.iscas.common.template.view.validator.Rule;
import cn.ac.iscas.common.tools.core.collection.MapRaiseUtils;
import cn.ac.iscas.common.tools.core.reflect.ReflectUtils;
import cn.ac.iscas.common.tools.core.string.StringRaiseUtils;
import cn.ac.iscas.common.web.tools.http.CustomHttpClient;
import cn.ac.iscas.common.web.tools.json.JsonUtils;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ReflectUtil;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.core.metadata.TableFieldInfo;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.core.type.TypeReference;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.MapUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.*;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 表格自定义操作服务
 *
 * @author DataDong
 * @date Create in 2018/9/11 14:24
 */
@SuppressWarnings({"deprecation", "AlibabaLowerCamelCaseVariableNaming", "AliDeprecation", "AlibabaMethodTooLong", "rawtypes", "unchecked", "unused"})
@Service
@Slf4j
//@ConditionalOnMybatis
public class TableDefinitionService {

    private TableDefinitionMapper tableDefinitionMapper;

    private TableDefinitionConfig tableDefinitionConfig;

    private ColumnDefinitionMapper columnDefinitionMapper;

    private TableDefinitionSqlContext tableDefinitionSqlContext;

    private Pattern tableIdentityPattern = Pattern.compile("^[A-Za-z_]+$");

    public TableDefinitionService() {

    }

    @Autowired
    public TableDefinitionService(TableDefinitionSqlContext tableDefinitionSqlContext, ColumnDefinitionMapper columnDefinitionMapper,
                                  TableDefinitionConfig tableDefinitionConfig, TableDefinitionMapper tableDefinitionMapper) {
        this.tableDefinitionSqlContext = tableDefinitionSqlContext;
        this.columnDefinitionMapper = columnDefinitionMapper;
        this.tableDefinitionConfig = tableDefinitionConfig;
        this.tableDefinitionMapper = tableDefinitionMapper;
    }

    private static class CustomHttpClientHodler {
        private static final CustomHttpClient httpClient;

        static {
            httpClient = new CustomHttpClient(new CustomHttpClient.HttpClientProps());
        }
    }

    /**
     * 单例模式获取HttpClient
     *
     */
    private static CustomHttpClient getHttpClient() {
        return CustomHttpClientHodler.httpClient;
    }

    /**
     * 表从mysql导入神州通用数据库后有些字段多了很多空格，trim处理一下
     */
    private void trimColumnDefinitions(List<ColumnDefinition> columnDefinitions) {
        if (CollectionUtils.isNotEmpty(columnDefinitions)) {
            columnDefinitions.forEach(this::trimStrOfObj);
        }
    }

    /**
     * 表从mysql导入神州通用数据库后有些字段多了很多空格，trim处理一下
     */
    private void trimStrOfObj(Object obj) {
        ReflectUtils.getDistinctFields(obj.getClass()).stream()
                .filter(field -> field.getType() == String.class)
                .forEach(field -> {
                    try {
                        Object o = ReflectUtils.getValue(field, obj);
                        if (o != null) {
                            ReflectUtils.setValue(field, obj, o.toString().trim());
                        }
                    } catch (IllegalAccessException e) {
                        System.err.println(e.getMessage());
                    }
                });
    }

    /**
     * 获取表头
     *
     * @param clazz                实体类class
     * @param autoConvertSelectUrl 是否从url中获取下拉列表选项
     * @return cn.ac.iscas.common.template.view.table.TableHeaderResponse
     * @date 2025/12/4
     */
    @Transactional(rollbackFor = Exception.class)
    public TableHeaderResponse getTableHeader(Class clazz, boolean autoConvertSelectUrl) throws BaseException {
        TbSetting tbs = (TbSetting) clazz.getAnnotation(TbSetting.class);
        if (tbs == null) {
            throw Exceptions.formatHeaderException("生成表头失败,类：[{}]缺少@TbSetting注解", clazz.getSimpleName());
        }
        String tableName;
        if (clazz.isAnnotationPresent(TableName.class)) {
            tableName = ((TableName) clazz.getAnnotation(TableName.class)).value();
        } else {
            tableName = StringRaiseUtils.convertToUnderline(clazz.getSimpleName()).toLowerCase();
        }
        // 如果数据库中不存在该表的表头定义，就解析注解，存储到数据库中
        TableDefinition tableDefinition = tableDefinitionMapper.selectOne(Wrappers.lambdaQuery(TableDefinition.class)
                .eq(TableDefinition::getTableIdentity, tableName), false);
        if (Objects.isNull(tableDefinition)) {
            // 表信息存入数据库中
            tableDefinition = new TableDefinition();
            tableDefinition.setTableIdentity(tableName);
            tableDefinition.setTitle(Objects.equals("", tbs.title()) ? null : tbs.title());
            tableDefinition.setTableName(tableName);
            tableDefinition.setSqlStatement("SELECT * FROM " + tableName);
            tableDefinition.setCheckbox(tbs.checkbox());
            tableDefinition.setViewType(tbs.viewType() == null ? null : tbs.viewType().toString());
            tableDefinition.setCellEditable(tbs.cellEditable());

            // 列信息存入数据库中
            Field[] declaredFields = ReflectHelper.getFieldsDirectly(clazz);
            if (ArrayUtil.isNotEmpty(declaredFields)) {
                int seq = 0;
                List<String> primaryKeyFields = new ArrayList<>();
                for (Field field : declaredFields) {
                    if (field.isAnnotationPresent(TbField.class)) {
                        TbField tbField = field.getAnnotation(TbField.class);
                        ColumnDefinition columnDefinition = new ColumnDefinition();
                        columnDefinition.setTableIdentity(tableName);
                        columnDefinition.setField(!"".equals(tbField.field()) ? tbField.field() : field.getName());
                        String header = tbField.header();
                        if ("".equals(header)) {
                            // 尝试从@Schema中获取title
                            String title = "";
                            if (field.isAnnotationPresent(Schema.class)) {
                                Schema annotation = field.getAnnotation(Schema.class);
                                title = annotation.title();
                                if ("".equals(title)) {
                                    title = annotation.description();
                                }
                            }
                            if ("".equals(title)) {
                                // 如果没有@Schema或其title为空，设置header 为fieldName
                                header = columnDefinition.getField();
                            } else {
                                header = title;
                            }
                        }
                        columnDefinition.setHeader(header);
                        columnDefinition.setSeq(++seq);
                        columnDefinition.setEditable(tbField.editable());
                        columnDefinition.setSortable(tbField.sortable());
                        columnDefinition.setType(tbField.type().toString());
                        columnDefinition.setSelectUrl(StringUtils.isBlank(tbField.selectUrl()) ? null : tbField.selectUrl());
                        columnDefinition.setSearch(tbField.search());
                        columnDefinition.setSearchType(tbField.searchType().toString());
                        columnDefinition.setAddable(tbField.addable());
                        columnDefinition.setHidden(tbField.hidden());
                        columnDefinition.setOptions(StringUtils.isBlank(tbField.option()) ? null : tbField.option());
                        columnDefinition.setRefTable(StringUtils.isBlank(tbField.refTable()) ? null : tbField.refTable());
                        columnDefinition.setRefValueColumn(StringUtils.isBlank(tbField.refValueColumn()) ? null : tbField.refValueColumn());
                        columnDefinition.setRefLabelColumn(StringUtils.isBlank(tbField.refLabelColumn()) ? null : tbField.refLabelColumn());
                        TbFieldRule rule = tbField.rule();
                        if (Objects.nonNull(rule)) {
                            columnDefinition.setRequired(rule.required());
                            columnDefinition.setReg(StringUtils.isBlank(rule.reg()) ? null : rule.reg());
                            columnDefinition.setMaxLength(rule.maxLength());
                            columnDefinition.setMinLength(rule.minLength());
                            columnDefinition.setDistinctCol(rule.distinct());
                        }
                        if (tbField.primaryKey()) {
                            primaryKeyFields.add(field.getName());
                        }
                        columnDefinitionMapper.insert(columnDefinition);
                    }
                }
                if (!primaryKeyFields.isEmpty()) {
                    tableDefinition.setPrimaryKey(String.join(",", primaryKeyFields));
                }
            }
            tableDefinitionMapper.insert(tableDefinition);
        }

        // 从数据库中读取
        return getTableHeader(tableName, autoConvertSelectUrl);
    }

    /**
     * 获取表格的表头定义
     *
     * @param tableIdentity        tableIdentity
     * @param autoConvertSelectUrl 是否将selectUrl读取到表头中
     * @return TableHeaderResponse
     */
    @SuppressWarnings("UnusedAssignment")
    public TableHeaderResponse getTableHeader(String tableIdentity, boolean autoConvertSelectUrl) throws BaseException {
        TableHeaderResponse tableHeaderResponse = new TableHeaderResponse();
        long start = System.currentTimeMillis();
        try {
            if (ObjectUtils.isEmpty(tableIdentity)) {
                throw Exceptions.baseException("传入表格标识参数为空", "parameter is empty or null");
            }

            List<ColumnDefinition> columnDefinitions = getColumnDefinitions(tableIdentity);
            if (columnDefinitions == null || columnDefinitions.isEmpty()) {
                throw Exceptions.baseException(String.format("[%s]的表头定义不存在！", tableIdentity), String.format("column definition not exist for [%s]", tableIdentity));
            }

            //添加表格定义
            TableDefinition tableDefinition = tableDefinitionMapper.selectOne(Wrappers.lambdaQuery(TableDefinition.class)
                    .eq(TableDefinition::getTableIdentity, tableIdentity));
            trimStrOfObj(tableDefinition);

            String primaryKey = tableDefinition.getPrimaryKey();
            if (StringUtils.isEmpty(primaryKey)) {
                primaryKey = tableDefinitionConfig.getPrimaryKey();
                if (StringUtils.isEmpty(primaryKey)) {
                    primaryKey = "id";
                }
            }

            TableHeaderResponseData tableHeaderResponseData = new TableHeaderResponseData();
            tableHeaderResponseData.setCols(analyzeTableField(columnDefinitions, autoConvertSelectUrl));

            TableSetting tableSetting = convertToTableSetting(tableDefinition);
            tableHeaderResponseData.setSetting(tableSetting);
            tableHeaderResponse.setValue(tableHeaderResponseData);
        } catch (Exception e) {
            throw Exceptions.baseException("获取表头失败", e);
        } finally {
            tableHeaderResponse.setTookInMillis(System.currentTimeMillis() - start);
        }
        return tableHeaderResponse;
    }

    /**
     * 通过实体类查询表格数据
     *
     * @param clazz        实体类Class
     * @param request      请求
     * @param dynamicParam 额外的动态参数
     * @param dynamicSql   额外的动态SQL
     * @return cn.ac.iscas.common.template.view.table.TableResponse<T>
     * @date 2025/12/5
     */
    public <T> TableResponseData<T> searchData(Class<T> clazz, TableSearchRequest request, Map<String, Object> dynamicParam,
                                               String dynamicSql) throws ValidDataException {
        BaseMapper<T> mapper = MapperUtils.getMapper(clazz);
        TableInfo tableInfo = TableInfoHelper.getTableInfo(clazz);
        List<TableFieldInfo> fieldList = tableInfo.getFieldList();
        String tableName = tableInfo.getTableName();

        //查询表格定义
        TableDefinition tableDefinition = getTableDefinition(tableName);
        trimStrOfObj(tableDefinition);
        List<ColumnDefinition> columnDefinitions = getColumnDefinitions(tableName);
        //noinspection ConstantConditions
        addDynamicParamToRequest(request, dynamicParam);

        // 通过request构建查询条件
        LambdaQueryWrapper<T> queryWrapper = checkAndBuildQueryWrapper(request, clazz, columnDefinitions);
        // 构建动态查询条件
        if (StringUtils.isNoneBlank(dynamicSql)) {
            queryWrapper.apply(dynamicSql);
        }

        // 构建分页、排序条件，并执行查询
        Integer pageNumber = request.getPageNumber();
        Integer pageSize = request.getPageSize();
        String sortField = request.getSortField();
        TableSortType sortOrder = request.getSortOrder();
        Page<T> page = Page.of(pageNumber, pageSize);
        if (sortField != null) {
            OrderItem orderItem = sortOrder == null || TableSortType.asc == sortOrder ? OrderItem.asc(sortField) : OrderItem.desc(sortField);
            page.setOrders(List.of(orderItem));
        }
        page = mapper.selectPage(page, queryWrapper);
        TableResponseData<T> tableResponseData = new TableResponseData<>();
        tableResponseData.setRows(page.getTotal());
        tableResponseData.setData(page.getRecords());
        return tableResponseData;

    }

    /**
     * 通过实体类查询表格数据
     *
     * @param clazz        实体类Class
     * @param request      请求
     * @param dynamicParam 额外的动态参数
     * @param dynamicSql   额外的动态SQL
     * @return cn.ac.iscas.common.template.view.table.TableResponse<T>
     * @date 2025/12/5
     */
    public <T> TableResponse<T> searchDataToRes(Class<T> clazz, TableSearchRequest request, Map<String, Object> dynamicParam,
                                                String dynamicSql) throws ValidDataException {
        TableResponse tableResponse = new TableResponse();
        long start = System.currentTimeMillis();
        try {
            TableResponseData<T> tableResponseData = searchData(clazz, request, dynamicParam, dynamicSql);
            tableResponse.setValue(tableResponseData);
        } finally {
            tableResponse.setTookInMillis(System.currentTimeMillis() - start);
        }
        return tableResponse;
    }

    /**
     * 通过tableIdentity查询表格数据
     *
     * @param tableIdentity 表格标识
     * @param request       请求
     * @param dynamicParam  额外的动态参数
     * @param dynamicSql    额外的动态SQL
     * @return cn.ac.iscas.common.template.view.table.TableResponseData<T>
     * @date 2025/12/5
     */
    public <T> TableResponseData<T> searchData(String tableIdentity, TableSearchRequest request, Map<String, Object> dynamicParam,
                                               String dynamicSql) throws ValidDataException {
        Map<String, TableFieldInfo> tableFieldInfoMap = new HashMap<>();
        TableInfo tableInfo = TableInfoHelper.getTableInfo(tableIdentity);
        if (Objects.nonNull(tableInfo)) {
            List<TableFieldInfo> fieldList = tableInfo.getFieldList();
            tableFieldInfoMap = fieldList.stream().collect(Collectors.toMap(tfi -> tfi.getField().getName(), tfi -> tfi));
        }

        TableResponse tableResponse = new TableResponse();
        long start = System.currentTimeMillis();

        //查询表格定义
        TableDefinition tableDefinition = getTableDefinition(tableIdentity);
        List<ColumnDefinition> columnDefinitions = getColumnDefinitions(tableIdentity);
        //noinspection ConstantConditions

        //将动态参数放在Request中
        addDynamicParamToRequest(request, dynamicParam);
        Map<String, List> paramMap = request.getFilter();

        // 构建查询条件
        WhereResult result = getWhereResult(request, dynamicSql, paramMap, columnDefinitions, tableFieldInfoMap, tableDefinition);
        String dataSql;
        String countSql;

        if (!result.where().isEmpty()) {
            countSql = "SELECT COUNT(1) FROM (" + result.sql() + " WHERE " + result.where() + ") t";
            dataSql = "SELECT * FROM (" + result.sql() + " WHERE " + result.where() + ") t";
        } else {
            countSql = "SELECT COUNT(1) FROM (" + result.sql() + ") t";
            dataSql = result.sql();
        }

        //查询count
        TableResponseData tableResponseData = new TableResponseData();
        log.debug("count sql : " + countSql);
        int count = tableDefinitionMapper.getCountBySql(countSql, result.sqlParamMap());
        tableResponseData.setRows((long) count);

        //查询数据
        if (count > (request.getPageSize() * (request.getPageNumber() - 1))) {
            if (!StringUtils.isEmpty(request.getSortField())) {
                dataSql = String.format(dataSql + " ORDER BY %s %s ", convertKeyToColumn(request.getSortField(), tableFieldInfoMap), request.getSortOrder().name().toUpperCase());
            }
            dataSql = tableDefinitionSqlContext.pageSql(dataSql, request.getPageNumber(), request.getPageSize());
            log.debug("get data sql : " + result.sql());
            List<Map<String, Object>> datas = tableDefinitionMapper.getDataBySql(dataSql, result.sqlParamMap());
            // 将结果转为驼峰
            datas = datas.stream().map(MapRaiseUtils::convertToHump).collect(Collectors.toList());
            tableResponseData.setData(datas);
        }
        return tableResponseData;
    }

    /**
     * 通过tableIdentity查询表格数据
     *
     * @param tableIdentity 表格标识
     * @param request       请求
     * @param dynamicParam  额外的动态参数
     * @param dynamicSql    额外的动态SQL
     * @return cn.ac.iscas.common.template.view.table.TableResponse<T>
     * @date 2025/12/5
     */
    public <T> TableResponse<T> searchDataToRes(String tableIdentity, TableSearchRequest request, Map<String, Object> dynamicParam,
                                                String dynamicSql) throws ValidDataException {
        TableResponse tableResponse = new TableResponse();
        long start = System.currentTimeMillis();
        try {
            TableResponseData<T> tableResponseData = searchData(tableIdentity, request, dynamicParam, dynamicSql);
            tableResponse.setValue(tableResponseData);
        } finally {
            tableResponse.setTookInMillis(System.currentTimeMillis() - start);
        }
        return tableResponse;
    }

    /**
     * 删除表格记录
     *
     * @param clazz 实体类Class
     * @param ids   id列表
     * @return ResponseEntity
     */
    public <T> ResponseEntity<Void> batchDeleteData(Class<T> clazz, List<Serializable> ids) {
        ResponseEntity<Void> responseEntity = new ResponseEntity<>();
        long start = System.currentTimeMillis();
        try {
            //查询表格定义
            BaseMapper<T> mapper = MapperUtils.getMapper(clazz);
            mapper.deleteByIds(ids);
        } finally {
            responseEntity.setTookInMillis(System.currentTimeMillis() - start);
        }
        return responseEntity;
    }

    /**
     * 删除表格记录
     *
     * @param tableIdentity 表名
     * @param ids           id列表
     * @return ResponseEntity
     */
    public <T> ResponseEntity<Void> batchDeleteData(String tableIdentity, List<Serializable> ids) throws ValidDataException {
        Class<T> clazz = getClazzByTableIdentity(tableIdentity);
        return batchDeleteData(clazz, ids);
    }

    /**
     * 删除表格记录
     *
     * @param tableIdentity 表格标识
     * @param id            id
     * @return ResponseEntity
     */
    public <T> ResponseEntity<Void> deleteData(String tableIdentity, Serializable id) throws ValidDataException {
        Class<T> clazz = getClazzByTableIdentity(tableIdentity);
        return deleteData(clazz, id);
    }


    /**
     * 删除表格记录
     *
     * @param clazz 表格实体类Class
     * @param id    id
     * @return ResponseEntity
     */
    public <T> ResponseEntity<Void> deleteData(Class<T> clazz, Serializable id) throws ValidDataException {
        ResponseEntity<Void> responseEntity = new ResponseEntity<>();
        long start = System.currentTimeMillis();
        try {
            //查询表格定义
            BaseMapper<T> mapper = MapperUtils.getMapper(clazz);
            mapper.deleteById(id);
        } finally {
            responseEntity.setTookInMillis(System.currentTimeMillis() - start);
        }
        return responseEntity;
    }

    /**
     * 保存数据
     *
     * @param clazz 实体类名
     * @param item  值
     * @return cn.ac.iscas.common.template.common.ResponseEntity<java.lang.Void>
     * @date 2025/12/5
     */
    public <T> ResponseEntity<Void> saveOrUpdateData(Class<T> clazz, T item) {
        ResponseEntity<Void> responseEntity = new ResponseEntity<>();
        long start = System.currentTimeMillis();
        try {
            BaseMapper<T> mapper = MapperUtils.getMapper(clazz);
            mapper.insertOrUpdate(item);
        } finally {
            responseEntity.setTookInMillis(System.currentTimeMillis() - start);
        }
        return responseEntity;
    }

    /**
     * 保存数据
     *
     * @param tableIdentity 表的标识
     * @param item          值
     * @return cn.ac.iscas.common.template.common.ResponseEntity<java.lang.Void>
     * @date 2025/12/5
     */
    public <T> ResponseEntity<Void> saveOrUpdateData(String tableIdentity, T item) throws ValidDataException {
        Class<T> clazz = getClazzByTableIdentity(tableIdentity);
        return saveOrUpdateData(clazz, item);
    }

    /**
     * 保存数据
     *
     * @param tableIdentity 表的标识
     * @param data          数据
     * @return cn.ac.iscas.common.template.common.ResponseEntity<java.lang.Void>
     * @date 2025/12/5
     */
    public <T> ResponseEntity<Void> saveOrUpdateData(String tableIdentity, Map<String, Object> data) throws ValidDataException {
        Class<T> clazz = getClazzByTableIdentity(tableIdentity);
        T item = Convert.convert(clazz, data);
        return saveOrUpdateData(clazz, item);
    }

    public <T> ResponseEntity<Void> saveData(Class<T> clazz, T item) throws BaseException {
        // 校验数据
        validateProps(clazz, item, false);
        return saveOrUpdateData(clazz, item);
    }

    public <T> ResponseEntity<Void> editData(Class<T> clazz, T item) throws BaseException {
        // 校验数据
        validateProps(clazz, item, true);
        return saveOrUpdateData(clazz, item);
    }

    private <T> void validateProps(Class<T> clazz, T item, boolean isEdit) throws BaseException {
        TableHeaderResponse tableHeader = getTableHeader(clazz, false);
        TableHeaderResponseData resData = tableHeader.getValue();
        List<TableField> cols = resData.getCols();
        // 校验数据
        Field[] fields = ReflectUtils.getFields(clazz, "serialVersionUID");
        for (TableField col : cols) {
            String field = col.getField();
            if (StringUtils.isBlank(field)) {
                continue;
            }
            Optional<Field> fieldOptional = Arrays.stream(fields).filter(f -> Objects.equals(f.getName(), field)).findFirst();
            if (fieldOptional.isPresent()) {
                Field itemField = fieldOptional.get();
                Object value;
                try {
                    value = ReflectUtils.getValue(itemField, item);
                } catch (IllegalAccessException e) {
                    throw new ValidDataException("获取字段:[" + field + "]值失败", e);
                }
                Rule rule = col.getRule();
                if (Objects.nonNull(rule)) {
                    if (rule.isRequired() && (Objects.isNull(value) || StringUtils.isBlank(value.toString()))) {
                        // 校验必填字段
                        throw new ValidDataException("字段:[" + field + "]必填");
                    }
                    if (StringUtils.isNotBlank(rule.getReg()) && Objects.nonNull(value)) {
                        // 校验正则表达式
                        if (!Pattern.matches(rule.getReg(), value.toString())) {
                            throw new ValidDataException("字段:[" + field + "]值不符合正则表达式");
                        }
                    }
                    if (rule.getLength() != null && Objects.nonNull(value)) {
                        // 校验长度
                        Map<String, Integer> length = rule.getLength();
                        if (MapUtils.isNotEmpty(length)) {
                            Integer min = length.get("min");
                            Integer max = length.get("min");
                            if (min > 0 && value.toString().length() < min) {
                                throw new ValidDataException("字段:[" + field + "]值长度不能小于" + min);
                            }
                            if (max > 0 && value.toString().length() > max) {
                                throw new ValidDataException("字段:[" + field + "]值长度不能大于" + max);
                            }
                        }
                    }
                    if (rule.getHighVal() != null && Objects.nonNull(value)) {
                        // 校验最大值
                        if (rule.isContainsHigh()) {
                            if (value.toString().compareTo(rule.getHighVal().toString()) > 0) {
                                throw new ValidDataException("字段:[" + field + "]值不能大于" + rule.getHighVal());
                            }
                        } else {
                            if (value.toString().compareTo(rule.getHighVal().toString()) >= 0) {
                                throw new ValidDataException("字段:[" + field + "]值不能大于" + rule.getHighVal());
                            }
                        }
                    }
                    if (rule.getLowVal() != null && Objects.nonNull(value)) {
                        // 校验最小值
                        if (rule.isContainsLow()) {
                            if (value.toString().compareTo(rule.getLowVal().toString()) < 0) {
                                throw new ValidDataException("字段:[" + field + "]值不能小于" + rule.getLowVal());
                            }
                        } else {
                            if (value.toString().compareTo(rule.getLowVal().toString()) <= 0) {
                                throw new ValidDataException("字段:[" + field + "]值不能小于" + rule.getLowVal());
                            }
                        }
                    }
                    if (ArrayUtils.isNotEmpty(rule.getMustIn()) && Objects.nonNull(value)) {
                        if (!ArrayUtils.contains(rule.getMustIn(), value.toString())) {
                            throw new ValidDataException("字段:[" + field + "]值必须是" + Arrays.toString(rule.getMustIn()) + "其中一种");
                        }
                    }
                    if (ArrayUtils.isNotEmpty(rule.getMustNotIn()) && Objects.nonNull(value)) {
                        if (ArrayUtils.contains(rule.getMustNotIn(), value.toString())) {
                            throw new ValidDataException("字段:[" + field + "]值不能是" + Arrays.toString(rule.getMustNotIn()) + "其中一种");
                        }
                    }
                    if (rule.isDistinct() && !isEdit) {
                        LambdaQueryWrapper<T> queryWrapper = getTLambdaQueryWrapper(clazz);
                        SFunction<T, ?> function = t -> ReflectUtil.getFieldValue(t, field);
                        queryWrapper.eq(function, value);
                        BaseMapper<T> mapper = MapperUtils.getMapper(clazz);
                        List<T> ts = mapper.selectList(queryWrapper);
                        if (!ts.isEmpty()) {
                            throw new ValidDataException("字段:[" + field + "]值不能重复");
                        }
                    }
                }
            }
        }
    }

    private <T> LambdaQueryWrapper<T> getTLambdaQueryWrapper(Class<T> clazz) {
        LambdaQueryWrapper<T> queryWrapper = new LambdaQueryWrapper<>(clazz) {
            @Override
            protected String columnToString(SFunction<T, ?> column) {
                try {
                    return getLambdaCapturedField(column);
                } catch (BaseException e) {
                    throw new RuntimeException(e.getMessage(), e);
                }
            }
        };
        return queryWrapper;
    }


    public void convertAnnotationToTableDefinition(Class clazz,
                                                   Connection connection) throws HeaderException, SQLException {
        TableHeaderResponseData headerResponseData = HeaderHelper.convertToHeader(clazz);
        List<TableField> cols = headerResponseData.getCols();
        TableSetting setting = headerResponseData.getSetting();
        String tableName;
        if (clazz.isAnnotationPresent(TableName.class)) {
            tableName = ((TableName) clazz.getAnnotation(TableName.class)).value();
        } else {
            tableName = StringRaiseUtils.convertToUnderline(clazz.getSimpleName()).toLowerCase();
        }

        String deleteSql1 = "DELETE FROM xxtable_definition WHERE table_identity=?";
        try (PreparedStatement statement = connection.prepareStatement(deleteSql1)) {
            statement.setString(1, tableName);
            // 删除表中的定义
            statement.executeUpdate();
        }

        String deleteSql2 = "DELETE FROM xxcolumn_definition WHERE table_identity=?";
        try (PreparedStatement statement = connection.prepareStatement(deleteSql2)) {
            statement.setString(1, tableName);
            // 删除列中的定义
            statement.executeUpdate();
        }
        // 新增表的定义
        String insertSql = "INSERT INTO xxtable_definition (table_identity, title, table_name, sql_statement, checkbox, back_info, " +
                "front_info, view_type, cell_editable, primary_key) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(insertSql)) {
            preparedStatement.setString(1, tableName);
            preparedStatement.setString(2, setting.getTitle());
            preparedStatement.setString(3, tableName);
            preparedStatement.setString(4, "SELECT * FROM " + tableName);
            preparedStatement.setByte(5, setting.getCheckbox() ? (byte) 1 : (byte) 0);
            preparedStatement.setString(6, setting.getBackInfo());
            preparedStatement.setString(7, setting.getFrontInfo());
            preparedStatement.setString(8, setting.getViewType().toString());
            preparedStatement.setByte(9, setting.isCellEditable() ? (byte) 1 : (byte) 0);
            preparedStatement.setString(10, setting.getPrimaryKey());
            preparedStatement.executeUpdate();
        }
        // 新增列定义
        int sequence = 0;
        for (TableField col : cols) {
            String insertColSql = "INSERT INTO xxcolumn_definition (table_identity, field, header, seq, editable, sortable, " +
                    "addable, type, search, search_type, hidden, options, select_url, required, reg, min_length, max_length," +
                    "distinct_col) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(insertColSql)) {
                preparedStatement.setString(1, tableName);
                preparedStatement.setString(2, col.getField());
                preparedStatement.setString(3, col.getHeader());
                preparedStatement.setInt(4, ++sequence);
                preparedStatement.setByte(5, col.isEditable() ? (byte) 1 : (byte) 0);
                preparedStatement.setByte(6, col.isSortable() ? (byte) 1 : (byte) 0);
                preparedStatement.setByte(7, col.isAddable() ? (byte) 1 : (byte) 0);
                preparedStatement.setString(8, col.getType().toString());
                preparedStatement.setByte(9, col.isSearch() ? (byte) 1 : (byte) 0);
                preparedStatement.setString(10, col.getSearchType() == null ? null : col.getSearchType().toString());
                preparedStatement.setByte(11, col.isHidden() ? (byte) 1 : (byte) 0);
                preparedStatement.setString(12, CollectionUtils.isEmpty(col.getOption()) ? null : JsonUtils.toJson(col.getOption()));
                preparedStatement.setString(13, col.getSelectUrl());
                Rule rule = col.getRule();
                if (Objects.nonNull(rule)) {
                    preparedStatement.setByte(14, rule.isRequired() ? (byte) 1 : (byte) 0);
                    preparedStatement.setString(15, rule.getReg());
                    Map<String, Integer> length = rule.getLength();
                    if (MapUtils.isNotEmpty(length)) {
                        preparedStatement.setInt(16, length.get("min"));
                        preparedStatement.setInt(17, length.get("max"));
                    } else {
                        preparedStatement.setObject(16, null);
                        preparedStatement.setObject(17, null);
                    }
                    preparedStatement.setByte(18, rule.isDistinct() ? (byte) 1 : (byte) 0);
                } else {
                    preparedStatement.setObject(14, null);
                    preparedStatement.setObject(15, null);
                    preparedStatement.setObject(16, null);
                    preparedStatement.setObject(17, null);
                    preparedStatement.setObject(18, null);
                }
                preparedStatement.executeUpdate();
            }
        }
    }

    private void handleSelectUrl(TableField tableField, boolean autoConvertSelectUrl) throws HeaderException {
        if (autoConvertSelectUrl && CollectionUtils.isEmpty(tableField.getOption()) &&
                StringUtils.isNotEmpty(tableField.getSelectUrl())) {
            String selectUrl = tableField.getSelectUrl();
            if (StringUtils.isNotBlank(selectUrl)) {
                Environment environment = EnvironmentHolder.getEnvironment();
                String port = environment.getProperty("server.port");
                String contextPath = environment.getProperty("server.servlet.context-path");
                String url = String.format("http://localhost:%s%s%s", port, contextPath, selectUrl);
                // todo 这里可能还有其他转换，以后处理，暂时未支持selectUrl中有变量的情况，也未支持此URL带认证的情况
                try {
                    String options = getHttpClient().doGet(url);
                    if (StringUtils.isNotBlank(options)) {
                        ComboboxResponse comboboxResponse = JsonUtils.fromJson(options, new TypeReference<ComboboxResponse>() {
                        });
                        tableField.setOption(comboboxResponse.getValue());
                    }
                } catch (InterruptedException e) {
                    log.warn("InterruptedException", e);
                    Thread.currentThread().interrupt();
                } catch (Exception e) {
                    throw Exceptions.formatHeaderException(e, "获取[%s]失败", url);
                }
            }
        }
    }


    private String getLambdaCapturedField(Function<?, ?> lambda) throws BaseException {
        for (Field field : lambda.getClass().getDeclaredFields()) {
            if (field.getName().startsWith("arg$")) {
                field.setAccessible(true);
                try {
                    return (String) field.get(lambda);
                } catch (IllegalAccessException e) {
                    throw new BaseException("获取field变量失败", e);
                }
            }
        }
        throw new BaseException("未找到field变量");
    }

    private <T> LambdaQueryWrapper<T> checkAndBuildQueryWrapper(TableSearchRequest request, Class<T> clazz,
                                                                List<ColumnDefinition> columnDefinitions) throws ValidDataException {
        // 将列信息转为Map，方便使用
        Map<String, ColumnDefinition> colMap = columnDefinitions.stream()
                .collect(Collectors.toMap(ColumnDefinition::getField, tf -> tf));
        Map<String, List> filter = request.getFilter();
        LambdaQueryWrapper<T> queryWrapper = getTLambdaQueryWrapper(clazz);
        if (MapUtil.isNotEmpty(filter)) {
            for (Map.Entry<String, List> entry : filter.entrySet()) {
                String field = entry.getKey();
                List conditions = entry.getValue();
                if (CollectionUtil.isEmpty(conditions)) {
                    throw new ValidDataException(String.format("字段:[%s]的查询条件不能为空", field));
                }
                if (!colMap.containsKey(field)) {
                    throw new ValidDataException(String.format("字段:[%s]未在表头中定义", field));
                }
                ColumnDefinition tableField = colMap.get(field);
                if (!tableField.getSearch()) {
                    throw new ValidDataException(String.format("字段:[%s]不支持查询", field));
                }
                String searchTypeStr = tableField.getSearchType();
                if (StringUtils.isBlank(searchTypeStr)) {
                    throw new ValidDataException(String.format("字段:[%s]为定义searchType", field));
                }
                TableSearchType searchType = TableSearchType.valueOf(searchTypeStr);
                SFunction<T, ?> function = t -> ReflectUtil.getFieldValue(t, field);
                switch (searchType) {
                    case exact:
                        queryWrapper.eq(function, conditions.getFirst());
                        break;
                    case like:
                        queryWrapper.like(function, conditions.getFirst());
                        break;
                    case prefix:
                        queryWrapper.likeRight(function, conditions.getFirst());
                        break;
                    case range:
                        if (conditions.size() < 2) {
                            throw new ValidDataException(String.format("字段:[%s]的searchType为range，必须指定一个范围条件", field));
                        }
                        Object from = conditions.get(0);
                        Object to = conditions.get(1);
                        if (Objects.isNull(from) && Objects.isNull(to)) {
                            throw new ValidDataException(String.format("字段:[%s]的searchType为range，两个范围条件不能都为空", field));
                        } else if (Objects.isNull(from)) {
                            queryWrapper.le(function, to);
                        } else if (Objects.isNull(to)) {
                            queryWrapper.ge(function, from);
                        } else {
                            queryWrapper.between(function, from, to);
                        }
                        break;
                    default:
                        break;
                }
            }
        }
        return queryWrapper;
    }

    private static void addDynamicParamToRequest(TableSearchRequest request, Map<String, Object> dynamicParam) {
        if (MapUtil.isNotEmpty(dynamicParam)) {
            Map<String, List> filter = request.getFilter();
            filter = filter == null ? new HashMap<>() : filter;
            for (Map.Entry<String, Object> entry : dynamicParam.entrySet()) {
                Object value = entry.getValue();
                if (!(value instanceof List)) {
                    filter.put(entry.getKey(), List.of(value));
                } else {
                    filter.put(entry.getKey(), (List) value);
                }
            }
            request.setFilter(filter);
        }
    }

    private String convertKeyToColumn(String key, Map<String, TableFieldInfo> tableFieldInfoMap) {
        if (!tableFieldInfoMap.containsKey(key)) {
            return key;
        }
        TableFieldInfo tableFieldInfo = tableFieldInfoMap.get(key);
        String column = tableFieldInfo.getColumn();
        return StringUtils.isEmpty(column) ? key : column;
    }

    private TableSetting convertToTableSetting(TableDefinition tableDefinition) {
        TableSetting tableSetting = new TableSetting();
        tableSetting.setTitle(tableDefinition.getTitle());
        tableSetting.setCheckbox(tableDefinition.getCheckbox());
        tableSetting.setBackInfo(tableDefinition.getBackInfo());
        tableSetting.setFrontInfo(tableDefinition.getFrontInfo());
        //增加判断，修复了传入值为空时异常的BUG
        tableSetting.setViewType((tableDefinition.getViewType() == null || tableDefinition.getViewType().isBlank()) ?
                null : TableViewType.valueOf(tableDefinition.getViewType()));
        return tableSetting;
    }


    /**
     * 将数据表ColumnDefinition转换成控件模型TableField
     *
     * @param columnDefinitions columnDefinitions
     * @return List<TableField>
     */
    private List<TableField> analyzeTableField(List<ColumnDefinition> columnDefinitions, boolean requestOptionsFromUrl)
            throws ValidDataException, HeaderException {
        List<TableField> tableFields = new ArrayList<>();
        for (ColumnDefinition columnDefinition : columnDefinitions) {
            TableField tableField = new TableField();
            tableField.setAddable(columnDefinition.getAddable());
            tableField.setEditable(columnDefinition.getEditable());
            //字段转为驼峰
            tableField.setField(StringRaiseUtils.convertToHump(columnDefinition.getField()));
            tableField.setHeader(columnDefinition.getHeader());
            tableField.setHidden(columnDefinition.getHidden());
            tableField.setLink(columnDefinition.getLink());
            tableField.setSelectUrl(columnDefinition.getSelectUrl());

            //rule
            Rule rule = new Rule();
            rule.setDistinct(columnDefinition.getDistinctCol());
            rule.setReg(columnDefinition.getReg());
            rule.setRequired(columnDefinition.getRequired());
            if (columnDefinition.getMaxLength() != null || columnDefinition.getMinLength() != null) {
                Map<String, Integer> map = new HashMap<>(2);
                if (columnDefinition.getMaxLength() != null) {
                    map.put("max", columnDefinition.getMaxLength());
                }
                if (columnDefinition.getMinLength() != null) {
                    map.put("min", columnDefinition.getMinLength());
                }
                rule.setLength(map);
            }
            tableField.setRule(rule);

            tableField.setSearch(columnDefinition.getSearch());
            tableField.setSearchType(TableSearchType.analyzeSearchType(columnDefinition.getSearchType()));
            String type = columnDefinition.getType();
            tableField.setType(TableFieldType.analyzeFieldType(type));
            tableField.setSortable(columnDefinition.getSortable());

            String options = columnDefinition.getOptions();
            if (!StringUtils.isEmpty(options)) {
                Map<Object, Object> valueMap = JsonUtils.fromJson(options, new TypeReference<HashMap>() {
                });
                List<ComboboxData> comboboxDataList = new ArrayList<>();
                for (Map.Entry<Object, Object> entry : valueMap.entrySet()) {
                    ComboboxData comboboxData = new ComboboxData();
                    comboboxData.setLabel(entry.getValue().toString());
                    comboboxData.setValue(entry.getKey());
                    comboboxDataList.add(comboboxData);
                }
                tableField.setOption(comboboxDataList);
            } else if (!StringUtils.isEmpty(columnDefinition.getRefTable()) &&
                    !StringUtils.isEmpty(columnDefinition.getRefValueColumn()) &&
                    !StringUtils.isEmpty(columnDefinition.getRefLabelColumn())) {
                List<Map<String, Object>> refValues = tableDefinitionMapper.getRefTable(columnDefinition.getRefTable(),
                        columnDefinition.getRefValueColumn(), columnDefinition.getRefLabelColumn());
                List<ComboboxData> comboboxDataList = new ArrayList<>();
                for (Map<String, Object> map : refValues) {
                    ComboboxData comboboxData = new ComboboxData();
                    comboboxData.setLabel(String.valueOf(map.get(columnDefinition.getRefLabelColumn())));
                    comboboxData.setValue(map.get(columnDefinition.getRefValueColumn()));
                    comboboxDataList.add(comboboxData);
                }
                tableField.setOption(comboboxDataList);
            }

            // 通过selectUrl构建option选项
            handleSelectUrl(tableField, requestOptionsFromUrl);
            tableFields.add(tableField);
        }
        return tableFields;
    }

    private List<ColumnDefinition> getColumnDefinitions(String tableIdentity) {
        List<ColumnDefinition> columnDefinitions = columnDefinitionMapper.selectList(Wrappers.lambdaQuery(ColumnDefinition.class)
                .eq(ColumnDefinition::getTableIdentity, tableIdentity));
        columnDefinitions.sort(Comparator.comparingInt(ColumnDefinition::getSeq));
        trimColumnDefinitions(columnDefinitions);
        return columnDefinitions;
    }

    private TableDefinition getTableDefinition(String tableIdentity) throws ValidDataException {
        TableDefinition tableDefinition = tableDefinitionMapper.selectOne(Wrappers.lambdaQuery(TableDefinition.class)
                .eq(TableDefinition::getTableIdentity, tableIdentity), false);
        if (null == tableDefinition) {
            ValidDataException validDataException = new ValidDataException(String.format("[%s]的表格定义不存在！", tableIdentity));
            validDataException.setMsgDetail(String.format("table definition not exist for [%s]", tableIdentity));
            throw validDataException;
        }
        trimStrOfObj(tableDefinition);
        return tableDefinition;
    }

    private WhereResult getWhereResult(TableSearchRequest request, String dynamicSql, Map<String, List> paramMap,
                                       List<ColumnDefinition> columnDefinitions, Map<String, TableFieldInfo> tableFieldInfoMap,
                                       TableDefinition tableDefinition) throws ValidDataException {
        StringBuilder where = new StringBuilder();
        Map<String, Object> sqlParamMap = new HashMap<>(4);
        if (MapUtils.isNotEmpty(paramMap)) {
            for (Map.Entry<String, List> entry : paramMap.entrySet()) {
                List values = entry.getValue();
                //查询条件为空的忽略
                if (CollectionUtils.isEmpty(values)) {
                    continue;
                }
                //查找对应的列定义
                ColumnDefinition columnDefinition = null;
                for (ColumnDefinition col : columnDefinitions) {
                    if (entry.getKey().equalsIgnoreCase(col.getField())) {
                        if (!col.getSearch()) {
                            ValidDataException validDataException = new ValidDataException(
                                    String.format("[%s]列的属性search!=true，不允许检索！", col.getField()));
                            validDataException.setMsgDetail(String.format("search!=true for field [%s]", col.getField()));
                            throw validDataException;
                        }
                        columnDefinition = col;
                        break;
                    }
                }

                //是否找到列定义
                if (null == columnDefinition) {
                    ValidDataException validDataException = new ValidDataException(
                            String.format("找不到[%s]列的定义！", entry.getKey()));
                    validDataException.setMsgDetail(String.format("can not find definition for field [%s]", entry.getKey()));
                    throw validDataException;
                }

                //解析searchType
                TableSearchType searchType = TableSearchType.analyzeSearchType(columnDefinition.getSearchType());
                if (searchType == null) {
                    ValidDataException validDataException = new ValidDataException(
                            String.format("[%s]列的searchType属性配置信息错误！", columnDefinition.getField()));
                    validDataException.setMsgDetail(String
                            .format("invalidate search type config [%s] for field [%s]", columnDefinition.getSearchType(),
                                    columnDefinition.getField()));
                    throw validDataException;
                }

                switch (searchType) {
                    case exact:
                        if (ObjectUtils.isEmpty(values.getFirst())) {
                            continue;
                        }
                        sqlParamMap.put(entry.getKey(), values.getFirst());
                        if (!where.isEmpty()) {
                            where.append(" AND ");
                        }
                        where.append(String.format(" %s=#{param.%s}", convertKeyToColumn(entry.getKey(), tableFieldInfoMap), entry.getKey()));
                        break;
                    case like:
                        if (ObjectUtils.isEmpty(values.getFirst())) {
                            continue;
                        }
                        sqlParamMap.put(entry.getKey(), "%" + values.getFirst() + "%");
                        if (!where.isEmpty()) {
                            where.append(" AND ");
                        }
                        where.append(String.format(" %s LIKE #{param.%s}", convertKeyToColumn(entry.getKey(), tableFieldInfoMap), entry.getKey()));
                        break;
                    case prefix:
                        if (ObjectUtils.isEmpty(values.getFirst())) {
                            continue;
                        }
                        sqlParamMap.put(entry.getKey(), values.getFirst() + "%");
                        if (!where.isEmpty()) {
                            where.append(" AND ");
                        }
                        where.append(String.format(" %s LIKE #{param.%s}", convertKeyToColumn(entry.getKey(), tableFieldInfoMap), entry.getKey()));
                        break;
                    case range:
                        if (values.get(0) != null && values.get(1) != null) {
                            sqlParamMap.put(entry.getKey() + "Min", values.get(0));
                            sqlParamMap.put(entry.getKey() + "Max", values.get(1));
                            if (!where.isEmpty()) {
                                where.append(" AND ");
                            }
                            where.append(String.format(" %s>=#{param.%s} AND %s<=#{param.%s}", entry.getKey(),
                                    entry.getKey() + "Min", convertKeyToColumn(entry.getKey(), tableFieldInfoMap), entry.getKey() + "Max"));
                        } else if (values.get(0) != null) {
                            sqlParamMap.put(entry.getKey() + "Min", values.getFirst());
                            if (!where.isEmpty()) {
                                where.append(" AND ");
                            }
                            where.append(String.format(" %s>=#{param.%s}", convertKeyToColumn(entry.getKey(), tableFieldInfoMap), entry.getKey() + "Min"));
                        } else if (values.get(1) != null) {
                            sqlParamMap.put(entry.getKey() + "Max", values.get(1));
                            if (!where.isEmpty()) {
                                where.append(" AND ");
                            }
                            where.append(String.format(" %s<=#{param.%s}", convertKeyToColumn(entry.getKey(), tableFieldInfoMap), entry.getKey() + "Max"));
                        } else {
                            continue;
                        }
                        break;
                    default:
                        break;
                }
            }
        }

        //拼接不带分页sql
        String sql = tableDefinition.getSqlStatement().replace("{", "{param.");
        String countSql, dataSql;

        //构建下拉列表查询条件
        Map<String, List> optionsFilter = request.getOptionsFilter();
        StringBuilder orCondition = new StringBuilder();
        if (MapUtils.isNotEmpty(optionsFilter)) {
            int[] ix = new int[1];
            Map<String, TableFieldInfo> finalTableFieldInfoMap = tableFieldInfoMap;
            optionsFilter.forEach((field, datas) -> {
                StringBuilder sb = new StringBuilder();
                sb.append(" ").append(convertKeyToColumn(field, finalTableFieldInfoMap)).append(" IN ").append(" ( ");
                for (int i = 0; i < datas.size(); i++) {
                    Object o = datas.get(i);
                    Object data;
                    if (o instanceof String) {
                        data = "'" + o + "'";
                    } else {
                        data = o;
                    }
                    if (i == 0) {
                        sb.append(data);
                    } else {
                        sb.append(" , ").append(data);
                    }
                }
                sb.append(" ) ");
                if (ix[0] == 0) {
                    orCondition.append(sb);
                } else {
                    ix[0]++;
                    orCondition.append(" AND ").append(sb);
                }
            });
        }
        if (!orCondition.isEmpty()) {
            if (where.isEmpty()) {
                where.append(orCondition);
            } else {
                where.append(" AND ").append(orCondition);
            }
        }

        //添加动态sql add by zqw 2021-02-22
        if (StringUtils.isNotEmpty(dynamicSql)) {
            if (where.isEmpty()) {
                where.append(dynamicSql);
            } else {
                where.append(" AND ").append(dynamicSql);
            }
        }
        return new WhereResult(where, sqlParamMap, sql);
    }

    private record WhereResult(StringBuilder where, Map<String, Object> sqlParamMap, String sql) {
    }

    private static <T> Class<T> getClazzByTableIdentity(String tableIdentity) throws ValidDataException {
        List<TableInfo> tableInfos = TableInfoHelper.getTableInfos();
        Class<T> clazz = (Class<T>) tableInfos.stream().filter(tableInfo -> StringUtils.equalsIgnoreCase(tableInfo.getTableName(), tableIdentity))
                .findFirst()
                .map(TableInfo::getEntityType)
                .orElseThrow(() -> new ValidDataException(String.format("[%s]的表格定义不存在！", tableIdentity)));
        return clazz;
    }

}
