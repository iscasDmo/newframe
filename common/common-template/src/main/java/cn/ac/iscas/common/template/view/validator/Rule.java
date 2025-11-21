package cn.ac.iscas.common.template.view.validator;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Map;

/**
 * @author zhuquanwen
 * @date 2018/1/23 10:22
 **/
@Data
@ToString(callSuper = true)
@Accessors(chain = true)
public class Rule implements Serializable {

    @Schema(title = "是否必填", description = "默认false")
    protected boolean required;

    @Schema(title = "正则表达式")
    protected String reg;

    @Schema(title = "长度", description = "key 可以为 min 或max")
    protected Map<String, Integer> length;

    @Schema(title = "是否要校验重复值", description = "默认false")
    protected boolean distinct = false;

    @Schema(title = "是否包含最大值", description = "默认false")
    protected boolean containsHigh = false;

    @Schema(title = "是否包含最小值", description = "默认false")
    protected boolean containsLow = false;

    @Schema(title = "最大值")
    protected Object highVal;

    @Schema(title = "最小值")
    protected Object lowVal;

    @Schema(title = "取值必须是其中一种")
    protected String[] mustIn;

    @Schema(title = "取值必须不是其中一种")
    protected String[] mustNotIn;

    @Schema(title = "错误提示信息")
    @Deprecated
    protected String desc = null;

    public static RuleBuilder builder() {
        return new RuleBuilder();
    }

    public static class RuleBuilder {
        private Rule rule = new Rule();

        public RuleBuilder setRequired(boolean required) {
            rule.required = required;
            return this;
        }

        public RuleBuilder setReg(String reg) {
            rule.reg = reg;
            return this;
        }

        public RuleBuilder setLength(Map<String, Integer> length) {
            rule.length = length;
            return this;
        }

        public RuleBuilder setDistinct(boolean distinct) {
            rule.distinct = distinct;
            return this;
        }

        public RuleBuilder setContainsHigh(boolean containsHigh) {
            rule.containsHigh = containsHigh;
            return this;
        }

        public RuleBuilder setContainsLow(boolean containsLow) {
            rule.containsLow = containsLow;
            return this;
        }

        public RuleBuilder setHighVal(Object highVal) {
            rule.highVal = highVal;
            return this;
        }

        public RuleBuilder setLowVal(Object lowVal) {
            rule.lowVal = lowVal;
            return this;
        }

        public RuleBuilder setMustIn(String[] mustIn) {
            rule.mustIn = mustIn;
            return this;
        }

        public RuleBuilder setMustNotIn(String[] mustNotIn) {
            rule.mustNotIn = mustNotIn;
            return this;
        }

        public RuleBuilder setDesc(String desc) {
            rule.desc = desc;
            return this;
        }

        public Rule build() {
            return rule;
        }
    }

}
