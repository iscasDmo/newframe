package cn.ac.iscas.common.k8s.tools.model.node;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * 运行时信息
 *
 * @author zhuquanwen

 * @date 2019/12/2 16:43

 */
@Data
@Accessors(chain = true)
public class KcNodeRuntimeInfo {

    private String type;

    private String status;

    private Date lastHeartbeatTime;

    private Date lastTransitionTime;

    private String reason;

    private String message;
}
