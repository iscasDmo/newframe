package cn.ac.iscas.common.template.view.chart.base;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2018/9/11 16:48
 * 
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Deprecated
public class Legend {
    private List<String> data = new ArrayList<>();

}
