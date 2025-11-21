package cn.ac.iscas.common.template.view.chart.map;

import cn.ac.iscas.common.template.view.chart.base.ChartTitle;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author zhuquanwen
 * @date 2018/9/10 13:48
 * 
 */
@Getter
@Setter
@Deprecated
public class MapResponseData implements Serializable {
    protected ChartTitle title = new ChartTitle();
    protected List<MapSeries> series = new ArrayList<>();
    protected VisualMap visualMap = new VisualMap();

}
