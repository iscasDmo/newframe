package cn.ac.iscas.common.mybatis.test.db1.service;

import cn.ac.iscas.common.mybatis.test.db1.model.MysqlTable1;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zqw
 * @since 2025-11-21
 */
public interface MysqlTable1Service extends IService<MysqlTable1> {
    List<MysqlTable1> listAll();
}
