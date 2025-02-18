package com.iscas.base.biz.test.service;

import com.iscas.templet.common.ResponseEntity;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2025/2/18 11:21
 */
@Service
public class CacheTestService {

    @Cacheable(value = "test", key = "'aaa'")
    public ResponseEntity t1() {
        return new ResponseEntity("test" + new Date());
    }
}
