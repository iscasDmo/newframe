package cn.ac.iscas.biz.system.mapper;

import cn.ac.iscas.biz.system.model.SysMenu;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 菜单权限表（含目录、菜单、按钮） Mapper 接口
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-02-10
 */
public interface SysMenuMapper extends BaseMapper<SysMenu> {
    List<SysMenu> physicallyList();

    int restoreDatas(List<Serializable> ids);
}
