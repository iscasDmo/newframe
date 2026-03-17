package cn.ac.iscas.biz.test.ws;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.web.socket.server.standard.ServerEndpointExporter;

/**
 *
 * @author zhuquanwen

 * @date 2019/7/8 21:44

 */
@SuppressWarnings("unused")
@AutoConfiguration
public class WebsocketConfig {
    @Bean
    public ServerEndpointExporter serverEndpointExporter(){
        return new ServerEndpointExporter();
    }
}
