package cn.ac.iscas.common.web.config.stomp;

import lombok.Data;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/11 15:19
 */
@Data
public class RabbitmqProps {
    private String virtualHost = "/";
    private String replayHost = "localhost";
    private String username = "guest";
    private String password = "guest";
    private long heartbeatSendInterval = 5000;
    private long heartbeatReceiveInterval = 5000;
    private int stompPort = 61613;
    private int stompHost = 5672;
}
