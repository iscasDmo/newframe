package cn.ac.iscas.common.k8s.tools.model.env;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 值类型的环境变量
 *
 * @author zhuquanwen

 * @date 2021/10/13 15:06

 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcEnvKvV extends KcEnvKv{
    /**值*/
    private String value;
}
