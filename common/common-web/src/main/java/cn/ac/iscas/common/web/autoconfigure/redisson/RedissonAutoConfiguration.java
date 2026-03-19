package cn.ac.iscas.common.web.autoconfigure.redisson;

import cn.ac.iscas.common.tools.core.string.StringUtils;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.Nullable;
import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.ClusterServersConfig;
import org.redisson.config.Config;
import org.redisson.config.SentinelServersConfig;
import org.redisson.config.SingleServerConfig;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.EnvironmentAware;
import org.springframework.context.annotation.Bean;
import org.springframework.core.convert.ConversionService;
import org.springframework.core.env.Environment;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/9 13:34
 */
@AutoConfiguration
@ConditionalOnProperty(name = "spring.cache.type", havingValue = "redis")
@RequiredArgsConstructor
public class RedissonAutoConfiguration implements EnvironmentAware {

    private final ConversionService conversionService;

    private Environment env;

    @Bean
    public RedissonClient redissonClient() {
        Config config = new Config();
        String host = env.getProperty("spring.data.redis.host");
        String sentinelMaster = env.getProperty("spring.data.redis.sentinel.master");
        String password = env.getProperty("spring.data.redis.password");
        String database = env.getProperty("spring.data.redis.database");
        String timeoutStr = env.getProperty("spring.data.redis.timeout");
        String clusterNodes0 = env.getProperty("spring.data.redis.cluster.nodes[0]");
        if (StringUtils.isNotBlank(host)) {
            // 单机模式
            String port = env.getProperty("spring.data.redis.port");
            SingleServerConfig singleServerConfig = config.useSingleServer();
            singleServerConfig.setAddress("redis://" + host + ":" + port);
            if (StringUtils.isNotBlank(password)) {
                singleServerConfig.setPassword(password);
            }
            if (StringUtils.isNotBlank(database)) {
                singleServerConfig.setDatabase(Integer.parseInt(database));
            }
            if (StringUtils.isNotBlank(timeoutStr)) {
                Duration duration = getTimeoutDuration(timeoutStr);
                if (Objects.nonNull(duration)) {
                    singleServerConfig.setTimeout((int) duration.toMillis());
                }
            }
        } else if (StringUtils.isNotBlank(sentinelMaster)) {
            // 哨兵模式
            List<String> nodes = new ArrayList<>();
            String nodeStr;
            int i = 0;
            while ((nodeStr = env.getProperty("spring.data.redis.sentinel.nodes[" + i++ + "]")) != null) {
                nodes.add(nodeStr);
            }
            SentinelServersConfig sentinelServersConfig = config.useSentinelServers();
            // 关闭哨兵数量检查
            sentinelServersConfig.setCheckSentinelsList(false);
            sentinelServersConfig.setMasterName(sentinelMaster);
            List<String> addressList = nodes.stream().map(node -> "redis://" + node).toList();
            sentinelServersConfig.setSentinelAddresses(addressList);
            if (StringUtils.isNotBlank(database)) {
                sentinelServersConfig.setDatabase(Integer.parseInt(database));
            }
            if (StringUtils.isNotBlank(timeoutStr)) {
                Duration duration = getTimeoutDuration(timeoutStr);
                if (Objects.nonNull(duration)) {
                    sentinelServersConfig.setTimeout((int) duration.toMillis());
                }
            }
            if (StringUtils.isNotBlank(password)) {
                sentinelServersConfig.setSentinelPassword(password);
            }
        } else if (StringUtils.isNotBlank(clusterNodes0)) {
            ClusterServersConfig clusterServersConfig = config.useClusterServers();
            // 集群模式
            List<String> nodes = new ArrayList<>();
            String nodeStr;
            int i = 0;
            while ((nodeStr = env.getProperty("spring.data.redis.cluster.nodes[" + i++ + "]")) != null) {
                nodes.add(nodeStr);
            }
            List<String> addressList = nodes.stream().map(node -> "redis://" + node).toList();
            clusterServersConfig.setNodeAddresses(addressList);
            if (StringUtils.isNotBlank(password)) {
                clusterServersConfig.setPassword(password);
            }
            if (StringUtils.isNotBlank(timeoutStr)) {
                Duration duration = getTimeoutDuration(timeoutStr);
                if (Objects.nonNull(duration)) {
                    clusterServersConfig.setTimeout((int) duration.toMillis());
                }
            }
        }
        return Redisson.create(config);
    }

    @Nullable
    private Duration getTimeoutDuration(String timeoutStr) {
        if (Objects.nonNull(timeoutStr)) {
            timeoutStr = timeoutStr.toUpperCase();
            if (!timeoutStr.startsWith("PT")) {
                timeoutStr = "PT" + timeoutStr;
            }
            Duration duration = conversionService.convert(timeoutStr, Duration.class);
            return duration;
        }
        return null;
    }

    @Override
    public void setEnvironment(Environment environment) {
        this.env = environment;
    }
}
