package cn.ac.iscas.common.template.view.chart.map;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 *
 * @author zhuquanwen
 * @date 2018/9/10 13:58
 * 
 */
@Getter
@Setter
@Deprecated
public class MapSeriesData implements Serializable {
    protected String name;
    protected String value;

}
