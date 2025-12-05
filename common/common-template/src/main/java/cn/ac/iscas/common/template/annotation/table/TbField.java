package cn.ac.iscas.common.template.annotation.table;


import cn.ac.iscas.common.template.view.table.TableFieldType;
import cn.ac.iscas.common.template.view.table.TableSearchType;

import java.lang.annotation.*;

/**
 *
 * @author zhuquanwen
 * @date 2020/8/20 21:26
 *
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Documented
public @interface TbField {

    /**表字段名称,如果不指定使用当前的字段名称*/
    String field() default "";

    /**表字段显示名称,如果不指定使用field的*/
    String header() default "";

    /**是否可编辑，默认不可编辑*/
    boolean editable() default true;

    /**此列是否支持排序，默认不支持*/
    boolean sortable() default false;

    /**是不是可以新增*/
    boolean addable() default true;

    /**此列的类型*/
    TableFieldType type() default TableFieldType.text;

    /**是否查询*/
    boolean search() default false;

    /**查询方式*/
    TableSearchType searchType() default TableSearchType.exact;

    /**是不是隐藏*/
    boolean hidden() default false;

    /**搜索方式*/
    String searchWay() default "";

    /**如果是下拉列表,返回的下拉列表信息,当前类的静态属性的名称*/
    String option() default "";

    /**如果是下拉列表,options为null,可以指定一个URL获取*/
    String selectUrl() default "";

    /**引用的表*/
    String refTable() default "";

    /**生成value的列名*/
    String refValueColumn() default "";

    /**生成label的列名*/
    String refLabelColumn() default "";

    /**排序*/
    int sequence() default 0;

    /**
     * 是否是主键
     * */
    boolean primaryKey() default false;

    /**
     * 校验规则
     * */
    TbFieldRule rule() default @TbFieldRule(enabled = false);

}
