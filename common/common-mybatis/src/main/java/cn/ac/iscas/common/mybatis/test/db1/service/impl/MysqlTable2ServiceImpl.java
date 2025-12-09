package cn.ac.iscas.common.mybatis.test.db1.service.impl;

import cn.ac.iscas.common.mybatis.test.db1.mapper.MysqlTable2Mapper;
import cn.ac.iscas.common.mybatis.test.db1.model.MysqlTable2;
import cn.ac.iscas.common.mybatis.test.db1.service.MysqlTable2Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/4 16:07
 */
@Service
//@ConditionalOnMybatis
public class MysqlTable2ServiceImpl extends ServiceImpl<MysqlTable2Mapper, MysqlTable2> implements MysqlTable2Service {
}
