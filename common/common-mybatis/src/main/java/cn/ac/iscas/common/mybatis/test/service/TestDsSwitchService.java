package cn.ac.iscas.common.mybatis.test.service;

import cn.ac.iscas.common.mybatis.mapper.common.DynamicMapper;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.dynamic.datasource.toolkit.DynamicDataSourceContextHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2025/11/19 19:04
 */
@Service
//@ConditionalOnMybatis
public class TestDsSwitchService {
    @Autowired
    private DynamicMapper dynamicMapper;

    /**
     * 访问第一个数据源
     * */
    @DS("db1")
    public List<Map<String, Object>> getDb1Data(){
        return dynamicMapper.selectBySql("select * from mysql_table1");
    }

    /**
     * 访问第二个数据源
     * */
    @DS("db2")
    public List<Map<String, Object>> getDb2Data(){
        return dynamicMapper.selectBySql("select * from dm_table1");
    }

    /**
     * 访问动态数据源
     * */
    @DS("#datasourceName")
    public List<Map<String, Object>> getDynamicData(String datasourceName){
        return dynamicMapper.selectBySql("select * from dm_table1");
    }

    /**
     * 编程切换数据源
     * */
    public List<Map<String, Object>> getData() {
        try {
            DynamicDataSourceContextHolder.push("db2");
            List<Map<String, Object>> menus1 = dynamicMapper.selectBySql("select * from dm_table1");
            try {
                DynamicDataSourceContextHolder.push("db1");
                List<Map<String, Object>> menus2 = dynamicMapper.selectBySql("select * from mysql_table1");
                menus1.addAll(menus2);
                return menus1;
            } finally {
                DynamicDataSourceContextHolder.poll();
            }
        } finally {
            DynamicDataSourceContextHolder.poll();
        }
    }

}
