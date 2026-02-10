package cn.ac.iscas.biz.business.service;

import cn.dev33.satoken.stp.StpInterface;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2026/2/10 10:39
 */
@Service
//@ConditionalOnMissingBean(StpInterface.class)
public class StpPermissionService implements StpInterface {
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        // 本 list 仅做模拟，实际项目中要根据具体业务逻辑来查询权限
        List<String> list = new ArrayList<String>();
        list.add("101");
        list.add("user:add");
        list.add("user:update");
        list.add("user:get");
        // list.add("user.delete");
        list.add("art:*");
        return list;
    }

    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        // 本 list 仅做模拟，实际项目中要根据具体业务逻辑来查询角色
        List<String> list = new ArrayList<String>();
        list.add("admin");
        list.add("super-admin");
        return list;
    }

}
