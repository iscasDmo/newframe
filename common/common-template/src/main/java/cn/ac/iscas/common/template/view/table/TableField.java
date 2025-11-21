package cn.ac.iscas.common.template.view.table;

import cn.ac.iscas.common.template.view.validator.Rule;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * @author zhuquanwen
 * @date 2017/12/25 17:07
 **/
@SuppressWarnings("rawtypes")
@Data
@ToString(callSuper = true)
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class TableField implements Serializable {

    @Schema(title = "表字段名称")
    protected String field;

    @Schema(title = "表字段显示名称")
    protected String header;

    @Schema(title = "是否可编辑", description = "默认不可编辑")
    protected boolean editable = true;

    @Schema(title = "是否支持排序", description = "默认不支持")
    protected boolean sortable = false;

    @Schema(title = "列的类型", description = "默认不支持")
    protected TableFieldType type = TableFieldType.text;

    @Schema(title = "下拉列表", description = "如果是下拉列表,返回的下拉列表信息")
    protected List<ComboboxData> option;

    @Schema(title = "是否可查询", description = "默认不支持")
    protected boolean search = false;

    @Schema(title = "查询方式", description = "默认不支持")
    protected TableSearchType searchType = TableSearchType.exact;

    /**
     * 是不是link
     * 弃用，未来版本删除
     */
    @Deprecated
    protected boolean link = false;

    @Schema(title = "是否可新增", description = "默认可新增")
    protected boolean addable = true;

    @Schema(title = "是否隐藏", description = "默认不隐藏")
    protected boolean hidden = false;

    /**
     * 嵌套类型，super 名
     * 弃用，未来版本删除
     */
    @Deprecated
    protected String parent;

    @Schema(title = "校验规则")
    protected Rule rule;

    /**
     * 搜索方式
     * 弃用，未来版本删除
     */
    @Deprecated
    protected String searchWay;

    @Schema(title = "获取下拉列表的URL", description = "如果是下拉列表,下拉列表的URL")
    protected String selectUrl;

    public static TableFieldBuilder builder() {
        return new TableFieldBuilder();
    }

    public static class TableFieldBuilder {
        private TableField tf = new TableField();

        public TableFieldBuilder setField(String field) {
            tf.field = field;
            return this;
        }

        public TableFieldBuilder setHeader(String header) {
            tf.header = header;
            return this;
        }

        public TableFieldBuilder setEditable(boolean editable) {
            tf.editable = editable;
            return this;
        }

        public TableFieldBuilder setSortable(boolean sortable) {
            tf.sortable = sortable;
            return this;
        }

        public TableFieldBuilder setType(TableFieldType type) {
            tf.type = type;
            return this;
        }

        public TableFieldBuilder setOption(List<ComboboxData> option) {
            tf.option = option;
            return this;
        }

        public TableFieldBuilder setSearch(boolean search) {
            tf.search = search;
            return this;
        }

        public TableFieldBuilder setSearchType(TableSearchType searchType) {
            tf.searchType = searchType;
            return this;
        }

        public TableFieldBuilder setAddable(boolean addable) {
            tf.addable = addable;
            return this;
        }

        public TableFieldBuilder setHidden(boolean hidden) {
            tf.hidden = hidden;
            return this;
        }

        public TableFieldBuilder setRule(Rule rule) {
            tf.rule = rule;
            return this;
        }

        public TableFieldBuilder setSelectUrl(String selectUrl) {
            tf.selectUrl = selectUrl;
            return this;
        }

        public TableField build() {
            return tf;
        }

    }

}
