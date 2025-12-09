package cn.ac.iscas.common.mybatis.test.db2.service.impl;

import cn.ac.iscas.common.mybatis.test.db2.mapper.DmTable1Mapper;
import cn.ac.iscas.common.mybatis.test.db2.model.DmTable1;
import cn.ac.iscas.common.mybatis.test.db2.service.DmTable1Service;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/24 13:20
 */
@Service
//@ConditionalOnMybatis
public class DmTable1ServiceImpl extends ServiceImpl<DmTable1Mapper, DmTable1> implements DmTable1Service {
    @Override
    public Page<DmTable1> testPage(int pageNumber, int pageSize) {
        return this.page(new Page<>(pageNumber, pageSize));
    }
}
