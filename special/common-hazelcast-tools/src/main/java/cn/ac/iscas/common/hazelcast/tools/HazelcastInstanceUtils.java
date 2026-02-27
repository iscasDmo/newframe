package cn.ac.iscas.common.hazelcast.tools;

import com.hazelcast.config.*;
import com.hazelcast.core.Hazelcast;
import com.hazelcast.core.HazelcastInstance;

import java.util.Arrays;
import java.util.function.Consumer;

/**
 * 使用hazelcast的工具类
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/11/3 17:15
 */
public class HazelcastInstanceUtils {
    private HazelcastInstanceUtils() {}

    /**
     * 生成HazelcastInstance
     * */
    public static HazelcastInstance createHazelcastInstance(Config config) {
        return Hazelcast.newHazelcastInstance(config);
    }

    /**
     * 获取实例
    public static HazelcastInstance getInstance(String instanceName) {
        return Hazelcast.getHazelcastInstanceByName(instanceName);
    }

    /**
     * 生成config
     * hazelcastMembers 如果有多个以逗号分割
     * */
    public static Config createConfigByIpMember(String hazelcastMembers, String instanceName, String clusterName) {
        Config config = new Config();
        config.getNetworkConfig().setPort(5701);
        config.getNetworkConfig().setPortAutoIncrement(true);
        NetworkConfig network = config.getNetworkConfig();
        JoinConfig join = network.getJoin();
        // 关闭组播模式
        join.getMulticastConfig().setEnabled(false);
        // 启动IP模式
        TcpIpConfig tcpIpConfig = join.getTcpIpConfig();
        tcpIpConfig.setEnabled(true);
        Arrays.stream(hazelcastMembers.split(",")).map(String::trim)
                .forEach(tcpIpConfig::addMember);
        config.setInstanceName(instanceName);
        config.setClusterName(clusterName);
        return config;
    }

    /**
     * 创建一个TopicConfig
     * */
    public static void createTopicToConfig(Config config, String topicName, boolean globalOrderingEnabled,
                                           boolean statisticsEnabled, boolean multiThreadingEnabled) {
        createTopicToConfig(config, topicName, topicConfig -> {
            topicConfig.setStatisticsEnabled(statisticsEnabled);
            topicConfig.setGlobalOrderingEnabled(globalOrderingEnabled);
            topicConfig.setMultiThreadingEnabled(multiThreadingEnabled);
        });
    }

    public static void createTopicToConfig(Config config, String topicName, Consumer<TopicConfig> topicConfigConsumer) {
        TopicConfig topicConfig = new TopicConfig();
        topicConfig.setName(topicName);
        if (topicConfigConsumer != null) {
            topicConfigConsumer.accept(topicConfig);
        }
        config.addTopicConfig(topicConfig);
    }

    /**
     * 创建一个map
     * */
    public static void createMapToConfig(Config config, String mapName) {
        createMapToConfig(config, mapName, null);
    }

    /**
     * 创建一个map
     * */
    public static void createMapToConfig(Config config, String mapName, Consumer<MapConfig> mapConfigConsumer) {
        MapConfig mapConfig = new MapConfig();
        mapConfig.setName(mapName);
        if (mapConfigConsumer != null) {
            mapConfigConsumer.accept(mapConfig);
        }
        config.addMapConfig(mapConfig);
    }

    /**
     * 创建一个SET
     * */
    public static void createSetToConfig(Config config, String setName, Consumer<SetConfig> setConfigConsumer) {
        SetConfig setConfig = new SetConfig();
        setConfig.setName(setName);
        if (setConfigConsumer != null) {
            setConfigConsumer.accept(setConfig);
        }
        config.addSetConfig(setConfig);
    }
    /**
     * 创建一个SET
     * */
    public static void createSetToConfig(Config config, String setName) {
        createMapToConfig(config, setName, null);
    }

    /**
     * 创建一个queue
     * */
    public static void createQueueToConfig(Config config, String queueName, Consumer<QueueConfig> queueConfigConsumer) {
        QueueConfig queueConfig = new QueueConfig();
        queueConfig.setName(queueName);
        if (queueConfigConsumer != null) {
            queueConfigConsumer.accept(queueConfig);
        }
        config.addQueueConfig(queueConfig);
    }

    /**
     * 创建一个queue
     * */
    public static void createQueueToConfig(Config config, String queueName) {
        createQueueToConfig(config, queueName, null);
    }

    /**
     * 创建一个List
     * */
    public static void createListToConfig(Config config, String name, Consumer<ListConfig> listConfigConsumer) {
        ListConfig listConfig = new ListConfig();
        listConfig.setName(name);
        if (listConfigConsumer != null) {
            listConfigConsumer.accept(listConfig);
        }
        config.addListConfig(listConfig);
    }

    /**
     * 创建一个List
     * */
    public static void createListToConfig(Config config, String name) {
        createListToConfig(config, name, null);
    }


}
