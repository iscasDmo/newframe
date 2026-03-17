
package cn.ac.iscas.common.k8s.tools.model.env;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 键值对-configmap类型的环境变量
 *
 * @author zhuquanwen

 * @date 2021/10/13 15:06

 */
@Data
@EqualsAndHashCode(callSuper = true)
public class KcEnvKvConfigMap extends KcEnvKv{
    /**configmap的名字*/
    private String configMapName;

    /**configmap的key*/
    private String configMapKey;
}
