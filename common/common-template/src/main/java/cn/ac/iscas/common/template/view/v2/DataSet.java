package cn.ac.iscas.common.template.view.v2;

import lombok.Data;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * @author zhuquanwen
 * @date 2019/3/12 8:54
 */
@Data
@ToString(callSuper = true)
public class DataSet {
    /**
     * 数据
     */
    protected List<List<?>> source = new ArrayList<>();
}
