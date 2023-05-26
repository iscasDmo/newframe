package com.iscas.common.redis.tools;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * redis配置信息
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2018/11/5 16:15
 * @since jdk1.8
 */
@SuppressWarnings("unused")
public class ConfigInfo {
    private int maxTotal = 50;
    private int maxIdle = 5;
    private int minIdle = 5;
    private long maxWait = 20000;
    private List<RedisInfo> redisInfos = new ArrayList<>();

    private VersionEnum version;

    /**集群用的*/
    private int clusterTimeout = 5000;
    private int clusterSoTimeout = 5000;
    private int clusterMaxAttempts = 50;
    private String clusterPassword = null;

    /**哨兵模式使用的参数*/
    private Set<String> sentinelNodes = new HashSet<>();
    private String masterName = "mymaster";
    private String pwd;
    private String sentinelPwd;


    public int getMaxTotal() {
        return maxTotal;
    }

    public void setMaxTotal(int maxTotal) {
        this.maxTotal = maxTotal;
    }

    public int getMaxIdle() {
        return maxIdle;
    }

    public void setMaxIdle(int maxIdle) {
        this.maxIdle = maxIdle;
    }

    public long getMaxWait() {
        return maxWait;
    }

    public void setMaxWait(long maxWait) {
        this.maxWait = maxWait;
    }

    public List<RedisInfo> getRedisInfos() {
        return redisInfos;
    }

    public void setRedisInfos(List<RedisInfo> redisInfos) {
        this.redisInfos = redisInfos;
    }

    public int getClusterTimeout() {
        return clusterTimeout;
    }

    public void setClusterTimeout(int clusterTimeout) {
        this.clusterTimeout = clusterTimeout;
    }

    public int getClusterSoTimeout() {
        return clusterSoTimeout;
    }

    public void setClusterSoTimeout(int clusterSoTimeout) {
        this.clusterSoTimeout = clusterSoTimeout;
    }

    public int getClusterMaxAttempts() {
        return clusterMaxAttempts;
    }

    public void setClusterMaxAttempts(int clusterMaxAttempts) {
        this.clusterMaxAttempts = clusterMaxAttempts;
    }

    public String getClusterPassword() {
        return clusterPassword;
    }

    public void setClusterPassword(String clusterPassword) {
        this.clusterPassword = clusterPassword;
    }

    public Set<String> getSentinelNodes() {
        return sentinelNodes;
    }

    public void setSentinelNodes(Set<String> sentinelNodes) {
        this.sentinelNodes = sentinelNodes;
    }

    public String getMasterName() {
        return masterName;
    }

    public void setMasterName(String masterName) {
        this.masterName = masterName;
    }

    public String getPwd() {
        return pwd;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public String getSentinelPwd() {
        return sentinelPwd;
    }

    public void setSentinelPwd(String sentinelPwd) {
        this.sentinelPwd = sentinelPwd;
    }


    public VersionEnum getVersion() {
        return version;
    }

    public void setVersion(VersionEnum version) {
        this.version = version;
    }

    public int getMinIdle() {
        return minIdle;
    }

    public void setMinIdle(int minIdle) {
        this.minIdle = minIdle;
    }

    public enum VersionEnum {
        VERSION_2,
        VERSION_3,
        VERSION_4,
        VERSION_5,
        VERSION_6;
    }
}
