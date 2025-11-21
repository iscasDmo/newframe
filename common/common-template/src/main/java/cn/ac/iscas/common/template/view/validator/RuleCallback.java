package cn.ac.iscas.common.template.view.validator;


import cn.ac.iscas.common.template.view.table.TableField;

/**
 *
 * @author zhuquanwen
 * @date 2018/9/6 18:57
 * 
 */
@FunctionalInterface
public interface RuleCallback {
    /**
     * 校验
     * @date 2022/4/21
     * @param obj obj
     * @param tableField 列
     * @return boolean
     */
    boolean validate(Object obj, TableField tableField);
}
