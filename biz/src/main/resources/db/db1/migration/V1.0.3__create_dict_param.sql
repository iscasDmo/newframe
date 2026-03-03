DROP TABLE IF EXISTS `sys_param`;
CREATE TABLE `sys_param`  (
                              `id` int(11) NOT NULL AUTO_INCREMENT,
                              `param_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                              `param_key` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                              `param_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                              `param_type` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '业务类',
                              `create_by` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                              `create_time` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                              `update_by` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                              `update_time` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                              `param_desc` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                              PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_param
-- ----------------------------
INSERT INTO `sys_param` VALUES (1, '系统监控-访问日志-保留时长', 'sys.log.holdPeriod', '1d', '系统类', 'admin', '2023-02-26 10:51:57', 'unknown', '2023-02-26 14:43:18', '根据该参数清除之前的访问日志数据');
INSERT INTO `sys_param` VALUES (5, '系统监控-测试', 'sys.test.a', 'test', '系统类', 'test', '2023-02-26 15:31:33', 'admin', '2023-03-05 10:37:19', '根据该参数清除之前的访问日志数据');
INSERT INTO `sys_param` VALUES (6, '系统监控-访问日志-hello', 'sys.test.aaa', 'hello iscas', '业务类', '张三', '2023-03-01 10:18:48', 'unknown', '2023-03-01 13:42:13', 'hello world');
INSERT INTO `sys_param` VALUES (10, '测试数据', '12222', '12', '业务类', '张三', '2023-03-05 14:02:57', 'unknown', '2023-03-05 14:03:03', '111');
INSERT INTO `sys_param` VALUES (12, '测试数据2', 'kkk', 'vvv', '业务类', '王五', '2023-05-17 12:04:06', NULL, NULL, 'descddd');
INSERT INTO `sys_param` VALUES (13, 'test3', 'test3', 'test3', '业务类', '李一', '2023-05-18 19:22:21', NULL, NULL, NULL);
INSERT INTO `sys_param` VALUES (14, 'test3', 'test3', 'test3', '业务类', '李一', '2023-05-19 20:36:16', NULL, NULL, NULL);

DROP TABLE IF EXISTS `sys_dict_type`;
CREATE TABLE `sys_dict_type`  (
                                  `id` int(11) NOT NULL AUTO_INCREMENT,
                                  `dict_type` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '业务类',
                                  `dict_data_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                  `dict_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                  `dict_desc` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                  `create_time` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                  `create_by` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                  `update_time` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                  `update_by` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO `sys_dict_type` VALUES (1, '系统类', 'enum_test', '枚举测试', '测试枚举更新测试', '2021-03-01 17:29:29', 'unknown', '2021-03-01 17:31:06', 'unknown');
INSERT INTO `sys_dict_type` VALUES (2, '业务类', 'user_status', '用户状态', '', '2021-03-05 12:12:03', 'admin', '2021-03-05 14:55:11', 'unknown');
INSERT INTO `sys_dict_type` VALUES (5, '业务类', 'module', '所属模块', '描述所有zm子系统包含的模块', '2021-09-06 14:06:35', 'admin', NULL, NULL);

DROP TABLE IF EXISTS `sys_dict_item`;
CREATE TABLE `sys_dict_item`  (
                                  `id` int(11) NOT NULL AUTO_INCREMENT,
                                  `dict_data_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                  `dict_data_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                  `dict_data_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                  `dict_data_desc` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                  `create_time` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                  `create_by` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                  `update_time` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                  `update_by` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 17 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dict_item
-- ----------------------------
INSERT INTO `sys_dict_item` VALUES (1, 'enum_test', '0', '无效', '无效状态11', '2021-03-01 17:40:24', 'unknown', '2021-03-05 11:09:53', 'unknown');
INSERT INTO `sys_dict_item` VALUES (2, 'enum_test', '1', '有效', '有效状态', '2021-03-01 17:40:24', 'unknown', '', '');
INSERT INTO `sys_dict_item` VALUES (4, 'user_status', '0', '无效', '无效用户', NULL, NULL, '2021-03-05 14:55:26', 'unknown');
INSERT INTO `sys_dict_item` VALUES (5, 'user_status', '1', '有效', '有效用户', NULL, NULL, NULL, NULL);
INSERT INTO `sys_dict_item` VALUES (6, 'enum_test', '12', '1', '1', '2021-03-05 14:21:39', 'unknown', '2021-03-05 14:26:23', 'unknown');
INSERT INTO `sys_dict_item` VALUES (7, 'enum_test', '1', '1', '1', '2021-03-05 14:23:58', 'unknown', '2021-03-05 16:02:07', 'unknown');
INSERT INTO `sys_dict_item` VALUES (9, 'enum_test', '3', '1', '3', '2021-03-05 15:29:40', 'unknown', '2021-03-05 16:01:59', 'unknown');
INSERT INTO `sys_dict_item` VALUES (10, 'enum_test', '4', '4', '4', '2021-03-05 16:07:26', 'unknown', NULL, NULL);
INSERT INTO `sys_dict_item` VALUES (11, 'enum_test', '5', '5', '5', '2021-03-05 16:07:40', 'unknown', NULL, NULL);
INSERT INTO `sys_dict_item` VALUES (14, NULL, NULL, NULL, NULL, '2022-03-22 08:53:47', 'unknown', NULL, NULL);
INSERT INTO `sys_dict_item` VALUES (15, 'enum_test', '8', '88', NULL, '2022-03-22 08:55:07', 'unknown', NULL, NULL);


INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (20, 1, '参数管理', 2, '/system-manage/param-manage', 'canshuguanli', 'sys:param:manage', '', 0, 1, 0, '2026-03-03 15:46:07', '2026-03-03 15:46:35');
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (21, 1, '字典管理', 2, '/system-manage/dict-manage', 'zidianguanli', 'sys:dict:manage', '', 0, 1, 0, '2026-03-03 15:46:48', '2026-03-03 15:47:06');
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (22, 1, '字典数据项管理', 2, '/system-manage/dict-item-manage', 'zidianxiangguanli', 'sys:dict-item:manage', '', 0, 1, 0, '2026-03-03 15:47:17', '2026-03-03 15:47:39');
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (23, 1, '审计日志管理', 2, '/system-manage/audit-log-manage', 'shenjirizhiguanli', 'sys:audit-log:manage', '', 0, 1, 0, '2026-03-03 15:47:52', '2026-03-03 15:48:17');
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (24, 21, '查询字典', 3, '', '', 'sys:dict:search', '', 0, 1, 0, '2026-03-03 15:49:02', '2026-03-03 15:49:02');
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (25, 21, '新增字典', 3, '#', '', 'sys:dict:insert', '', 0, 1, 0, '2026-03-03 15:49:21', '2026-03-03 15:49:21');
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (26, 21, '修改字典', 3, '', '', 'sys:dict:update', '', 0, 1, 0, '2026-03-03 15:49:40', '2026-03-03 15:49:40');
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (27, 21, '删除字典', 3, '', '', 'sys:dict:del', '', 0, 1, 0, '2026-03-03 15:49:57', '2026-03-03 15:49:57');
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (28, 22, '查询字典数据项', 3, '', '', 'sys:dict-item:search', '', 0, 1, 0, '2026-03-03 15:50:19', '2026-03-03 15:50:19');
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (29, 22, '新增字典数据项', 3, '', '', 'sys:dict-item:insert', '', 0, 1, 0, '2026-03-03 15:50:41', '2026-03-03 15:50:41');
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (30, 22, '修改字典数据项', 3, '', '', 'sys:dict-item:update', '', 0, 1, 0, '2026-03-03 15:50:58', '2026-03-03 15:50:58');
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (31, 22, '删除字典数据项', 3, '', '', 'sys:dict-item:del', '', 0, 1, 0, '2026-03-03 15:51:20', '2026-03-03 15:51:20');
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (32, 20, '查询参数', 3, '', '', 'sys:param:search', '', 0, 1, 0, '2026-03-03 15:51:54', '2026-03-03 15:51:54');
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (33, 20, '新增参数', 3, '', '', 'sys:param:insert', '', 0, 1, 0, '2026-03-03 15:52:13', '2026-03-03 15:52:13');
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (34, 20, '修改参数', 3, '', '', 'sys:param:update', '', 0, 1, 0, '2026-03-03 15:52:36', '2026-03-03 15:52:36');
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (35, 20, '删除参数', 3, '', '', 'sys:param:del', '', 0, 1, 0, '2026-03-03 15:52:56', '2026-03-03 15:52:56');
INSERT INTO `sys_menu` (`id`, `parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`, `status`, `deleted`, `create_time`, `update_time`) VALUES (36, 23, '查询审计日志', 3, '', '', 'sys:audit-log:search', '', 0, 1, 0, '2026-03-03 15:53:27', '2026-03-03 15:53:27');
