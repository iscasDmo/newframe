package cn.ac.iscas.common.etcd.tools.utils;

import cn.ac.iscas.common.etcd.tools.exception.EtcdClientException;
import io.etcd.jetcd.Client;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.ExecutionException;

/**
 *
 * @author zhuquanwen

 * @date 2021/10/28 9:23
 
 */
class EtcdUtilsTests {

    @BeforeEach
    void before() throws EtcdClientException {
        EtcdUtils.getClient();
    }

    @Test
    void getClient() throws EtcdClientException {
        Client client = EtcdUtils.getClient();
        System.out.println(client);
        Assertions.assertNotNull(client);
    }

    @Test
    void exists() throws InterruptedException {
        Boolean exists = EtcdUtils.exists("/registry/events");
        Assertions.assertFalse(exists);
    }

    @Test
    void put() throws InterruptedException {
        Boolean put = EtcdUtils.put("/test/test/test", "test-test");
        Assertions.assertTrue(put);
        String single = EtcdUtils.getSingle("/test/test/test");
        System.out.println(single);
        Assertions.assertNotNull(single);
    }

    @Test
    void get() throws InterruptedException {
        String data = EtcdUtils.getSingle("xxx");
        System.out.println(data);
        Assertions.assertNotNull(data);
    }

    /**
     * 测试分布式锁
     * */
    @Test
    void testLock() throws InterruptedException {
        EtcdUtils.LockData lockData = EtcdUtils.acquireLock("1234", 20);
        System.out.println(lockData);
        EtcdUtils.LockData lockDatax = EtcdUtils.acquireLock("1234", 20);
        System.out.println(lockDatax);
        boolean b = EtcdUtils.releaseLock("1234", lockData.getLeaseId());
        System.out.println(b);
        EtcdUtils.LockData lockData2 = EtcdUtils.acquireLock("1234", 10);
        System.out.println(lockData2);
        Assertions.assertNotNull(lockData2);
    }

}