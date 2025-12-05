
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS `mysql_table1`;
CREATE TABLE `mysql_table1`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

INSERT INTO `mysql_table1` VALUES (1, 'xxx');
INSERT INTO `mysql_table1` VALUES (2, 'xxx');

-- ----------------------------
-- Table structure for dynamic_table_name_2025
-- ----------------------------
DROP TABLE IF EXISTS `dynamic_table_name_2025`;
CREATE TABLE `dynamic_table_name_2025`  (
                                            `id` int(11) NOT NULL AUTO_INCREMENT,
                                            `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                            PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for dynamic_table_name_2026
-- ----------------------------
DROP TABLE IF EXISTS `dynamic_table_name_2026`;
CREATE TABLE `dynamic_table_name_2026`  (
                                            `id` int(11) NOT NULL AUTO_INCREMENT,
                                            `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                            PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xxtable_definition
-- ----------------------------
DROP TABLE IF EXISTS `xxtable_definition`;
CREATE TABLE `xxtable_definition`  (
                                       `id` int(11) NOT NULL AUTO_INCREMENT,
                                       `table_identity` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '表名标识',
                                       `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '表名中文',
                                       `table_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '表名(一般与table_identity一致)',
                                       `sql_statement` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'sql语句',
                                       `checkbox` bit(1) NULL DEFAULT b'0' COMMENT '是否有复选框',
                                       `back_info` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '表后的描述信息',
                                       `front_info` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '表前的描述信息',
                                       `view_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '查看方式',
                                       `cell_editable` bit(1) NULL DEFAULT b'0' COMMENT '是否支持单元格内编辑',
                                       `primary_key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '主键字段名，多个逗号分割',
                                       PRIMARY KEY (`id`) USING BTREE,
                                       UNIQUE INDEX `table_identity`(`table_identity`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xxcolumn_definition
-- ----------------------------
DROP TABLE IF EXISTS `xxcolumn_definition`;
CREATE TABLE `xxcolumn_definition`  (
                                        `id` int(11) NOT NULL AUTO_INCREMENT,
                                        `table_identity` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '表名',
                                        `field` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '列名',
                                        `header` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '中文列名',
                                        `seq` int(11) UNSIGNED ZEROFILL NULL DEFAULT 00000000999 COMMENT '序号',
                                        `editable` bit(1) NULL DEFAULT b'1' COMMENT '是否允许编辑',
                                        `sortable` bit(1) NULL DEFAULT b'0' COMMENT '是否可以排序',
                                        `type` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '列类型',
                                        `select_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '下拉列表的URL',
                                        `search` bit(1) NULL DEFAULT b'0' COMMENT '是否可检索',
                                        `search_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '检索方式',
                                        `link` bit(1) NULL DEFAULT b'0',
                                        `addable` bit(1) NULL DEFAULT b'1' COMMENT '是否允许新增',
                                        `hidden` bit(1) NULL DEFAULT b'0' COMMENT '是否在表格中隐藏显示',
                                        `ref_table` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '关联表',
                                        `ref_label_column` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '关联列(对应label)',
                                        `ref_value_column` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '关联列(对应value)',
                                        `options` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '下拉列表的值',
                                        `required` bit(1) NULL DEFAULT b'0' COMMENT '是否必填',
                                        `reg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '正则表达式校验规则',
                                        `min_length` int(11) NULL DEFAULT NULL COMMENT '最小长度',
                                        `max_length` int(11) NULL DEFAULT NULL COMMENT '最大长度',
                                        `distinct_col` bit(1) NULL DEFAULT b'0' COMMENT '是否不允许重复',
                                        PRIMARY KEY (`id`) USING BTREE,
                                        UNIQUE INDEX `table_identity`(`table_identity`, `field`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for mysql_table2
-- ----------------------------
DROP TABLE IF EXISTS `mysql_table2`;
CREATE TABLE `mysql_table2`  (
                                 `id` int(11) NOT NULL AUTO_INCREMENT,
                                 `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                 `age` int(11) NULL DEFAULT NULL,
                                 `children` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
                                 PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;
