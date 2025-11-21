package cn.ac.iscas.common.template.view.chart.stackbar;

import cn.ac.iscas.common.template.common.ResponseEntity;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 *
 * @author zhuquanwen
 * @date 2018/9/10 13:44
 */
@Getter
@Setter
@Deprecated
public class StackBarResponse extends ResponseEntity<StackBarResponseData> implements Serializable {
    protected Object other;

}
