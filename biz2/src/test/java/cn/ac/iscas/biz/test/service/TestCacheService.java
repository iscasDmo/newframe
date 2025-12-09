package cn.ac.iscas.biz.test.service;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/9 10:46
 */
@Service
public class TestCacheService {
    @Cacheable(value = "test", key = "#name")
    public String cacheable(@RequestParam String name){
        return "cacheable" + name + System.currentTimeMillis();
    }

    @CacheEvict(value = "test", key = "#name")
    public String evict(String name) {
        return "evict" + name;
    }
}
