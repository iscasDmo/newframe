package cn.ac.iscas.common.template.view.table;

import cn.ac.iscas.common.template.common.ResponseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.io.Serializable;
import java.util.List;

/**
 * 下拉列表返回结构
 * @author zhuquanwen
 * @date 2023/6/9 13:41
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ComboboxResponse<T> extends ResponseEntity<List<ComboboxData<T>>> implements Serializable {

    @Override
    public ComboboxResponse<T> setValue(List<ComboboxData<T>> value) {
        this.value = value;
        return this;
    }

    public static <T> ComboboxResponse<T> ok(List<ComboboxData<T>> comboboxDatas) {
        return new ComboboxResponse<T>().setValue(comboboxDatas);
    }

    @Override
    public List<ComboboxData<T>> getValue() {
        return value;
    }

}
