package cn.ac.iscas.common.template.view.chart.map;

import cn.ac.iscas.common.template.common.ResponseEntity;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 *
 * @author zhuquanwen
 * @date 2018/9/10 14:08
 * 
 */
@Getter
@Setter
@Deprecated
public class MapResponse extends ResponseEntity<MapResponseData> implements Serializable {
    protected Object other ;

}
