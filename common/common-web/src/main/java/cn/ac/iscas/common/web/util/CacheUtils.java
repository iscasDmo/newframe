package cn.ac.iscas.common.web.util;

import cn.hutool.cache.impl.TimedCache;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.Arrays;
import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

/**
 * @author lirenshen

 * @date 2021/3/1 10:41

 */
@SuppressWarnings({"unused", "rawtypes", "unchecked"})
public class CacheUtils {
    private CacheUtils() {
    }

    private static class CacheManagerHolder {
        private static final CacheManager cacheManager;
        static {
            cacheManager = SpringUtils.getBean(CacheManager.class);
        }
    }

    public static CacheManager getCacheManager() {
        return CacheManagerHolder.cacheManager;
    }

    private static class RedisTemplateHolder {
        private static final RedisTemplate redisTemplate;
        static {
            redisTemplate = SpringUtils.getBean(RedisTemplate.class);
        }
    }

    public static RedisTemplate getRedisTemplate() {
        return RedisTemplateHolder.redisTemplate;
    }

    private static class MemoryCacheHolder {
        private static final TimedCache<String, Object> memoryCache;
        static {
            TimedCache<String, Object> tempCache = new TimedCache<>(10 * 365 * 24 * 60 * 60 * 1000L);
            tempCache.schedulePrune(50);
            memoryCache = tempCache;
        }
    }

    public static TimedCache<String, Object> getMemoryCache() {
        return MemoryCacheHolder.memoryCache;
    }

    /**
     * 清理缓存
     *
     * @param cacheName cacheName需与配置文件中配置的缓存名称一致
     */
    public static void evictCache(String cacheName) {
        Cache cache = getCacheManager().getCache(cacheName);
        Optional.ofNullable(cache).ifPresent(Cache::invalidate);
    }

    /**
     * 根据cacheKeys清理缓存
     *
     * @param cacheName cacheName需与配置文件中配置的缓存名称一致
     * @param cacheKeys 缓存的key
     */
    public static void evictCache(String cacheName, Collection cacheKeys) {
        Cache cache = getCacheManager().getCache(cacheName);
        Optional.ofNullable(cache).flatMap(a -> Optional.ofNullable(cacheKeys)).ifPresent(keys -> keys.forEach(cache::evict));
    }

    /**
     * 根据cacheKeys清理缓存
     *
     * @param cacheName cacheName需与配置文件中配置的缓存名称一致
     * @param cacheKeys 缓存的key
     */
    public static void evictCache(String cacheName, Object... cacheKeys) {
        Cache cache = getCacheManager().getCache(cacheName);
        Optional.ofNullable(cache).flatMap(a -> Optional.ofNullable(cacheKeys))
                .ifPresent(keys -> Arrays.stream(keys).forEach(cache::evict));
    }

    /**
     * 缓存存在时，加入缓存
     *
     * @param cacheName cacheName需与配置文件中配置的缓存名称一致
     * @param key       缓存的key
     * @param value     缓存的value
     */
    public static void putCache(String cacheName, Object key, Object value) {
        Cache cache = getCacheManager().getCache(cacheName);
        Optional.ofNullable(cache).ifPresent(c -> c.put(key, value));
    }

    /**
     * 获取缓存
     *
     * @param cacheName cacheName需与配置文件中配置的缓存名称一致
     * @param key       缓存的key
     * @return Object     缓存的value
     */
    public static <T> T getCache(String cacheName, Object key, Class<T> tClass) {
        Cache cache = getCacheManager().getCache(cacheName);
        return (T) Optional.ofNullable(cache).flatMap(c -> Optional.ofNullable(c.get(key))
                        .map(Cache.ValueWrapper::get))
                .orElse(null);
    }

    /**
     * 设置缓存，带过期时间
     * */
    public static void set(String key, Object value, int seconds) {
        CacheManager cacheManager = getCacheManager();
        if (cacheManager instanceof RedisCacheManager redisCacheManager) {
            RedisTemplate redisTemplate = getRedisTemplate();
            redisTemplate.opsForValue().set(key, value, seconds, TimeUnit.SECONDS);
        } else {
            getMemoryCache().put(key, value, seconds * 1000L);
        }
    }

    /**
     * 获取缓存
     * */
    public static Object get(String key) {
        CacheManager cacheManager = getCacheManager();
        if (cacheManager instanceof RedisCacheManager redisCacheManager) {
            RedisTemplate redisTemplate = getRedisTemplate();
            return redisTemplate.opsForValue().get(key);
        } else {
            return getMemoryCache().get(key, false);
        }
    }

    /**
     * 删除缓存
     * */
    public static void remove(String key) {
        CacheManager cacheManager = getCacheManager();
        if (cacheManager instanceof RedisCacheManager redisCacheManager) {
            RedisTemplate redisTemplate = getRedisTemplate();
            redisTemplate.delete(key);
        } else {
            getMemoryCache().remove(key);
        }
    }

}
