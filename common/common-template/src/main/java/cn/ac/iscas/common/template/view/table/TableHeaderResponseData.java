package cn.ac.iscas.common.template.view.table;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.util.List;

/**
 * @author zhuquanwen
 * @date 2017/12/25 17:04
 **/
@Data
@ToString(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class TableHeaderResponseData implements Serializable {

    @Schema(title = "表头列信息")
    protected List<TableField> cols;

    @Schema(title = "表的一些设置信息")
    protected TableSetting setting;

    public List<TableField> getCols() {
        return cols;
    }

    public static TableHeaderResponseData wrapper(List<TableField> cols, TableSetting setting) {
        TableHeaderResponseData tableHeaderResponseData = new TableHeaderResponseData();
        tableHeaderResponseData.setSetting(setting);
        tableHeaderResponseData.setCols(cols);
        return tableHeaderResponseData;
    }

    public static TableHeaderResponseDataBuilder builder() {
        return new TableHeaderResponseDataBuilder();
    }

    public static class TableHeaderResponseDataBuilder {
        private TableHeaderResponseData thrd = new TableHeaderResponseData();

        public TableHeaderResponseDataBuilder setCols(List<TableField> cols) {
            thrd.cols = cols;
            return this;
        }

        public TableHeaderResponseDataBuilder setSetting(TableSetting setting) {
            thrd.setting = setting;
            return this;
        }

        public TableHeaderResponseData build() {
            return thrd;
        }

    }

}
