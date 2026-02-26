package cn.ac.iscas.biz.system.mapper;

import cn.ac.iscas.biz.system.model.SysRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 角色表 Mapper 接口
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-02-10
 */
public interface SysRoleMapper extends BaseMapper<SysRole> {
    int restoreDatas(List<Serializable> ids);
}
