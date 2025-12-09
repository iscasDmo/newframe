package cn.ac.iscas.common.mybatis.test.controller;

import cn.ac.iscas.common.mybatis.test.db1.service.TestDsSwitchService1;
import cn.ac.iscas.common.mybatis.test.db2.service.TestDsSwitchService2;
import cn.ac.iscas.common.mybatis.test.service.TestDsSwitchService;
import cn.ac.iscas.common.template.common.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2025/11/19 19:11
 */
@RestController
@RequestMapping("/test/switch-ds")
//@ConditionalOnMybatis
public class TestDsSwitchController {
    @Autowired
    private TestDsSwitchService testDsSwitchService;

    @Autowired
    private TestDsSwitchService1 testDsSwitchService1;
    @Autowired
    private TestDsSwitchService2 testDsSwitchService2;

    /**
     * DS注解访问第一个数据源
     * */
    @GetMapping("/annotation/db1")
    public ResponseEntity<List<Map<String, Object>>> annotationdb1() {
        return ResponseEntity.ok(testDsSwitchService.getDb1Data());
    }

    /**
     * DS注解访问第二个数据源
     * */
    @GetMapping("/annotation/db2")
    public ResponseEntity<List<Map<String, Object>>> annotationdb2() {
        return ResponseEntity.ok(testDsSwitchService.getDb2Data());
    }

    /**
     * DS注解动态传入数据源
     * */
    @GetMapping("/annotation/dynamic")
    public ResponseEntity<List<Map<String, Object>>> annotationDynamic(String datasourceName) {
        return ResponseEntity.ok(testDsSwitchService.getDynamicData(datasourceName));
    }

    /**
     * 使用编程切换数据源
     * */
    @GetMapping("/code")
    public ResponseEntity<List<Map<String, Object>>> code() {
        return ResponseEntity.ok(testDsSwitchService.getData());
    }

    /**
     * 使用配置文件配置的包名切换数据源1
     * */
    @GetMapping("/package/db1")
    public ResponseEntity<List<Map<String, Object>>> packageDb1() {
        return ResponseEntity.ok(testDsSwitchService1.getDb1Data());
    }

    /**
     * 使用配置文件配置的包名切换数据源2
     * */
    @GetMapping("/package/db2")
    public ResponseEntity<List<Map<String, Object>>> packageDb2() {
        return ResponseEntity.ok(testDsSwitchService2.getDb2Data());
    }

}
