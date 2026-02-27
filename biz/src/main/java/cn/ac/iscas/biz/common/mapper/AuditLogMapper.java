package cn.ac.iscas.biz.common.mapper;

import cn.ac.iscas.biz.common.model.AuditLog;
import cn.ac.iscas.common.mybatis.mapper.common.DynamicMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/12 15:37
 */

public interface AuditLogMapper extends DynamicMapper<AuditLog> {

    @Update("CREATE TABLE IF NOT EXISTS ${tableName}_${yyyyMM} LIKE ${tableName}")
    int createAuditLogTable(@Param("tableName") String tableName, @Param("yyyyMM") String yyyyMM);
}
