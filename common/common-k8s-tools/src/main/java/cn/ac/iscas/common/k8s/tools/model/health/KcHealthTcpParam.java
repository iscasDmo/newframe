package cn.ac.iscas.common.k8s.tools.model.health;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 *
 * @author zhuquanwen

 * @date 2019/12/9 15:07

 */
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class KcHealthTcpParam extends KcHealthParam {

    /**
     * 端口
     * */
    private int port;


}
