package com.iscas.common.redis.tools.impl.standalone;

import com.iscas.common.redis.tools.ConfigInfo;
import com.iscas.common.redis.tools.JedisConnection;
import com.iscas.common.redis.tools.RedisInfo;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;

import java.time.Duration;
import java.util.List;

/**
 * 单机模式获取Jedis连接
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2018/11/5 13:52
 * @since jdk1.8
 */
public class JedisStandAloneConnection implements JedisConnection {
    private volatile JedisPool jedisPool = null;
    private ConfigInfo configInfo;
    private final JedisPoolConfig jedisPoolConfig = new JedisPoolConfig();


    @Override
    public void initConfig(ConfigInfo configInfo) {
        this.configInfo = configInfo;
    }

    @Override
    public Object getPool() {
        if(jedisPool == null){
            synchronized (JedisStandAloneConnection.class){
                if(jedisPool == null){
                    jedisPoolConfig.setMaxTotal(configInfo.getMaxTotal());
                    jedisPoolConfig.setMaxIdle(configInfo.getMaxIdle());
                    jedisPoolConfig.setMinIdle(configInfo.getMinIdle());
                    jedisPoolConfig.setMaxWait(Duration.ofMillis(configInfo.getMaxWait()));
                    //在获取Jedis连接时，自动检验连接是否可用
                    jedisPoolConfig.setTestOnBorrow(true);
                    //在将连接放回池中前，自动检验连接是否有效
                    jedisPoolConfig.setTestOnReturn(true);
                    //自动测试池中的空闲连接是否都是可用连接
                    jedisPoolConfig.setTestWhileIdle(true);
                    List<RedisInfo> redisInfos = configInfo.getRedisInfos();
                    if (redisInfos == null || redisInfos.size() == 0) {
                        throw new RuntimeException("redisInfos不能为空");
                    }
                    RedisInfo redisInfo = redisInfos.get(0);
                    if (redisInfo.getPwd() != null) {
                        jedisPool = new JedisPool(jedisPoolConfig, redisInfo.getHost(),
                                redisInfo.getPort(), redisInfo.getTimeout(), redisInfo.getPwd());
                    } else {
                        jedisPool = new JedisPool(jedisPoolConfig, redisInfo.getHost(),
                                redisInfo.getPort(), redisInfo.getTimeout());
                    }

                }
            }
        }
        return jedisPool;
    }

    @Override
    public synchronized void close() {
        if (jedisPool != null && !jedisPool.isClosed()) {
            jedisPool.close();
        }
    }

    @Override
    public ConfigInfo getConfigInfo() {
        return configInfo;
    }
}
