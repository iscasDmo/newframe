package cn.ac.iscas.common.mybatis.model.mysql;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author zhuquanwen

 * @date 2021/5/30 16:13

 */
@Data
@Accessors(chain = true)
public class MysqlRelation {
    private String constrainName;
    private String childTableName;
    private String mainTableName;
    private List<String> childCols = new ArrayList<>();
    private List<String> mainCols = new ArrayList<>();
}
