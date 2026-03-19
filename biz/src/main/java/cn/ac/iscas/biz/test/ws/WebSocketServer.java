package cn.ac.iscas.biz.test.ws;

import jakarta.websocket.OnClose;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * @author zhuquanwen

 * @date 2024/1/28 11:43
 */
@Component
@ServerEndpoint("/websocket/{key}")
@Slf4j
public class WebSocketServer {

    private static CopyOnWriteArraySet<WebSocketServer> webSockets = new CopyOnWriteArraySet<>();

    private static Map<String, Session> sessionPool = new ConcurrentHashMap<>();

    private String sessionId;
    private Session session;

    private static RedisWsPublisher redisPublisher;

    @Autowired(required = false)
    public void setApplicationContext(RedisWsPublisher redisPublisher) {
        WebSocketServer.redisPublisher= redisPublisher;
    }

    @OnOpen
    public void onOpen(Session session, @PathParam(value = "key") String key) {

        this.sessionId = key;
        this.session = session;
        webSockets.add(this);
        sessionPool.put(key, session);
        log.info(key + "【websocket消息】有新的连接，总数为:" + webSockets.size() + ", session count is :" + sessionPool.size());
        for(WebSocketServer webSocket : webSockets) {
            log.info("【webSocket】key is :" + webSocket.sessionId);
        }

    }

    @OnClose
    public void onClose() {
        sessionPool.remove(this.sessionId);
        webSockets.remove(this);
        log.info("【websocket消息】连接断开，总数为:" + webSockets.size());
    }

    @OnMessage
    public void onMessage(@PathParam(value = "key") String key, String message) {
        log.info("【websocket消息】收到消息message:" + message);
        sendOneMessage(key, "接收到了消息:" + message);
    }

    /**
     * 广播消息
     */
    public void sendAllMessage(String message) {
        for (WebSocketServer webSocket : webSockets) {
            log.info("【websocket消息】广播消息:" + message);
            try {
                webSocket.session.getAsyncRemote().sendText(message);
            } catch (Exception e) {
                log.error(e.getMessage(), e);
            }
        }
    }

    /**
     * 单点消息
     */
    public void sendOneMessage(String key, String message) {

//		Session session = sessionPool.get(key);
        Session session = getSession(key);
        if (session != null) {
            try {
                session.getBasicRemote().sendText(message);
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        } else {
            redisPublisher.publishMessage(key, message);
        }
    }

    /**
     * 用来Redis订阅后使用
     */
    public void sendOneMessageForRedisMessage(String key, String message) {
        Session session = getSession(key);
        if (session != null) {
            try {
                session.getBasicRemote().sendText(message);
            } catch (Exception e) {
                log.error(e.getMessage(), e);
            }
        }
    }

    private static Session getSession(String key){
        for (WebSocketServer webSocket : webSockets) {
            if(webSocket.sessionId.equals(key)){
                return webSocket.session;
            }
        }
        return null;
    }

}
