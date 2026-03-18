package cn.ac.iscas.biz.system.boot;

import cn.ac.iscas.biz.system.consts.UserPermissions;
import cn.ac.iscas.biz.system.model.SysRole;
import cn.ac.iscas.biz.system.model.SysUser;
import cn.ac.iscas.biz.system.model.SysUserRole;
import cn.ac.iscas.biz.system.service.SysRoleService;
import cn.ac.iscas.biz.system.service.SysUserRoleService;
import cn.ac.iscas.biz.system.service.SysUserService;
import cn.ac.iscas.common.security.tools.BCryptUtils;
import cn.ac.iscas.common.web.service.RedissonService;
import cn.ac.iscas.common.web.util.SpringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *

 * @author zhuquanwen
 * @date 2026/2/10 14:27
 */
@Component
@RequiredArgsConstructor
public class InitUserPermissionCommandLine implements CommandLineRunner {
    private final SysUserService userService;
    private final SysRoleService roleService;
    private final SysUserRoleService userRoleService;
    Pattern pwdRegex = Pattern.compile("ENC\\((.+)\\)");
    private RedissonService redissonService;


    @Value("${sa-token.super-pwd}")
    private String superPwd;

    @Override
    public void run(String... args) {
        this.redissonService = SpringUtils.getApplicationContext()
                .getBeanProvider(RedissonService.class)
                .getIfAvailable();

        // 初始化角色
        initRoles();
        // 初始化用户
        initUsers();
        // 初始化用户-角色关联
        initUserRoles();
    }

    private void initUserRoles() {
        String lockKey = "lock:user:role:init";
        try {
            if (redissonService != null) {
                // 如果是分布式环境，加锁
                redissonService.getLock(lockKey).lock();
            }
            // 初始化超级管理员用户
            LambdaQueryWrapper<SysUser> userWrapper = Wrappers.lambdaQuery(SysUser.class)
                    .eq(SysUser::getUsername, UserPermissions.USER_NAME_ADMIN);
            List<SysUser> superUsers = userService.list(userWrapper);

            LambdaQueryWrapper<SysRole> roleWrapper = Wrappers.lambdaQuery(SysRole.class)
                    .eq(SysRole::getRoleCode, UserPermissions.ROLE_CODE_SUPER_ADMIN);
            List<SysRole> superRoles = roleService.list(roleWrapper);
            if (superUsers.isEmpty() || superRoles.isEmpty()) {
                return;
            }
            LambdaQueryWrapper<SysUserRole> userRoleWrapper = Wrappers.lambdaQuery(SysUserRole.class)
                    .eq(SysUserRole::getUserId, superUsers.getFirst().getId())
                    .eq(SysUserRole::getRoleId, superRoles.getFirst().getId());
            List<SysUserRole> userRoles = userRoleService.list(userRoleWrapper);
            if (userRoles.isEmpty()) {
                SysUser sysUser = superUsers.getFirst();
                SysRole sysRole = superRoles.getFirst();
                SysUserRole sysUserRole = new SysUserRole();
                sysUserRole.setUserId(sysUser.getId());
                sysUserRole.setRoleId(sysRole.getId());
                userRoleService.save(sysUserRole);
            }
        } finally {
            if (redissonService != null) {
                redissonService.unlock(lockKey);
            }
        }
    }

    private void initUsers() {
        String lockKey = "lock:user:super:init";
        try {
            if (redissonService != null) {
                // 如果是分布式环境，加锁
                redissonService.getLock(lockKey).lock();
            }
            // 初始化超级管理员用户
            LambdaQueryWrapper<SysUser> wrapper = Wrappers.lambdaQuery(SysUser.class)
                    .eq(SysUser::getUsername, UserPermissions.USER_NAME_ADMIN);
            List<SysUser> superUsers = userService.list(wrapper);
            if (superUsers.isEmpty()) {
                // 如果不存在超级管理员用户，添加它
                SysUser sysUser = new SysUser();
                sysUser.setUsername(UserPermissions.USER_NAME_ADMIN);
                // 处理密码
                String userPwdAdmin = superPwd;
                Matcher matcher = pwdRegex.matcher(userPwdAdmin);
                if (matcher.find()) {
                    userPwdAdmin = matcher.group(1);
                }
                // 密码加密存储
                String gensalt = BCryptUtils.gensalt(10, new SecureRandom());
                String hashpw = BCryptUtils.hashpw(userPwdAdmin, gensalt);
                sysUser.setPassword(hashpw);
                userService.save(sysUser);
            }
            // todo 初始化其他用户......
        } finally {
            if (redissonService != null) {
                redissonService.unlock(lockKey);
            }
        }
    }

    private void initRoles() {
        String lockKey = "lock:role:super:init";
        try {
            if (redissonService != null) {
                // 如果是分布式环境，加锁
                redissonService.getLock(lockKey).lock();
            }
            // 初始化超级管理员角色
            LambdaQueryWrapper<SysRole> wrapper = Wrappers.lambdaQuery(SysRole.class)
                    .eq(SysRole::getRoleCode, UserPermissions.ROLE_CODE_SUPER_ADMIN);
            List<SysRole> superRoles = roleService.list(wrapper);
            if (superRoles.isEmpty()) {
                // 如果不存在超级管理员角色，添加它
                SysRole sysRole = new SysRole();
                sysRole.setRoleCode(UserPermissions.ROLE_CODE_SUPER_ADMIN);
                sysRole.setRoleName(UserPermissions.ROLE_NAME_SUPER_ADMIN);
                sysRole.setDescription("超级管理员角色");
                sysRole.setSort(1);
                roleService.save(sysRole);
            }
            // todo 初始化其他角色......
        } finally {
            if (redissonService != null) {
                redissonService.unlock(lockKey);
            }
        }
    }
}
