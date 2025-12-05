package cn.ac.iscas.common.template.view.table;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * @author zhuquanwen
 * @date 2017/12/25 16:40
 **/
@SuppressWarnings({"rawtypes", "unused", "unchecked"})
@Data
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class TableSearchRequest implements Serializable {

    @Schema(title = "页码", description = "默认为1")
    protected Integer pageNumber = 1;

    @Schema(title = "每页显示的条数", description = "默认为Integer的最大值")
    protected Integer pageSize = 10;

    @Schema(title = "排序的列")
    protected String sortField;

    @Schema(title = "排序方式", description = "asc、desc，默认asc")
    protected TableSortType sortOrder = TableSortType.asc;
    /**
     * 查询条件(扩展用)
     */
    @JsonDeserialize(using = RequestFilterDeserializer.class)
    protected Map<String, List> filter;
    /**
     * 查询方式，为了与原有方式兼容，扩展一个查询方式
     * 废弃，未来版本会删除
     */
    @Deprecated
    protected Map<String, TableSearchType> searchType;

    /**
     * 下拉列表查询条件
     * 废弃，未来版本会删除
     */
    @Deprecated
    protected Map<String, List> optionsFilter;

    public static TableSearchRequestBuilder builder() {
        return new TableSearchRequestBuilder();
    }

    public static class TableSearchRequestBuilder {
        private TableSearchRequest request = new TableSearchRequest();

        public TableSearchRequestBuilder setPageNumber(Integer pageNumber) {
            request.pageNumber = pageNumber;
            return this;
        }

        public TableSearchRequestBuilder setPageSize(Integer pageSize) {
            request.pageSize = pageSize;
            return this;
        }

        public TableSearchRequestBuilder setSortField(String sortField) {
            request.sortField = sortField;
            return this;
        }

        public TableSearchRequestBuilder setSortOrder(TableSortType sortType) {
            request.sortOrder = sortType;
            return this;
        }

        public TableSearchRequestBuilder setFilter(Map<String, List> filter) {
            request.filter = filter;
            return this;
        }

        public TableSearchRequest build() {
            return request;
        }

    }


    /**
     * 通过查询的key获取查询的值
     */
    public Object[] getSearchValByKey(String key) {
        if (filter != null) {
            Map filterMap = (Map) filter;
            List<Object> searchVals = (List<Object>) filterMap.get(key);
            if (searchVals != null && searchVals.size() >= 1) {
                Object[] result;
                if (searchVals.size() == 1) {
                    result = new Object[1];
                    result[0] = searchVals.get(0);
                } else {
                    result = new Object[2];
                    result[0] = searchVals.get(0);
                    result[1] = searchVals.get(1);
                }
                return result;
            }
        }
        return null;
    }


}
