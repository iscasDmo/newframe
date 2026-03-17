package cn.ac.iscas.common.k8s.tools.model;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 *
 * @author zhuquanwen

 * @date 2019/12/9 15:20

 */
@Data
@Accessors(chain = true)
public class KcResource {
    /**
     * cpu最小 M
     * */
    private Integer cpuMin;

    /**
     * cpu最大
     * */
    private Integer cpuMax;

    /**
     * 内存最小 M
     * */
    private Integer memoryMin;

    /**
     * 内存最大 M
     * */
    private Integer memoryMax;

}
