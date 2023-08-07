package com.iscas.templet.view.table;

import com.iscas.templet.view.validator.Rule;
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
}
