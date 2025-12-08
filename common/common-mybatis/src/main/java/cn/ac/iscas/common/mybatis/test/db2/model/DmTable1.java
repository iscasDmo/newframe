package cn.ac.iscas.common.mybatis.test.db2.model;

import cn.ac.iscas.common.template.annotation.table.TbField;
import cn.ac.iscas.common.template.annotation.table.TbSetting;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/24 13:19
 */
@Data
@TableName("DM_TABLE1")
@TbSetting(title = "dm测试表1")
public class DmTable1 implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    @TbField
    private Integer id;

    @TbField(field = "名字")
    private String name;
}
