package cn.ac.iscas.common.template.view.chart.stackbar;

import cn.ac.iscas.common.template.view.chart.base.ChartTitle;
import cn.ac.iscas.common.template.view.chart.base.Legend;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author zhuquanwen
 * @date 2018/9/10 11:32
 * 
 */
@SuppressWarnings("rawtypes")
@Getter
@Setter
@Deprecated
public class StackBarResponseData implements Serializable {
    protected StackBarAngleAxis angleAxis;
    protected List<StackBarSeries> series = new ArrayList<>();
    protected ChartTitle title = new ChartTitle();
    protected Legend legend = new Legend();
    protected Object others;

}
