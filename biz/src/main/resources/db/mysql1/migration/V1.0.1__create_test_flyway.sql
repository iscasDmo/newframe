/*
 Navicat Premium Data Transfer

 Source Server         : 101
 Source Server Type    : MySQL
 Source Server Version : 50732
 Source Host           : 172.16.10.101:3306
 Source Schema         : newframe_test2

 Target Server Type    : MySQL
 Target Server Version : 50732
 File Encoding         : 65001

 Date: 27/07/2023 22:17:37
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for test_flyway
-- ----------------------------
DROP TABLE IF EXISTS `test_flyway`;
CREATE TABLE `test_flyway`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;
