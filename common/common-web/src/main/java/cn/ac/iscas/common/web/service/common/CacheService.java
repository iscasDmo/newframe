package cn.ac.iscas.common.web.service.common;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;


/**
 *
 * @author zhuquanwen
 * @date 2026/2/26 15:58
 */
@Service
@RequiredArgsConstructor
public class CacheService {
    private final CacheManager cacheManager;

    public void evict(String cacheName, String key) {
        Cache cache = cacheManager.getCache(cacheName);
        if (cache != null) {
            cache.evict(key);
        }
    }
}
