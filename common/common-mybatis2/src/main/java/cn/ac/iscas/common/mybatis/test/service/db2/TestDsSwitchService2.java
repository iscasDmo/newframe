package cn.ac.iscas.common.mybatis.test.service.db2;

import cn.ac.iscas.common.mybatis.mapper.common.DynamicMapper;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2025/11/20 14:10
 */
@Service
public class TestDsSwitchService2 {
    @Autowired
    private DynamicMapper dynamicMapper;

    /**
     * 访问第二个数据源
     * */
    public List<Map<String, Object>> getDb2Data(){
        return dynamicMapper.selectBySql("select * from menu");
    }

}
