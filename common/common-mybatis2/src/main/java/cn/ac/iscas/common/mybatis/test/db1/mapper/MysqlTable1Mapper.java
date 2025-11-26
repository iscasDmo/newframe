package cn.ac.iscas.common.mybatis.test.db1.mapper;

import cn.ac.iscas.common.mybatis.mapper.common.DynamicMapper;
import cn.ac.iscas.common.mybatis.test.db1.model.MysqlTable1;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zqw
 * @since 2025-11-21
 */
public interface MysqlTable1Mapper extends DynamicMapper<MysqlTable1> {
        /**
         * 列表所有
         */
        List<MysqlTable1> listAll();
}
