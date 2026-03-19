package cn.ac.iscas.common.mybatis.test.service;

import cn.ac.iscas.common.mybatis.mapper.common.DynamicMapper;
import cn.ac.iscas.common.template.exception.BaseRuntimeException;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/21 11:02
 */
@Service
//@ConditionalOnMybatis
@RequiredArgsConstructor
public class TestTransactionService {

    private final DynamicMapper dynamicMapper;
    private final Db1Service db1Service;
    private final Db2Service db2Service;


    /**
     * 单数据源事务
     * */
    @Transactional(rollbackFor = Exception.class)
    public List<Map<String, Object>> testSingleTransaction() {
        dynamicMapper.insertBySql("insert into dmo_code(name, description) values('test', 'test') ");
        throw new BaseRuntimeException("test single transaction exception");
    }

    /**
     * 多数据源事务
     * */
    @DSTransactional(rollbackFor = Exception.class)
    public void testMultiTransaction() {
        db1Service.testDb1Transaction();
        db2Service.testDb2Transaction();
        throw new BaseRuntimeException("test multi transaction exception");
    }



    @Service
    @DS("db1")
    //@ConditionalOnMybatis
    @RequiredArgsConstructor
    public static class Db1Service {
        private final DynamicMapper dynamicMapper;

        public void testDb1Transaction() {
            dynamicMapper.insertBySql("insert into dmo_code(name, description) values('test2', 'test2') ");
        }
    }

    @Service
    @DS("db2")
    //@ConditionalOnMybatis
    @RequiredArgsConstructor
    public static class Db2Service {
        private final DynamicMapper dynamicMapper;

        public void testDb2Transaction() {
            dynamicMapper.deleteBySql("delete from de_engine where id = 'zzzz'");
        }
    }

}
