package cn.ac.iscas.common.ehcache.tools;

import org.ehcache.Cache;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.net.MalformedURLException;
import java.util.concurrent.TimeUnit;

class EhCacheUtilsTest {
    @BeforeEach
    void before() {
        EhCacheUtils.init(EhCacheUtils.class);
    }

    @Test
    void init() {
        EhCacheUtils.init(EhCacheUtils.class);
        Assertions.assertTrue(true);
    }


    @Test
    void testInit1() {
        EhCacheUtils.init(EhCacheUtils.class, "ehcache.xml");
        Assertions.assertTrue(true);
    }

    @Test
    void testInit2() throws MalformedURLException {
        EhCacheUtils.init(new File("D:\\coding\\ideaProjects\\newframe\\special\\common-ehcache-tools\\src\\main\\resources\\ehcache.xml"));
        Assertions.assertTrue(true);
    }

    @Test
    void getCache() {
        Cache<String, String> myCache3 = EhCacheUtils.getCache("myCache3", String.class, String.class);
        System.out.println(myCache3);
        Assertions.assertNotNull(myCache3);
    }

    @Test
    void testCache() {
        EhCacheUtils.put("myCache3", "key", "value");
        System.out.println(EhCacheUtils.get("myCache3", "key", String.class));
        EhCacheUtils.remove("myCache3", "key", String.class);
        System.out.println(EhCacheUtils.get("myCache3", "key", String.class));
        Assertions.assertTrue(true);
    }

    @Test
    void testCache3() {
        EhCacheUtils.put("myCache3", "key", "value");
        System.out.println(EhCacheUtils.get("myCache3", "key", String.class));
        try {
            TimeUnit.SECONDS.sleep(5);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        EhCacheUtils.put("myCache3", "key2", "value2");
        System.out.println(EhCacheUtils.get("myCache3", "key2", String.class));
        Assertions.assertTrue(true);
        while (true) {
            System.out.println(EhCacheUtils.get("myCache3", "key", String.class));

            System.out.println(EhCacheUtils.get("myCache3", "key2", String.class));
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}