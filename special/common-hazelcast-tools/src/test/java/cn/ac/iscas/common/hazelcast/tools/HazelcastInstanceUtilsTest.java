package cn.ac.iscas.common.hazelcast.tools;

import com.hazelcast.config.*;
import com.hazelcast.collection.IList;
import com.hazelcast.collection.IQueue;
import com.hazelcast.collection.ISet;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;
import com.hazelcast.topic.ITopic;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

/**
 * @author zhuquanwen

 * @date 2023/11/6 18:42
 */
class HazelcastInstanceUtilsTest {

    private HazelcastInstance hazelcastInstance;

    @BeforeEach
    void init() {
        Config config = HazelcastInstanceUtils.createConfigByIpMember("localhost", "test", "test-cluster");
        // 构建map config
        HazelcastInstanceUtils.createMapToConfig(config, "map-test", mapConfig -> {
            // 数据超时时间
            mapConfig.setTimeToLiveSeconds(5);
            // 副本个数，默认是1
            mapConfig.setBackupCount(2);
            // 异步备份副本数，如果不设置，put数据要等副本都put成功再返回，如果设置后则主表成功就可以了，异步去同步备份数据
            // 是否读取副本数据，默认false，如果开启则如果本节点副本有数据直接读，可能有脏读问题
            mapConfig.setReadBackupData(false);
            //   BINARY：这是默认配置。数据将被序列化成二进制的方式存储。如果在应用中Map的主要执行的都是像get和put这样的常规操作，建议使用这个配置。
            //   OBJECT：数据将以非序列化的结构存储。这个配置有利于当Map中存储的对象比较复杂，对其进行序列化的成本较高时。当需要对存储复杂对象的Map条目进行大量查询时，建议使用OBJECT
            mapConfig.setInMemoryFormat(InMemoryFormat.BINARY);
            EvictionConfig evictionConfig = new EvictionConfig();
            //   数据释放策略[NONE|LRU|LFU]。这是Map作为缓存的一个参数，用于指定数据的回收算法。默认为NONE。
            //   NONE：当设置为NONE时，不会发生数据回收，同时max-size会失效。但是依然可以使用time-to-live-seconds和max-idle-seconds参数来控制数据留存时间。
            //   LRU：“最近最少使用“策略。
            //   LFU：“最不常使用”策略。
            evictionConfig.setEvictionPolicy(EvictionPolicy.LRU);
            evictionConfig.setMaxSizePolicy(MaxSizePolicy.PER_NODE);
            // Map中存储条目的最大值[0~Integer.MAX_VALUE]。默认值为0。当条目数量达到接近最大值时，map将基于配置的策略进行条目数据释放。如果期望max-size生效，必须eviction-policy将设置为NONE之外的其他值。
            evictionConfig.setSize(20000);
            mapConfig.setEvictionConfig(evictionConfig);
            //   数据的最大空闲时间[0~Integer.MAX_VALUE]。缓存相关参数，单位秒，默认值为0。当条目的空闲时间大于这个数值时，将会被自动释放。
            //   条目的空闲是指没get、put、EntryProcessor.process或containsKey方法被调用。默认值为0，意味着无求大。
            mapConfig.setMaxIdleSeconds(10);

            //  Near cache是Hazelcast分布式Map重要的功能之一。根据前面的知识我们知道，Hazelcast的所有数据都是按照分区存储在每个集群节点之上的。
            //  假设集群中的一个节点需要根据key读取某条数据，而这些数据被放置在其他的节点。这样每次Map.get操作都会导致一次网络数据传输，如果节点分布较广、传输能力参差不齐，
            //  会导致大量的网络拥塞，进而影响每个节点的执行。尤其是某个map的读操作远远多于写操作时，我们可以考虑使用Near cache功能。
            //  Near cache会将那些被某个节点经常使用的数据存储到当前节点或“附近”节点，以此来减少过多的网络传输工作。使用Near cache也会导致一直问题出现，在使用之前，必须了解一下问题：
            //
            //  1使用Near cache功能会导致集群中的成员额外存储缓存数据，会增加内存的消耗。
            //  2Near cache会破坏数据一致性性，可能会出现“脏读”现象，因此在频繁写或数据一致性要求较高的应用中不建议使用。
            //  3建议在高频读操作的Map中启用Near cache功能，这样可以极大的提升执行效率。
        });

        HazelcastInstanceUtils.createTopicToConfig(config, "topic-test", topicConfig -> {
        });

        HazelcastInstanceUtils.createListToConfig(config, "list-test", listConfig -> {
        });

        HazelcastInstanceUtils.createSetToConfig(config, "set-test", listConfig -> {
        });

        HazelcastInstanceUtils.createQueueToConfig(config, "queue-test", listConfig -> {
        });


        hazelcastInstance = HazelcastInstanceUtils.createHazelcastInstance(config);
    }

