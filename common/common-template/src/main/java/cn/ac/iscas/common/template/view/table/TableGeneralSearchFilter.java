package cn.ac.iscas.common.template.view.table;

import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * 没有用的类，后续会删除
 *
 * @author zhuquanwen
 * @date 2017/12/27 16:11
 **/
@SuppressWarnings("rawtypes")
@Data
@ToString(callSuper = true)
@Deprecated
public class TableGeneralSearchFilter implements Serializable {
    protected Map<String, List> searchFilter;

    public static TableGeneralSearchFilterBuilder builder() {
        return new TableGeneralSearchFilterBuilder();
    }

    public static class TableGeneralSearchFilterBuilder {
        TableGeneralSearchFilter tgsf = new TableGeneralSearchFilter();

        public TableGeneralSearchFilterBuilder setSearchFilter(Map<String, List> searchFilter) {
            tgsf.searchFilter = searchFilter;
            return this;
        }
        public TableGeneralSearchFilter build() {
            return tgsf;
        }

    }

}
