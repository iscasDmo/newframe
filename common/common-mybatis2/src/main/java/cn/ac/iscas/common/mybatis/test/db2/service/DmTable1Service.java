package cn.ac.iscas.common.mybatis.test.db2.service;

import cn.ac.iscas.common.mybatis.test.db2.model.DmTable1;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/24 13:20
 */

public interface DmTable1Service extends IService<DmTable1> {
    Page<DmTable1> testPage(int pageNumber, int pageSize);
}