    /**
     * 测试map
     */
    @Test
    void testMap() throws InterruptedException {
        IMap<Object, Object> map = hazelcastInstance.getMap("map-test");
        map.put("test", "test");
        System.out.println(map.get("test"));
        TimeUnit.SECONDS.sleep(6);
        System.out.println(map.get("test"));
        Assertions.assertTrue(true);
    }

    /**
     * 测试topic
     */
    @Test
    void testTopic() throws InterruptedException {
        ITopic<Object> topic = hazelcastInstance.getTopic("topic-test");
        topic.addMessageListener(message -> System.out.println(message.getMessageObject()));
        topic.publish("123");
        TimeUnit.SECONDS.sleep(5);
        Assertions.assertTrue(true);
    }

    /**
     * 测试list
     */
    @Test
    void testList() {
        IList<Object> list = hazelcastInstance.getList("list-test");
        Stream.of(1, 2, 3, 4, 5).forEach(list::add);
        list.forEach(System.out::println);
        Assertions.assertTrue(true);
    }

    /**
     * 测试set
     */
    @Test
    void testSet() {
        ISet<Object> set = hazelcastInstance.getSet("set-test");
        Stream.of(1, 2, 3, 4, 5).forEach(set::add);
        set.forEach(System.out::println);
        Assertions.assertTrue(true);
    }

    /**
     * 测试queue
     */
    @Test
    void testQueue() throws InterruptedException {
        IQueue<Object> queue = hazelcastInstance.getQueue("queue-test");
        Stream.of(1, 2, 3, 4, 5).forEach(d -> {
            try {
                queue.put(d);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        for (int i = 0; i < 5; i++) {
            System.out.println(queue.take());
        }
        Assertions.assertTrue(true);
    }

    /**
     * 测试lock
     */
    @Test
    void testLock() throws InterruptedException {
        int[] data = new int[1];
        data[0] = 200;

        // 加锁
        for (int i = 0; i < 200; i++) {
            new Thread(() -> {
                IMap<Object, Object> map = hazelcastInstance.getMap("map-test");
                map.lock("cvb");
                try {
                    int x = data[0] - 1;
                    try {
                        TimeUnit.MILLISECONDS.sleep(5);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    data[0] = x;
                } finally {
                    map.unlock("cvb");
                }
            }).start();
        }

        TimeUnit.SECONDS.sleep(15);
        System.out.println("加锁后data的值：" + data[0]);
        // 不加锁
        int[] data2 = new int[1];
        data2[0] = 200;
        for (int i = 0; i < 200; i++) {
            new Thread(() -> {
                int x = data2[0] - 1;
                try {
                    TimeUnit.MILLISECONDS.sleep(5);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                data2[0] = x;
            }).start();
        }
        TimeUnit.SECONDS.sleep(2);
        System.out.println("不加锁data的值：" + data2[0]);
        Assertions.assertTrue(true);
    }

}