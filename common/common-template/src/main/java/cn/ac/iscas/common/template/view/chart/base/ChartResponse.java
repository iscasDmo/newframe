package cn.ac.iscas.common.template.view.chart.base;

import cn.ac.iscas.common.template.common.ResponseEntity;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * @author zhuquanwen
 * @date 2018/4/11 11:31
 **/
@Getter
@Setter
@Deprecated
public class ChartResponse extends ResponseEntity<ChartResponseData> implements Serializable {
    protected Object other;

}
