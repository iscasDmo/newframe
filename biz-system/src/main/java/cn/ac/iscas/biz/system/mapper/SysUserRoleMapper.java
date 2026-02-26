package cn.ac.iscas.biz.system.mapper;

import cn.ac.iscas.biz.system.model.SysUserRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 用户角色关联表 Mapper 接口
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-02-10
 */
public interface SysUserRoleMapper extends BaseMapper<SysUserRole> {
    int deletePhysicallyByUserId(@Param("userId") int userId);

    void deletePhysicallyByRoleIds(List<Serializable> ids);

    List<SysUserRole> listPhysicallyByUserIds(List<Serializable> ids);

    int restoreDatas(List<Integer> ids);

    List<SysUserRole> listPhysicallyByRoleIds(List<Serializable> ids);
}
