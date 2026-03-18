package cn.ac.iscas.common.prometheus.tools.service;

import cn.ac.iscas.common.prometheus.tools.CustomHttpClient;
import cn.ac.iscas.common.prometheus.tools.exception.PrometheusException;
import cn.ac.iscas.common.prometheus.tools.model.Annotation;
import cn.ac.iscas.common.prometheus.tools.model.ConnectionCfg;
import cn.ac.iscas.common.prometheus.tools.model.Label;
import cn.ac.iscas.common.prometheus.tools.model.alert.Alert;
import cn.ac.iscas.common.prometheus.tools.model.alert.AlertInfo;
import cn.ac.iscas.common.prometheus.tools.model.query.Metric;
import cn.ac.iscas.common.prometheus.tools.model.query.QueryResponse;
import cn.ac.iscas.common.prometheus.tools.model.query.Result;
import cn.ac.iscas.common.prometheus.tools.model.rule.Group;
import cn.ac.iscas.common.prometheus.tools.model.rule.Rule;
import cn.ac.iscas.common.prometheus.tools.model.targets.TargetResponse;
import cn.ac.iscas.common.prometheus.tools.util.JsonUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * @author zhuquanwen

 * @date 2023/3/30 16:09
 */
class PrometheusServiceTest {
    private PrometheusService prometheusService;

    private RefreshRuleService refreshRuleService;

    @BeforeEach
    void before() {
        prometheusService = new PrometheusService(new ConnectionCfg(), new CustomHttpClient(new CustomHttpClient.HttpClientProps()));
        refreshRuleService = new RefreshRuleService(true, "D:\\soft\\prometheus\\prometheus-2.37.6.windows-amd64", prometheusService);
    }

    /**
     * 测试重新加载prometheus
     */
    @Test
    void reload() throws PrometheusException {
        prometheusService.executeReload();
        Assertions.assertTrue(true);
    }

    /**
     * 测试查询指标
     */
    @Test
    void query1() throws PrometheusException {
        QueryResponse<? extends Result> query = prometheusService.executeQuery("station_system_memory_used_bytes[1m]");
        System.out.println(query);
        Assertions.assertNotNull(query);
    }

    /**
     * 测试查询指标
     */
    @Test
    void query2() throws PrometheusException {
        QueryResponse<? extends Result> query = prometheusService.executeQuery("station_system_memory_used_bytes");
        System.out.println(query);
        Assertions.assertNotNull(query);
    }

    /**
     * 测试查询指标
     */
    @Test
    void query3() throws PrometheusException {
        QueryResponse<? extends Result> query = prometheusService.queryRange("station_system_memory_used_bytes", null, null, 10);
        System.out.println(query);
        Assertions.assertNotNull(query);
    }

    /**
     * 查询标签
     */
    @Test
    void series() throws PrometheusException {
        List<List<Metric>> series = prometheusService.executeSeries("station_system_disk_read_speed{host_address=\"192.168.100.22\"}");
        System.out.println(series);
        Assertions.assertNotNull(series);
    }

    /**
     * 查询标签KEY
     */
    @Test
    void getLabels() throws PrometheusException {
        List<String> labels = prometheusService.getLabels();
        System.out.println(labels);
        Assertions.assertNotNull(labels);
    }

    /**
     * 查询标签值
     */
    @Test
    void getLabelValue() throws PrometheusException {
        List<String> values = prometheusService.getLabelValue("host_address");
        System.out.println(values);
        Assertions.assertNotNull(values);
    }

    /**
     * 查询目标
     */
    @Test
    void getTarget() throws PrometheusException {
        TargetResponse target = prometheusService.getTarget();
        System.out.println(target);
        Assertions.assertNotNull(target);
    }

    /**
     * 获取告警规则
     */
    @Test
    void getRule() throws PrometheusException {
        List<Group> rule = prometheusService.getRule();
        System.out.println(rule);
        Assertions.assertNotNull(rule);
    }

    /**
     * 获取活跃的告警
     */
    @Test
    void getAlerts() throws PrometheusException {
        List<Alert> alerts = prometheusService.getActiveAlert();
        System.out.println(alerts);
        Assertions.assertNotNull(alerts);
    }

    /**
     * 获取告警信息
     */
    @Test
    void getAlertInfo() throws PrometheusException {
        List<AlertInfo> alerts = prometheusService.getAlertInfo();
        System.out.println(alerts);
        Assertions.assertNotNull(alerts);
    }

    /**
     * 新增告警规则
     */
    @Test
    void createAlert() throws PrometheusException {
        List<Group> groups = new ArrayList<>();
        Group group = new Group();
        group.setName("station-exporter-cpu-alert-test");

        Rule rule = new Rule();
        rule.setName("station-exporter-cpu-high-alert-test");
        rule.setQuery("(station_system_cpu_used_C{collector_name=\"station_system_cpu_used\"} / ignoring(collector_name) station_system_cpu_total_C) * 100 > 30");
        rule.setDuration(10);
        rule.setLabels(new ArrayList<>(){{
            add(new Label("severity", "emergency"));
        }});
        rule.setType("alerting");
        rule.setAnnotations(new ArrayList<>(){{
            add(new Annotation("description", "战位: {{ $labels.host_address }},CPU利用率1分钟内大于30%,当前值：{{ $value }}%"));
            add(new Annotation("instance", "{{ $labels.instance }}"));
            add(new Annotation("stationName", "{{ $labels.station_name }}"));
            add(new Annotation("summary", "战位: {{ $labels.host_address }},CPU利用率10秒内大于30%"));
            add(new Annotation("value", "{{ $value }}"));
        }});


        Rule rule2 = new Rule();
        rule2.setName("station-exporter-cpu-high-alert-test2");
        rule2.setQuery("(station_system_cpu_used_C{collector_name=\"station_system_cpu_used\"} / ignoring(collector_name) station_system_cpu_total_C) * 100 > 20");
        rule2.setDuration(10);
        rule2.setLabels(new ArrayList<>(){{
            add(new Label("severity", "emergency"));
        }});
        rule2.setType("alerting");
        rule2.setAnnotations(new ArrayList<>(){{
            add(new Annotation("description", "战位: {{ $labels.host_address }},CPU利用率1分钟内大于20%,当前值：{{ $value }}%"));
            add(new Annotation("instance", "{{ $labels.instance }}"));
            add(new Annotation("stationName", "{{ $labels.station_name }}"));
            add(new Annotation("summary", "战位: {{ $labels.host_address }},CPU利用率10秒内大于20%"));
            add(new Annotation("value", "{{ $value }}"));
        }});


        group.setRules(List.of(rule, rule2));
        group.setFile("test-rule.yml");

        groups.add(group);
        refreshRuleService.createOrUpdateRule(groups);

        System.out.println(JsonUtils.toJson(groups));
        Assertions.assertTrue(true);
    }

    /**
     * 删除告警规则
     */
    @Test
    void deleteAlert() throws PrometheusException {
        List<Group> groups = new ArrayList<>();
        Group group = new Group();
        group.setName("station-exporter-cpu-alert-test");
        Rule rule = new Rule();
        rule.setName("station-exporter-cpu-high-alert-test2");
        group.setRules(List.of(rule));
        group.setFile("test-rule.yml");
        groups.add(group);
        refreshRuleService.deleteRule(groups);
        Assertions.assertTrue(true);
    }

}
