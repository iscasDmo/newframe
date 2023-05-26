package com.iscas.common.redis.tools.impl.sentinel;

import com.iscas.common.redis.tools.ConfigInfo;
import com.iscas.common.redis.tools.JedisConnection;
import redis.clients.jedis.JedisPoolConfig;
import redis.clients.jedis.JedisSentinelPool;
import redis.clients.jedis.Protocol;

import java.time.Duration;

/**
 * 哨兵模式获取jedis连接
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/5/15 11:02
 */
public class JedisSentinelConnection implements JedisConnection {

    private volatile JedisSentinelPool jedisPool = null;

    private ConfigInfo configInfo;
    private final JedisPoolConfig jedisPoolConfig = new JedisPoolConfig();


    @Override
    public Object getPool() {
        if (jedisPool == null) {
            synchronized (JedisSentinelConnection.class) {
                if (jedisPool == null) {
                    jedisPoolConfig.setMaxTotal(configInfo.getMaxTotal());
                    jedisPoolConfig.setMaxIdle(configInfo.getMaxIdle());
                    jedisPoolConfig.setMinIdle(configInfo.getMaxIdle());
                    jedisPoolConfig.setMaxWait(Duration.ofMillis(configInfo.getMaxWait()));
                    //在获取Jedis连接时，自动检验连接是否可用
                    jedisPoolConfig.setTestOnBorrow(true);
                    //在将连接放回池中前，自动检验连接是否有效
                    jedisPoolConfig.setTestOnReturn(true);
                    //自动测试池中的空闲连接是否都是可用连接
                    jedisPoolConfig.setTestWhileIdle(true);
                    if ("".equals(configInfo.getPwd())) {
                        configInfo.setPwd(null);
                    }
                    if ("".equals(configInfo.getSentinelPwd())) {
                        configInfo.setSentinelPwd(null);
                    }
                    jedisPool = new JedisSentinelPool(configInfo.getMasterName(), configInfo.getSentinelNodes(), jedisPoolConfig,
                            Protocol.DEFAULT_TIMEOUT, Protocol.DEFAULT_TIMEOUT, configInfo.getPwd(), Protocol.DEFAULT_DATABASE, null,
                            Protocol.DEFAULT_TIMEOUT, Protocol.DEFAULT_TIMEOUT, configInfo.getSentinelPwd(), null);
                }
            }
        }
        return jedisPool;
    }

    @Override
    public void initConfig(ConfigInfo configInfo) {
        this.configInfo = configInfo;
    }

    @Override
    public void close() {
        if (jedisPool != null && !jedisPool.isClosed()) {
            jedisPool.close();
        }
    }

    @Override
    public ConfigInfo getConfigInfo() {
        return configInfo;
    }
}
