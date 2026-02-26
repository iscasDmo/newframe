package cn.ac.iscas.common.web.service.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;


/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2026/2/26 15:58
 */
@Service
public class CacheService {
    @Autowired
    private CacheManager cacheManager;

    public void evict(String cacheName, String key) {
        Cache cache = cacheManager.getCache(cacheName);
        if (cache != null) {
            cache.evict(key);
        }
    }
}
