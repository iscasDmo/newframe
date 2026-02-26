package cn.ac.iscas.biz.system.mapper;

import cn.ac.iscas.biz.system.model.SysRoleMenu;
import cn.ac.iscas.biz.system.model.SysUserRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 角色菜单关联表 Mapper 接口
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-02-10
 */
public interface SysRoleMenuMapper extends BaseMapper<SysRoleMenu> {
    int deletePhysicallyByMenuIds(List<Integer> menuIds);

    void deletePhysicallyByRoleIds(List<Serializable> ids);

    List<SysRoleMenu> listPhysicallyByMenuIds(List<Serializable> ids);

    int restoreDatas(List<Integer> ids);

    List<SysRoleMenu> listPhysicallyByRoleIds(List<Serializable> ids);
}
