package cn.ac.iscas.common.template.view.table;

import lombok.Data;
import lombok.ToString;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 表格按钮定义
 *
 * @author zhuquanwen
 * @date 2019/4/3 9:19
 * 
 */
@Data
@ToString(callSuper = true)
public class ButtonSetting {

    /**
     * 对应列名
     * */
    protected String field = "default";

    /**
     * 列对应的一串映射
     * */
    protected Map<Object, List<ButtonMapping>> mapping = new LinkedHashMap<>();


    public static ButtonSettingBuilder builder() {
        return new ButtonSettingBuilder();
    }

    public static class ButtonSettingBuilder {
        private ButtonSetting bs = new ButtonSetting();

        public ButtonSettingBuilder setField(String field) {
            bs.setField(field);
            return this;
        }

        public ButtonSettingBuilder setMapping(Map<Object, List<ButtonMapping>> mapping) {
            bs.setMapping(mapping);
            return this;
        }

        public ButtonSetting build() {
            return bs;
        }

    }

}
