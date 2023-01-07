package com.iscas.common.ehcache.tools;


import org.ehcache.Cache;

import java.io.File;
import java.net.MalformedURLException;

class EhCacheUtilsTest {

    public static void main(String[] args) throws MalformedURLException {
        init();
//        testInit1();
//        testInit2();
//        getCache();
        testCache();
    }

    static void init() {
        EhCacheUtils.init(EhCacheUtils.class);
    }


    static void testInit1() {
      EhCacheUtils.init(EhCacheUtils.class, "ehcache.xml");
    }

    static void testInit2() throws MalformedURLException {
        EhCacheUtils.init(new File("D:\\coding\\ideaProjects\\newframe\\special\\common-ehcache-tools\\src\\main\\resources\\ehcache.xml"));
    }

    static void getCache() {
        Cache<String, String> myCache3 = EhCacheUtils.getCache("myCache3", String.class, String.class);
        System.out.println(myCache3);
    }

    static void testCache() {
        EhCacheUtils.put("myCache3", "key", "value");
        System.out.println(EhCacheUtils.get("myCache3", "key", String.class));
        EhCacheUtils.remove("myCache3", "key", String.class);
        System.out.println(EhCacheUtils.get("myCache3", "key", String.class));

    }
}