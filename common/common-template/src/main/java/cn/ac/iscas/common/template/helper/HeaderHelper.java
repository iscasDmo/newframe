package cn.ac.iscas.common.template.helper;

import cn.ac.iscas.common.template.annotation.table.TbField;
import cn.ac.iscas.common.template.annotation.table.TbFieldRule;
import cn.ac.iscas.common.template.annotation.table.TbSetting;
import cn.ac.iscas.common.template.exception.Exceptions;
import cn.ac.iscas.common.template.exception.HeaderException;
import cn.ac.iscas.common.template.view.table.*;
import cn.ac.iscas.common.template.view.validator.Rule;
import com.alibaba.fastjson2.JSON;
import io.swagger.v3.oas.annotations.media.Schema;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.*;

/**
 * @author zhuquanwen
 * @date 2020/8/24 21:50
 *
 */
@SuppressWarnings("rawtypes")
public class HeaderHelper {
    private HeaderHelper() {
    }

    /**
     * 将实体转为表头
     */
    public static TableHeaderResponseData convertToHeader(Class clazz) throws HeaderException {
        TableHeaderResponseData headerData = new TableHeaderResponseData();
        //构建tableSetting
        tableSettingHandle(clazz, headerData);

        //构建TableField
        List<String> primaryKeyFields = tableFieldsHandle(clazz, headerData);
        if (!primaryKeyFields.isEmpty()) {
            headerData.getSetting().setPrimaryKey(String.join(",", primaryKeyFields));
        }

        //处理回调，为表头添加个性化处理
        callbackHandle(clazz, headerData);
        return headerData;
    }

    private static List<String> tableFieldsHandle(Class clazz, TableHeaderResponseData headerData) {
        List<TableField> cols = new ArrayList<>();
//        Field[] declaredFields = clazz.getDeclaredFields();
        Field[] declaredFields = ReflectHelper.getFieldsDirectly(clazz);
        Map<String, Integer> sequenceMap = new HashMap<>();
        List<String> primaryKeyFields = new ArrayList<>();
        for (Field declaredField : declaredFields) {
            if (declaredField.isAnnotationPresent(TbField.class)) {
                TbField tbField = declaredField.getAnnotation(TbField.class);
                if (tbField != null) {
                    // 获取fieldName
                    String fieldName = !"".equals(tbField.field()) ? tbField.field() : declaredField.getName();

                    String header = tbField.header();
                    if ("".equals(header)) {
                        // 尝试从@Schema中获取title
                        String title = "";
                        if (declaredField.isAnnotationPresent(Schema.class)) {
                            Schema annotation = declaredField.getAnnotation(Schema.class);
                            title = annotation.title();
                            if ("".equals(title)) {
                                title = annotation.description();
                            }
                        }
                        if ("".equals(title)) {
                            // 如果没有@Schema或其title为空，设置header 为fieldName
                            header = fieldName;
                        } else {
                            header = title;
                        }
                    }

                    TableField tableField = new TableField();
                    List<ComboboxData<Void>> comboboxDatas = new ArrayList<>();
                    if (tbField.option() != null && !tbField.option().isBlank()) {
                        Map<Object, String> map = JSON.parseObject(tbField.option(), Map.class);
                        map.forEach((key, value) -> comboboxDatas.add(ComboboxData.builder(Void.class)
                                .setLabel(value)
                                .setValue(key).build()));
                    }
                    tableField.setField(fieldName)
                            .setHeader(header)
                            .setEditable(tbField.editable())
                            .setSortable(tbField.sortable())
                            .setAddable(tbField.addable())
                            .setType(tbField.type())
                            .setSearch(tbField.search())
                            .setSearchType(tbField.searchType())
                            .setHidden(tbField.hidden())
                            .setOption(new ArrayList<>(comboboxDatas))
                            .setSearchWay(Objects.equals("", tbField.searchWay()) ? null : tbField.searchWay())
                            .setSelectUrl(Objects.equals("", tbField.selectUrl()) ? null : tbField.selectUrl());
                    sequenceMap.put(fieldName, tbField.sequence());
                    if (tbField.primaryKey()) {
                        primaryKeyFields.add(fieldName);
                    }

                    //构建校验规则
                    TbFieldRule tableFieldRule = tbField.rule();
                    if (tableFieldRule.enabled()) {
//                    String desc = tableFieldRule.desc();
//                    if (!Objects.equals("", desc)) {
                        Rule rule = new Rule();
                        rule.setRequired(tableFieldRule.required())
                                .setDesc(tableFieldRule.desc())
                                .setReg("".equals(tableFieldRule.reg()) ? null : tableFieldRule.reg())
                                .setDistinct(tableFieldRule.distinct())
                                .setContainsHigh(tableFieldRule.containsHigh())
                                .setContainsLow(tableFieldRule.containsLow())
                                .setHighVal("".equals(tableFieldRule.highValue()) ? null : tableFieldRule.highValue())
                                .setLowVal("".equals(tableFieldRule.lowValue()) ? null : tableFieldRule.lowValue())
                                .setMustIn(tableFieldRule.mustIn())
                                .setMustNotIn(tableFieldRule.mustNotIn());
                        Map<String, Integer> length = null;
                        int max = tableFieldRule.maxLength();
                        int min = tableFieldRule.minLength();
                        if (max != -1) {
                            length = new HashMap<>(2);
                            length.put("max", max);
                        }
                        if (min != -1) {
                            if (length == null) {
                                length = new HashMap<>(2);
                            }
                            length.put("min", min);
                        }
                        rule.setLength(length);
                        tableField.setRule(rule);
//                    }
                    }
                    cols.add(tableField);
                }
            }
        }

        // 排序
        cols.sort(Comparator.comparingInt(value -> sequenceMap.get(value.getField())));

        headerData.setCols(cols);
        return primaryKeyFields;
    }

    @SuppressWarnings("unchecked")
    private static void tableSettingHandle(Class clazz, TableHeaderResponseData headerData) throws HeaderException {
        TbSetting tbs = (TbSetting) clazz.getAnnotation(TbSetting.class);
        if (tbs == null) {
            throw Exceptions.formatHeaderException("生成表头失败,类：[{}]缺少@TbSetting注解", clazz.getSimpleName());
        }
        TableSetting tableSetting = new TableSetting();
        tableSetting.setTitle(Objects.equals("", tbs.title()) ? null : tbs.title())
                .setCellEditable(tbs.cellEditable())
                .setCheckbox(tbs.checkbox())
                .setViewType(tbs.viewType());
        headerData.setSetting(tableSetting);
    }

    @SuppressWarnings("unchecked")
    private static void callbackHandle(Class clazz, TableHeaderResponseData headerData) throws HeaderException {
        //回调
        try {
            if (BaseTb.class.isAssignableFrom(clazz)) {
                Object o = clazz.getDeclaredConstructor().newInstance();
                BaseTb baseTb = (BaseTb) o;
                baseTb.headerCallback(headerData);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException |
                 NoSuchMethodException e) {
            throw Exceptions.formatHeaderException(e, "生成表头失败,获取类:[{}]的无参构造器失败", clazz.getSimpleName());
        }
    }
}
