-- ----------------------------
-- 1. 用户表 (sys_user) - 新增逻辑删除字段
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user` (
                            `id` int NOT NULL AUTO_INCREMENT COMMENT '用户ID',
                            `username` varchar(50) NOT NULL COMMENT '用户名（登录账号）',
                            `password` varchar(100) NOT NULL COMMENT '密码（加密存储BCrypt）',
                            `nickname` varchar(50) DEFAULT '' COMMENT '用户昵称',
                            `real_name` varchar(50) DEFAULT '' COMMENT '真实姓名',
                            `avatar` varchar(255) DEFAULT '' COMMENT '头像地址',
                            `email` varchar(100) DEFAULT '' COMMENT '邮箱',
                            `phone` varchar(20) DEFAULT '' COMMENT '手机号',
                            `status` tinyint DEFAULT 1 COMMENT '状态 1-正常 0-禁用',
                            `deleted` tinyint DEFAULT 0 COMMENT '逻辑删除 0-未删 1-已删',
                            `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                            `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                            PRIMARY KEY (`id`),
                            UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ----------------------------
-- 2. 角色表 (sys_role) - 新增逻辑删除字段
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role` (
                            `id` int NOT NULL AUTO_INCREMENT COMMENT '角色ID',
                            `role_name` varchar(50) NOT NULL COMMENT '角色名称',
                            `role_code` varchar(50) NOT NULL COMMENT '角色标识（Sa-Token权限标识，如：admin、user）',
                            `description` varchar(255) DEFAULT '' COMMENT '角色描述',
                            `sort` int DEFAULT 0 COMMENT '排序',
                            `status` tinyint DEFAULT 1 COMMENT '状态 1-正常 0-禁用',
                            `deleted` tinyint DEFAULT 0 COMMENT '逻辑删除 0-未删 1-已删',
                            `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                            `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                            PRIMARY KEY (`id`),
                            UNIQUE KEY `uk_role_code` (`role_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色表';

-- ----------------------------
-- 3. 用户-角色关联表 (sys_user_role) - 新增逻辑删除字段
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role` (
                                 `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                 `user_id` int NOT NULL COMMENT '用户ID',
                                 `role_id` int NOT NULL COMMENT '角色ID',
                                 `deleted` tinyint DEFAULT 0 COMMENT '逻辑删除 0-未删 1-已删',
                                 `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                 PRIMARY KEY (`id`),
                                 UNIQUE KEY `uk_user_role` (`user_id`,`role_id`),
                                 KEY `idx_user_id` (`user_id`),
                                 KEY `idx_role_id` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户角色关联表';

-- ----------------------------
-- 4. 菜单表 (sys_menu) - 新增逻辑删除字段
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu` (
                            `id` int NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
                            `parent_id` bigint DEFAULT 0 COMMENT '父菜单ID（0为顶级菜单）',
                            `menu_name` varchar(50) NOT NULL COMMENT '菜单名称',
                            `menu_type` tinyint NOT NULL COMMENT '菜单类型 1-目录 2-菜单 3-按钮',
                            `path` varchar(255) DEFAULT '#' COMMENT '路由路径',
                            `component` varchar(255) DEFAULT '' COMMENT '前端组件路径',
                            `perms` varchar(100) DEFAULT '' COMMENT '权限标识（Sa-Token权限校验用，如：sys:user:list）',
                            `icon` varchar(100) DEFAULT '' COMMENT '菜单图标',
                            `sort` int DEFAULT 0 COMMENT '排序',
                            `status` tinyint DEFAULT 1 COMMENT '状态 1-正常 0-禁用',
                            `deleted` tinyint DEFAULT 0 COMMENT '逻辑删除 0-未删 1-已删',
                            `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                            `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                            PRIMARY KEY (`id`),
                            KEY `idx_parent_id` (`parent_id`),
                            KEY `idx_perms` (`perms`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜单权限表（含目录、菜单、按钮）';

-- ----------------------------
-- 5. 角色-菜单关联表 (sys_role_menu) - 新增逻辑删除字段
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu` (
                                 `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                 `role_id` int NOT NULL COMMENT '角色ID',
                                 `menu_id` int NOT NULL COMMENT '菜单ID（含按钮）',
                                 `deleted` tinyint DEFAULT 0 COMMENT '逻辑删除 0-未删 1-已删',
                                 `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                 PRIMARY KEY (`id`),
                                 UNIQUE KEY `uk_role_menu` (`role_id`,`menu_id`),
                                 KEY `idx_role_id` (`role_id`),
                                 KEY `idx_menu_id` (`menu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色菜单关联表';