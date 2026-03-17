package cn.ac.iscas.common.mybatis.model;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 *
 * @author zhuquanwen

 * @date 2021/5/30 9:51
 
 */
@Data
@Accessors(chain = true)
public class Table {
    protected String name;
    protected String comment;

}
