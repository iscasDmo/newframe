package cn.ac.iscas.common.k8s.tools.model.secret;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 *
 * @author zhuquanwen

 * @date 2021/2/18 11:07

 */
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class ServiceAccountKcSecret extends KcSecret {
    /**token*/
    private String token;

    /**ca.crt*/
    private String crt;

}
