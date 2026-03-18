package cn.ac.iscas.biz.test.controller;

import cn.ac.iscas.common.template.common.ResponseEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.MapUtils;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.annotation.SubscribeMapping;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.simp.user.SimpUser;
import org.springframework.messaging.simp.user.SimpUserRegistry;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.security.Principal;
import java.util.Map;

/**
 * 如有要看例子，请打开注释
 *
 **/
@RestController
@Slf4j
@ConditionalOnProperty(prefix = "iscas.ws.stomp", name = "enabled", havingValue = "true")
@RequiredArgsConstructor
public class TestWebSocketController {
    private final SimpMessagingTemplate messagingTemplate;
    private final SimpUserRegistry userRegistry;

    private static final String QUEUE_MESSAGE = "/queue/message";;

    @SubscribeMapping("/getResponse")
    public String sub() {
        return "服务端收到了订阅";
    }

    @SubscribeMapping(QUEUE_MESSAGE)
    public String sub2() {
        return "服务端收到了订阅";
    }

    /**
     * 接收用户信息
     * */
    @MessageMapping(value = "/principal")
    public void test(Principal principal) {
        record();
        //发送消息给指定用户
        messagingTemplate.convertAndSendToUser(principal.getName(), QUEUE_MESSAGE, "wawawa");
    }


    /**
     * 接收数据体
    * */
    @MessageMapping(value = "/p2p")
    public void templateTest(Principal principal, Map<String,String> data) {
        record();
        //发送消息给指定用户
        messagingTemplate.convertAndSendToUser(principal.getName(), QUEUE_MESSAGE, "lalala");

    }


    /**
     * 接收路径参数
     * */
    @MessageMapping(value = "/path/{name}/{company}")
    public void pathTest(Principal principal, @DestinationVariable String name, @DestinationVariable String company) {
        record();
        //发送消息给指定用户
        messagingTemplate.convertAndSendToUser(principal.getName(), QUEUE_MESSAGE, "zge");
    }

    /**
     * 接收header参数
     * */
    @MessageMapping(value = "/header")
    public void headerTest(Principal principal, @Header String one, @Header String two) {
        record();
        //发送消息给指定用户
        messagingTemplate.convertAndSendToUser(principal.getName(), QUEUE_MESSAGE, "hehe");
    }

    /**
     * 接收HttpSession数据
     * */
    @MessageMapping(value = "/httpsession")
    public void httpsession(StompHeaderAccessor accessor) {
        Map<String, Object> sessionAttributes = accessor.getSessionAttributes();
        if (MapUtils.isNotEmpty(sessionAttributes)) {
            String name = (String) sessionAttributes.get("name");
            System.out.println(name);
        }
    }

//    /**
//     * 接收param数据
//     * */
//    @MessageMapping(value = "/param")
//    public void param(String name) {
//        System.out.println(1111);
//    }

    /*广播*/
    @MessageMapping("/broadcast")
    @SendTo("/topic/getResponse")
    public ResponseEntity<Void> topic() {
        messagingTemplate.convertAndSend("/topic/getResponse", "xxxx");
        return ResponseEntity.ok();
    }

    private void record() {
        log.info("当前在线人数:" + userRegistry.getUserCount());
        int i = 1;
        for (SimpUser user : userRegistry.getUsers()) {
            log.info("用户" + i++ + "---" + user);
        }
    }


    //===================下面两个函数测试直接通过session发送消息==============================

    /**
     * 定时发送测试消息，为测试直接通过session发消息
     * */
//    @Scheduled(cron = "0/5 * * * * ?")
    public void send() throws NoSuchFieldException, IllegalAccessException, IOException {
//        WebSocketSession session = WebSocketUtils.getSession("abcde");
//        if (session != null) {
//            TextMessage message = new TextMessage("测试直接发送session消息");
//            session.sendMessage(message);
//        }
    }

//    public static void main(String[] args) {
//        OkHttpClient client = new OkHttpClient.Builder().build();
//        Request request = new Request.Builder()
//                .url("ws://localhost:7901/demo/webSocketServer/xxx/abcde/websocket").build();
//        client.newWebSocket(request, new WebSocketListener() {
//            @Override
//            public void onOpen(WebSocket webSocket, Response response) {
//                super.onOpen(webSocket, response);
//            }
//
//            @Override
//            public void onMessage(WebSocket webSocket, String text) {
//                log.debug("收到通过session发来的websocket消息：{}", text);
//                super.onMessage(webSocket, text);
//            }
//
//            @Override
//            public void onMessage(WebSocket webSocket, ByteString bytes) {
//                super.onMessage(webSocket, bytes);
//            }
//
//            @Override
//            public void onClosing(WebSocket webSocket, int code, String reason) {
//                super.onClosing(webSocket, code, reason);
//            }
//
//            @Override
//            public void onClosed(WebSocket webSocket, int code, String reason) {
//                super.onClosed(webSocket, code, reason);
//            }
//
//            @Override
//            public void onFailure(WebSocket webSocket, Throwable t, @Nullable Response response) {
//                super.onFailure(webSocket, t, response);
//            }
//        });
//
//
//    }


}
