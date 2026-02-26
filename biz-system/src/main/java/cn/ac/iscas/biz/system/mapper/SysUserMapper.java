package cn.ac.iscas.biz.system.mapper;

import cn.ac.iscas.biz.system.model.SysUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 用户表 Mapper 接口
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-02-10
 */
public interface SysUserMapper extends BaseMapper<SysUser> {
    int restoreDatas(List<Serializable> ids);
}
