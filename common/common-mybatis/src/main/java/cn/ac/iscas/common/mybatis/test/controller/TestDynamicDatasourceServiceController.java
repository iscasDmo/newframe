package cn.ac.iscas.common.mybatis.test.controller;

import cn.ac.iscas.common.mybatis.mapper.common.DynamicMapper;
import cn.ac.iscas.common.mybatis.service.DynamicDatasourceService;
import cn.ac.iscas.common.template.common.ResponseEntity;
import com.baomidou.dynamic.datasource.creator.DataSourceProperty;
import com.baomidou.dynamic.datasource.toolkit.DynamicDataSourceContextHolder;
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
 * @date 2025/11/20 17:42
 */
@RestController
@RequestMapping("/test/dynamic-ds")
//@ConditionalOnMybatis
public class TestDynamicDatasourceServiceController {
    @Autowired
    private DynamicDatasourceService datasourceService;
    @Autowired
    private DynamicMapper dynamicMapper;

    @GetMapping("/addDatasource")
    public ResponseEntity<List<Map<String, Object>>> testAddDatasource() {
        // 测试动态添加一个数据源
        DataSourceProperty dataSourceProperty = new DataSourceProperty();
        dataSourceProperty.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSourceProperty.setUsername("root");
        dataSourceProperty.setPassword("root");
        dataSourceProperty.setUrl("jdbc:mysql://localhost:3306/report");
        datasourceService.addDatasource("test-xxx", dataSourceProperty);
        DynamicDataSourceContextHolder.push("test-xxx");
        try {
            List<Map<String, Object>> maps = dynamicMapper.selectBySql("select * from de_engine");
            return ResponseEntity.ok(maps);
        } finally {
            DynamicDataSourceContextHolder.poll();
        }
    }

    @GetMapping("/removeDatasource")
    public ResponseEntity<Void> testRemoveDatasource() {
        // 测试动态删除一个数据源
        datasourceService.removeDatasource("db2");
        DynamicDataSourceContextHolder.push("db2");
        try {
            List<Map<String, Object>> maps = dynamicMapper.selectBySql("select * from de_engine");
            return ResponseEntity.ok();
        } finally {
            DynamicDataSourceContextHolder.poll();
        }
    }
}
