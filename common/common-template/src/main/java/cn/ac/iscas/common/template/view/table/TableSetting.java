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
 * @date 2017/12/25 17:10
 **/
@Data
@ToString(callSuper = true)
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class TableSetting implements Serializable {


    @Schema(title = "是否生成复选框")
    protected Boolean checkbox = false;

    /**
     * 表前说明
     * 用不到，会在未来版本删除
     */
    @Deprecated
    protected String frontInfo;

    /**
     * 表后说明
     * 用不到，在未来版本删除
     */
    @Deprecated
    protected String backInfo;

    @Schema(title = "标题")
    protected String title;

    @Schema(title = "显示方式", description = "多选，单选")
    protected TableViewType viewType = TableViewType.multi;

    @Schema(title = "单元格内可不可编辑", description = "默认false")
    protected boolean cellEditable = false;

    /**
     * 数据列自生成列说明
     * 废弃，未来版本删除
     */
    @Deprecated
    protected List<ButtonSetting> buttonSetting;


    /**
     * 主键列
     * */
    protected String primaryKey;

    public static TableSettingBuilder builder() {
        return new TableSettingBuilder();
    }

    public static class TableSettingBuilder {
        private TableSetting setting = new TableSetting();

        public TableSettingBuilder setCheckbox(Boolean checkbox) {
            setting.checkbox = checkbox;
            return this;
        }

        public TableSettingBuilder setTitle(String title) {
            setting.title = title;
            return this;
        }

        public TableSettingBuilder setViewType(TableViewType viewType) {
            setting.viewType = viewType;
            return this;
        }

        public TableSettingBuilder setCellEditable(boolean cellEditable) {
            setting.cellEditable = cellEditable;
            return this;
        }

        public TableSetting build() {
            return setting;
        }
    }

}
