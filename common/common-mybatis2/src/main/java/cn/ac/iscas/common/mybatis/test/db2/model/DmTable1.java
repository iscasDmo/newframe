package cn.ac.iscas.common.mybatis.test.db2.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/24 13:19
 */
@Data
@TableName("DM_TABLE1")
public class DmTable1 {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private String name;
}
