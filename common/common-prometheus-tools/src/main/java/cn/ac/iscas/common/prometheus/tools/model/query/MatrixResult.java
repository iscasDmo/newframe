package cn.ac.iscas.common.prometheus.tools.model.query;

import lombok.Data;

import java.util.List;

/**
 * matrix结果
 *
 * @author zhuquanwen

 * @date 2023/3/30 16:55
 */
@Data
public class MatrixResult extends Result {
    /**
     * values
     */
    private List<Value> values;
}
