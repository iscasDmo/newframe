package cn.ac.iscas.common.mybatis.test.db1.service.impl;

import cn.ac.iscas.common.mybatis.test.db1.mapper.MysqlTable1Mapper;
import cn.ac.iscas.common.mybatis.test.db1.model.MysqlTable1;
import cn.ac.iscas.common.mybatis.test.db1.service.MysqlTable1Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author zqw
 * @since 2025-11-21
 */
@Service
//@ConditionalOnMybatis
public class MysqlTable1ServiceImpl extends ServiceImpl<MysqlTable1Mapper, MysqlTable1> implements MysqlTable1Service {
    @Override
    public List<MysqlTable1> listAll() {
        return baseMapper.listAll();
    }
}
