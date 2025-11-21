package cn.ac.iscas.common.template.view.table;

import cn.ac.iscas.common.template.common.ResponseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * @author zhuquanwen
 * @date 2017/12/25 17:03
 **/


@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Accessors(chain = true)
public class TableHeaderResponse extends ResponseEntity<TableHeaderResponseData> implements Serializable {

    @Override
    public TableHeaderResponse setValue(TableHeaderResponseData value) {
        this.value = value;
        return this;
    }

    public static TableHeaderResponse ok(TableHeaderResponseData data) {
        return new TableHeaderResponse().setValue(data);
    }

    public static TableHeaderResponse ok(List<TableField> cols, TableSetting setting) {
        return new TableHeaderResponse().setValue(TableHeaderResponseData.wrapper(cols, setting));
    }

}
