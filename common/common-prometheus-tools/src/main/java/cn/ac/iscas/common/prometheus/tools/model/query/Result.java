package cn.ac.iscas.common.prometheus.tools.model.query;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author zhuquanwen

 * @date 2023/3/30 16:42
 */
@Data
public class Result implements Serializable {

    /**
     * metric
     * */
    private List<Metric> metric;
}
