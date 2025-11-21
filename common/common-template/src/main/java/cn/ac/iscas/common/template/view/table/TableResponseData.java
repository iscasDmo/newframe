package cn.ac.iscas.common.template.view.table;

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
 * @date 2017/12/25 16:54
 **/
@Data
@ToString(callSuper = true)
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class TableResponseData<T> implements Serializable {

    @Schema(title = "总条数")
    protected Long rows = 0L;

    @Schema(title = "表格数据")
    private List<T> data;

    public static <T> TableResponseData<T> wrapper(Long rows, List<T> data) {
        return new TableResponseData<T>().setData(data).setRows(rows);
    }

    public static <T> TableResponseDataBuilder<T> builder() {
        return new TableResponseDataBuilder<>();
    }

    public static class TableResponseDataBuilder<T> {
        private TableResponseData<T> trd = new TableResponseData<>();

        public TableResponseDataBuilder<T> setRows(Long rows) {
            trd.rows = rows;
            return this;
        }

        public TableResponseDataBuilder<T> setData(List<T> data) {
            trd.data = data;
            return this;
        }

        public TableResponseData<T> build() {
            return trd;
        }
    }

}
