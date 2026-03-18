package cn.ac.iscas.common.template.view.chart.base;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author zhuquanwen
 * @date 2018/4/11 11:33
 **/
@Getter
@Setter
@Deprecated(forRemoval = true)
public class ChartResponseData implements Serializable {
    protected ChartTitle title = new ChartTitle();
    protected ChartAxis xAxis = new ChartAxis();
    protected ChartAxis yAxis = new ChartAxis();
    private List<ChartSeries> series = new ArrayList<>();

    private Legend legend = new Legend();
    private Object others;

}
