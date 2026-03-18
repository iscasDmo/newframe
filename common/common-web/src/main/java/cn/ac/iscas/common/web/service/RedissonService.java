package cn.ac.iscas.common.web.service;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/9 15:52
 */
//@ConditionalOnBean(RedissonClient.class)
@Getter
@Service
@Slf4j
@ConditionalOnProperty(name = "spring.cache.type", havingValue = "redis")
public class RedissonService {
    @Autowired
    private RedissonClient redissonClient;


    // ====================== 分布式锁相关 ======================

    /**
     * 获取可重入锁
     * @param lockKey 锁名称
     * @return RLock
     */
    public RLock getLock(String lockKey) {
        return redissonClient.getLock(lockKey);
    }

    /**
     * 获取公平锁
     * @param lockKey 锁名称
     * @return RLock
     */
    public RLock getFairLock(String lockKey) {
        return redissonClient.getFairLock(lockKey);
    }

    /**
     * 尝试获取锁（带超时），不会自动续期
     * @param lockKey 锁名称
     * @param waitTime 等待时间（秒）
     * @param leaseTime 锁超时时间（秒）
     * @return 是否获取成功
     */
    public boolean tryLock(String lockKey, long waitTime, long leaseTime) {
        RLock lock = getLock(lockKey);
        try {
            return lock.tryLock(waitTime, leaseTime, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("获取锁中断，lockKey：{}", lockKey, e);
            return false;
        }
    }


//    /**
//     * 获取锁，自动续期
//     * @param lockKey 锁名称
//     */
//    public void lock(String lockKey) {
//        RLock lock = getLock(lockKey);
//        lock.lock();
//    }

    /**
     * 释放锁（安全释放，避免释放其他线程的锁）
     * @param lockKey 锁名称
     */
    public void unlock(String lockKey) {
        RLock lock = getLock(lockKey);
        if (lock.isHeldByCurrentThread()) {
            try {
                lock.unlock();
                log.debug("释放锁成功，lockKey：{}", lockKey);
            } catch (Exception e) {
                log.error("释放锁失败，lockKey：{}", lockKey, e);
            }
        }
    }

    // ====================== 缓存操作相关 ======================

    /**
     * 存储缓存（无过期时间）
     * @param key 键
     * @param value 值（支持任意序列化对象）
     * @param <T> 值类型
     */
    public <T> void setCache(String key, T value) {
        RBucket<T> bucket = redissonClient.getBucket(key);
        bucket.set(value);
    }

    /**
     * 存储缓存（带过期时间）
     * @param key 键
     * @param value 值
     * @param expireTime 过期时间（秒）
     * @param <T> 值类型
     */
    public <T> void setCache(String key, T value, long expireTime) {
        RBucket<T> bucket = redissonClient.getBucket(key);
        bucket.set(value, Duration.ofSeconds(expireTime));
    }

    /**
     * 获取缓存
     * @param key 键
     * @param <T> 值类型
     * @return 缓存值（不存在则返回null）
     */
    public <T> T getCache(String key) {
        RBucket<T> bucket = redissonClient.getBucket(key);
        return bucket.get();
    }

    /**
     * 获取缓存（Optional 包装，避免空指针）
     * @param key 键
     * @param <T> 值类型
     * @return Optional 包装的缓存值
     */
    public <T> Optional<T> getCacheOpt(String key) {
        return Optional.ofNullable(getCache(key));
    }

    /**
     * 删除缓存
     * @param key 键
     * @return 是否删除成功
     */
    public boolean deleteCache(String key) {
        RBucket<?> bucket = redissonClient.getBucket(key);
        return bucket.delete();
    }

    /**
     * 设置缓存过期时间
     * @param key 键
     * @param expireTime 过期时间（秒）
     * @return 是否设置成功
     */
    public boolean expireCache(String key, long expireTime) {
        RBucket<?> bucket = redissonClient.getBucket(key);
        return bucket.expire(expireTime, TimeUnit.SECONDS);
    }

    // ====================== 分布式Map相关 ======================

    /**
     * 获取分布式Map
     * @param mapKey Map名称
     * @param <K> 键类型
     * @param <V> 值类型
     * @return RMap
     */
    public <K, V> RMap<K, V> getMap(String mapKey) {
        return redissonClient.getMap(mapKey);
    }

    /**
     * 向分布式Map中添加元素
     * @param mapKey Map名称
     * @param key 键
     * @param value 值
     * @param <K> 键类型
     * @param <V> 值类型
     */
    public <K, V> void putMap(String mapKey, K key, V value) {
        getMap(mapKey).put(key, value);
    }

    /**
     * 从分布式Map中获取元素
     * @param mapKey Map名称
     * @param key 键
     * @param <K> 键类型
     * @param <V> 值类型
     * @return 值
     */
    public <K, V> V getMap(String mapKey, K key) {
        return (V) getMap(mapKey).get(key);
    }

    // ====================== 计数器相关 ======================

    /**
     * 获取原子计数器
     * @param counterKey 计数器名称
     * @return RAtomicLong
     */
    public RAtomicLong getAtomicLong(String counterKey) {
        return redissonClient.getAtomicLong(counterKey);
    }

    /**
     * 计数器自增1
     * @param counterKey 计数器名称
     * @return 自增后的值
     */
    public long incrementCounter(String counterKey) {
        return getAtomicLong(counterKey).incrementAndGet();
    }

    /**
     * 计数器设置初始值
     * @param counterKey 计数器名称
     * @param initValue 初始值
     */
    public void setCounter(String counterKey, long initValue) {
        getAtomicLong(counterKey).set(initValue);
    }

    // ====================== 限流器相关 ======================

    /**
     * 初始化限流器
     * @param limiterKey 限流器名称
     * @param rate 每秒允许的请求数
     */
    public void initRateLimiter(String limiterKey, int rate) {
        RRateLimiter rateLimiter = redissonClient.getRateLimiter(limiterKey);
        // 全局限流，每秒rate个请求
        rateLimiter.trySetRate(RateType.OVERALL, rate, Duration.ofSeconds(1));
    }

    /**
     * 尝试获取限流许可
     * @param limiterKey 限流器名称
     * @return 是否获取成功
     */
    public boolean tryAcquireRateLimiter(String limiterKey) {
        return redissonClient.getRateLimiter(limiterKey).tryAcquire();
    }

}
