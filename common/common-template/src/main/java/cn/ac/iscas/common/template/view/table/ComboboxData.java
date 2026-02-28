package cn.ac.iscas.common.template.view.table;



import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author zhuquanwen
 * @date 2017/12/28 10:19
 **/
@SuppressWarnings({"rawtypes", "unused"})
@Data
@EqualsAndHashCode(callSuper = false)
@ToString(callSuper = true)
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class ComboboxData<T> implements Serializable {
    @Schema(title = "label", description = "下拉列表展示的字段")
    protected String label;

    @Schema(title = "value", description = "下拉列表的值")
    protected Object value;

    /** data*/
    protected T data;

    protected List<ComboboxData<T>> children;

    public static ComboboxDataBuilder builder() {
        return new ComboboxDataBuilder();
    }

    public static <T> ComboboxDataBuilder<T> builder(Class<T> clazz) {
        return new ComboboxDataBuilder<>();
    }

    public static class ComboboxDataBuilder<T> {
        private ComboboxData<T> cd = new ComboboxData<>();

        public ComboboxDataBuilder<T> setLabel(String label) {
            cd.label = label;
            return this;
        }

        public ComboboxDataBuilder<T> setValue(Object value) {
            cd.value = value;
            return this;
        }

        public ComboboxDataBuilder<T> setData(T data) {
            cd.data = data;
            return this;
        }

        public ComboboxDataBuilder<T> setChildren(List<ComboboxData<T>> children) {
            cd.children = children;
            return this;
        }

        public ComboboxData<T> build() {
            return cd;
        }

    }


    /**
     * 通过字符串数组生成通用得下拉列表
     * */
    public static List<ComboboxData<Void>> commonCombobox(String[] args) {
        List<ComboboxData<Void>> comboboxDatas = new ArrayList<>();
        for (String protocol : args) {
            ComboboxData<Void> comboboxData = new ComboboxData<>();
            comboboxData.setLabel(protocol);
            comboboxData.setValue(protocol);
            comboboxDatas.add(comboboxData);
        }
        return comboboxDatas;
    }

    /**
     * 生成ComboboxData
     * @date 2024/3/6
     * @param label 显示的值
     * @param value 唯一标识
     * @param data 附带的数据
     * @param children 子节点值，适用于树形下拉列表
     * @return cn.ac.iscas.template.view.table.ComboboxData<T>
     */
    public static <T> ComboboxData<T> wrapper(String label, Object value, T data,
            List<ComboboxData<T>> children) {
        return new ComboboxData<T>().setData(data).setLabel(label)
                .setValue(value).setChildren(children);
    }

    /**
     * 生成ComboboxData
     * @date 2024/3/6
     * @param label 显示的值
     * @param value 唯一标识
     * @param data 附带的数据
     * @return cn.ac.iscas.template.view.table.ComboboxData<T>
     */
    public static <T> ComboboxData<T> wrapper(String label, Object value, T data) {
        return wrapper(label, value, data, null);
    }

    /**
     * 生成ComboboxData
     * @date 2024/3/6
     * @param label 显示的值
     * @param value 唯一标识
     * @return cn.ac.iscas.template.view.table.ComboboxData<T>
     */
    public static <T> ComboboxData<T> wrapper(String label, Object value) {
        return wrapper(label, value, null);
    }

}
