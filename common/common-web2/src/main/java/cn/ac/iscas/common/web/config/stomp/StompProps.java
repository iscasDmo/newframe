package cn.ac.iscas.common.web.config.stomp;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/11 15:15
 */
@ConfigurationProperties(prefix = "iscas.ws.stomp")
@Data
public class StompProps {
    /**
     * 是否开启stomp
     */
    private boolean enabled = false;

    /**
     * 是否启用sockjs
     */
    private boolean sockjsEnabled = true;

    /**
     * stomp类型
     */
    private WsPushType type = WsPushType.SIMPLE;

    /**
     * stomp端点
     */
    private List<String> endpoints = new ArrayList<>(){{
        add("/webSocketServer");
        add("/webSsh");
    }};

    /**
     * 如果使用了rabbitmq，对应的配置
     * */
    private RabbitmqProps rabbitmqProps = new RabbitmqProps();

}
