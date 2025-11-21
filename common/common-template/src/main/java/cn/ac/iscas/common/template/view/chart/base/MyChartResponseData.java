package cn.ac.iscas.common.template.view.chart.base;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author zhuquanwen
 * @date 2018/9/11 20:00
 * 
 */
@Getter
@Setter
@Deprecated
public class MyChartResponseData implements Serializable {
    protected ChartTitle title = new ChartTitle();
    protected List<ChartAxis> xAxis = new ArrayList<>();
    protected List<ChartAxis> yAxis = new ArrayList<>();
    protected List<ChartSeries> series = new ArrayList<>();

    protected Legend legend = new Legend();
    protected Object others;


}
