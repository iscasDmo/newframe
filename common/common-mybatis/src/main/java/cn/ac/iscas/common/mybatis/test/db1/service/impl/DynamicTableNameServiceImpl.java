package cn.ac.iscas.common.mybatis.test.db1.service.impl;

import cn.ac.iscas.common.mybatis.test.db1.mapper.DynamicTableNameMapper;
import cn.ac.iscas.common.mybatis.test.db1.model.DynamicTableName;
import cn.ac.iscas.common.mybatis.test.db1.service.DynamicTableNameService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/25 14:14
 */
@Service
//@ConditionalOnMybatis
public class DynamicTableNameServiceImpl extends ServiceImpl<DynamicTableNameMapper, DynamicTableName> implements DynamicTableNameService {
}
