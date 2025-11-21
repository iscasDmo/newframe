package cn.ac.iscas.common.template.view.v2;

import lombok.Data;
import lombok.ToString;

import java.io.Serializable;

/**
 * @author zhuquanwen
 * @date 2019/3/12 8:53
 * 
 */
@Data
@ToString(callSuper = true)
public class ChartResponseData implements Serializable {
    protected DataSet dataset;
}
