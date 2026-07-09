-- =============================================================================
-- 肇新合同管理系统（开源版） - 数据库初始化脚本
-- Zhaoxin Contract Management System (Open Source) - Database Init Script
--
-- Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
-- 官网 / Website: http://zhaoxinms.com
--
-- 说明 / Notes:
--   1. 本脚本由 Navicat 从 v0.9 数据库导出，包含全部建表语句与基础数据。
--      This script (exported by Navicat from the schema) contains all
--      table definitions and seed/initial data.
--   2. 表分组 / Table groups:
--        - act_*        : Activiti / 自研流程引擎相关表（工作流）
--        - conf_*       : 合同基础配置（项目、相对方、签约主体、印章、档案等）
--        - contract_*   : 合同核心业务（草拟、审批、用印、变更、归档、借阅等）
--        - template_*   : 合同模板 / 条款库 / 要素库
--        - form / form_*: 动态表单
--        - notify_*     : 消息通知（公告、短信、模板、计划）
--        - sync_*       : 第三方组织/账号同步
--        - sys_*        : 系统管理（用户、角色、菜单、字典、租户、日志、OSS 等）
--        - gen_*        : 代码生成器
--        - xxl_job_*    : XXL-JOB 分布式任务调度
--   3. 使用前请先创建数据库（默认字符集 utf8mb4）：
--        CREATE DATABASE `zxcm` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
--      然后在该库下导入本脚本。详见 docs/数据库初始化.md。
--   4. 默认超级管理员 / Default super admin:
--        账号 username: zxcmAdmin    密码 password: 见 docs/数据库初始化.md（首次登录请立即修改）
--   5. 安全提示：脚本内置数据仅为演示/初始化用途，正式环境请清理演示数据
--      （可使用 zxcm_truncate.sql）并修改默认账号、密码与密钥。
--   6. 字段注释：建表语句中部分业务字段缺失或含义不清的注释，已在脚本末尾的
--      "字段注释修复 / 补全" 段统一补全/修正（一次导入即生效，无需额外脚本）。
-- =============================================================================

/*
 Navicat Premium Data Transfer

 Source Server         : 本地数据库
 Source Server Type    : MySQL
 Source Server Version : 80029
 Source Host           : localhost:3306
 Source Schema         : zxcm

 Target Server Type    : MySQL
 Target Server Version : 80029
 File Encoding         : 65001

 Date: 03/09/2024 11:33:55
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for act_designer
-- ----------------------------
DROP TABLE IF EXISTS `act_designer`;
CREATE TABLE `act_designer`  (
  `ID` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '自然主键',
  `EN_CODE` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '流程编码',
  `FULL_NAME` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '流程名称',
  `TYPE` decimal(11, 0) NULL DEFAULT NULL COMMENT '流程类型',
  `CATEGORY` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '流程分类',
  `ICON` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图标',
  `ICON_BACKGROUND` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `JSON` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '流程模板',
  `DESCRIPTION` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '描述',
  `SORT_CODE` decimal(20, 0) NULL DEFAULT NULL COMMENT '排序码',
  `ENABLED_MARK` decimal(11, 0) NULL DEFAULT NULL COMMENT '有效标志',
  `CREATOR_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `CREATOR_USER_ID` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `LAST_MODIFY_TIME` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  `LAST_MODIFY_USER_ID` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `DELETE_MARK` decimal(11, 0) NULL DEFAULT NULL COMMENT '删除标志',
  `DELETE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '删除时间',
  `DELETE_USER_ID` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `TENANT_ID` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '流程引擎' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of act_designer
-- ----------------------------
INSERT INTO `act_designer` VALUES ('1698904218336776194', 'swhtsp', '通用审批流', 0, 'audit', 'el-icon-platform-eleme', 'rgb(211,82,70)', '{\"basicSetting\":{\"flowName\":\"通用审批流\",\"flowIcon\":\"el-icon-platform-eleme\",\"flowIconBackground\":\"rgb(211,82,70)\",\"flowGroup\":\"audit\",\"flowRemark\":null,\"sortCode\":0,\"flowEnabledMark\":0,\"flowCode\":\"swhtsp\",\"id\":\"1698904218336776194\"},\"processData\":{\"type\":\"start\",\"content\":\"所有人\",\"properties\":{\"formOperates\":[],\"initiator\":\"all\",\"title\":\"发起人\"},\"nodeId\":\"RYOnqwE\",\"prevId\":null,\"childNode\":{\"childNode\":{\"childNode\":{\"childNode\":null,\"conditionNodes\":null,\"content\":\"管理员\",\"nodeId\":\"vEeRzUG\",\"outerNodeId\":null,\"prevId\":\"dYkLwOG\",\"properties\":{\"addTask\":false,\"approverRoles\":[],\"approvers\":[{\"children\":null,\"hasChildren\":null,\"icon\":\"icon-ym icon-ym-tree-user2\",\"id\":\"zxcmAdmin\",\"name\":\"管理员\",\"parentId\":\"dept1810908835008000002\",\"type\":\"user\"}],\"assigneeType\":\"user\",\"autoAudit\":[],\"customCopy\":false,\"expression\":\"\",\"formOperates\":[],\"optionalMultiUser\":\"orSign\",\"rejectConfig\":\"\",\"rejectNodeName\":\"\",\"title\":\"总经理审批\",\"isCustomCopy\":false},\"type\":\"approver\"},\"conditionNodes\":null,\"content\":\"发起人\",\"nodeId\":\"dYkLwOG\",\"outerNodeId\":null,\"prevId\":\"IekuExF\",\"properties\":{\"addTask\":false,\"approverRoles\":[],\"approvers\":[],\"assigneeType\":\"myself\",\"autoAudit\":[\"sameToLast\"],\"customCopy\":false,\"expression\":\"\",\"formOperates\":[],\"optionalMultiUser\":\"orSign\",\"rejectConfig\":\"\",\"rejectNodeName\":\"合同修订\",\"title\":\"审批人\",\"isCustomCopy\":false},\"type\":\"approver\"},\"conditionNodes\":null,\"content\":\"发起人\",\"nodeId\":\"IekuExF\",\"outerNodeId\":null,\"prevId\":\"RYOnqwE\",\"properties\":{\"addTask\":false,\"approverRoles\":[],\"approvers\":[],\"assigneeType\":\"myself\",\"autoAudit\":[\"sameToLast\"],\"customCopy\":false,\"expression\":\"\",\"formOperates\":[],\"optionalMultiUser\":\"orSign\",\"rejectConfig\":\"\",\"rejectNodeName\":\"\",\"title\":\"合同修订\",\"isCustomCopy\":false},\"type\":\"approver\"},\"conditionNodes\":null}}', NULL, 0, 0, '2023-09-05 11:41:44', '1', '2024-08-12 09:17:37', '1', NULL, NULL, NULL, '00000000');
INSERT INTO `act_designer` VALUES ('1698904218336776195', 'swhtbg', '通用变更流', 0, 'change', 'el-icon-platform-eleme', 'rgb(211,82,70)', '{\"basicSetting\":{\"flowName\":\"通用变更流\",\"flowIcon\":\"el-icon-platform-eleme\",\"flowIconBackground\":\"rgb(211,82,70)\",\"flowGroup\":\"change\",\"flowRemark\":null,\"sortCode\":0,\"flowEnabledMark\":0,\"flowCode\":\"swhtbg\",\"id\":\"1698904218336776195\"},\"processData\":{\"type\":\"start\",\"content\":\"所有人\",\"properties\":{\"formOperates\":[],\"initiator\":\"all\",\"title\":\"发起人\"},\"nodeId\":\"RYOnqwE\",\"prevId\":null,\"childNode\":{\"childNode\":{\"childNode\":null,\"conditionNodes\":null,\"content\":\"管理员,超级管理员\",\"nodeId\":\"zGsgdWG\",\"outerNodeId\":null,\"prevId\":\"xXOnqwE\",\"properties\":{\"addTask\":false,\"approverRoles\":[],\"approvers\":[{\"id\":\"zxcmAdmin\",\"parentId\":\"dept1810908834483712002\",\"name\":\"管理员\",\"hasChildren\":null,\"type\":\"user\",\"icon\":\"icon-ym icon-ym-tree-user2\",\"children\":null},{\"id\":\"zxcmAdmin\",\"parentId\":\"dept1810908835008000002\",\"name\":\"超级管理员\",\"hasChildren\":null,\"type\":\"user\",\"icon\":\"icon-ym icon-ym-tree-user2\",\"children\":null}],\"assigneeType\":\"user\",\"autoAudit\":[],\"customCopy\":false,\"expression\":\"\",\"formOperates\":[],\"optionalMultiUser\":\"orSign\",\"rejectConfig\":\"\",\"rejectNodeName\":\"\",\"title\":\"完成审批\",\"isCustomCopy\":false},\"type\":\"approver\"},\"conditionNodes\":null,\"content\":\"发起人\",\"nodeId\":\"xXOnqwE\",\"outerNodeId\":null,\"prevId\":\"RYOnqwE\",\"properties\":{\"addTask\":false,\"approverRoles\":[],\"approvers\":[],\"assigneeType\":\"myself\",\"autoAudit\":null,\"customCopy\":false,\"expression\":\"\",\"formOperates\":[],\"optionalMultiUser\":\"orSign\",\"rejectConfig\":\"0\",\"rejectNodeName\":\"\",\"title\":\"合同修订\"},\"type\":\"approver\"},\"conditionNodes\":null}}', NULL, 0, 0, '2023-09-05 11:41:44', '1', '2024-08-20 09:21:51', '1', NULL, NULL, NULL, '00000000');

-- ----------------------------
-- Table structure for act_evt_log
-- ----------------------------
DROP TABLE IF EXISTS `act_evt_log`;
CREATE TABLE `act_evt_log`  (
  `LOG_NR_` bigint NOT NULL AUTO_INCREMENT,
  `TYPE_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_DEF_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `EXECUTION_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TASK_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TIME_STAMP_` timestamp(3) NOT NULL,
  `USER_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DATA_` longblob NULL,
  `LOCK_OWNER_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `LOCK_TIME_` timestamp(3) NULL DEFAULT NULL,
  `IS_PROCESSED_` tinyint NULL DEFAULT 0,
  PRIMARY KEY (`LOG_NR_`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_evt_log
-- ----------------------------

-- ----------------------------
-- Table structure for act_ge_bytearray
-- ----------------------------
DROP TABLE IF EXISTS `act_ge_bytearray`;
CREATE TABLE `act_ge_bytearray`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `REV_` int NULL DEFAULT NULL,
  `NAME_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DEPLOYMENT_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `BYTES_` longblob NULL,
  `GENERATED_` tinyint NULL DEFAULT NULL,
  PRIMARY KEY (`ID_`) USING BTREE,
  INDEX `ACT_FK_BYTEARR_DEPL`(`DEPLOYMENT_ID_`) USING BTREE,
  CONSTRAINT `ACT_FK_BYTEARR_DEPL` FOREIGN KEY (`DEPLOYMENT_ID_`) REFERENCES `act_re_deployment` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_ge_bytearray
-- ----------------------------

-- ----------------------------
-- Table structure for act_ge_property
-- ----------------------------
DROP TABLE IF EXISTS `act_ge_property`;
CREATE TABLE `act_ge_property`  (
  `NAME_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `VALUE_` varchar(300) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `REV_` int NULL DEFAULT NULL,
  PRIMARY KEY (`NAME_`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_ge_property
-- ----------------------------
INSERT INTO `act_ge_property` VALUES ('cfg.execution-related-entities-count', 'false', 1);
INSERT INTO `act_ge_property` VALUES ('next.dbid', '1', 1);
INSERT INTO `act_ge_property` VALUES ('schema.history', 'create(6.0.0.4)', 1);
INSERT INTO `act_ge_property` VALUES ('schema.version', '6.0.0.4', 1);

-- ----------------------------
-- Table structure for act_hi_actinst
-- ----------------------------
DROP TABLE IF EXISTS `act_hi_actinst`;
CREATE TABLE `act_hi_actinst`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `PROC_DEF_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `PROC_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `EXECUTION_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `ACT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `TASK_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `CALL_PROC_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `ACT_NAME_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `ACT_TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `ASSIGNEE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `START_TIME_` datetime(3) NOT NULL,
  `END_TIME_` datetime(3) NULL DEFAULT NULL,
  `DURATION_` bigint NULL DEFAULT NULL,
  `DELETE_REASON_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TENANT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT '',
  PRIMARY KEY (`ID_`) USING BTREE,
  INDEX `ACT_IDX_HI_ACT_INST_START`(`START_TIME_`) USING BTREE,
  INDEX `ACT_IDX_HI_ACT_INST_END`(`END_TIME_`) USING BTREE,
  INDEX `ACT_IDX_HI_ACT_INST_PROCINST`(`PROC_INST_ID_`, `ACT_ID_`) USING BTREE,
  INDEX `ACT_IDX_HI_ACT_INST_EXEC`(`EXECUTION_ID_`, `ACT_ID_`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_hi_actinst
-- ----------------------------

-- ----------------------------
-- Table structure for act_hi_attachment
-- ----------------------------
DROP TABLE IF EXISTS `act_hi_attachment`;
CREATE TABLE `act_hi_attachment`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `REV_` int NULL DEFAULT NULL,
  `USER_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `NAME_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DESCRIPTION_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TASK_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `URL_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `CONTENT_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TIME_` datetime(3) NULL DEFAULT NULL,
  PRIMARY KEY (`ID_`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_hi_attachment
-- ----------------------------

-- ----------------------------
-- Table structure for act_hi_comment
-- ----------------------------
DROP TABLE IF EXISTS `act_hi_comment`;
CREATE TABLE `act_hi_comment`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TIME_` datetime(3) NOT NULL,
  `USER_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TASK_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `ACTION_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `MESSAGE_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `FULL_MSG_` longblob NULL,
  PRIMARY KEY (`ID_`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_hi_comment
-- ----------------------------

-- ----------------------------
-- Table structure for act_hi_detail
-- ----------------------------
DROP TABLE IF EXISTS `act_hi_detail`;
CREATE TABLE `act_hi_detail`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `PROC_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `EXECUTION_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TASK_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `ACT_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `NAME_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `VAR_TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `REV_` int NULL DEFAULT NULL,
  `TIME_` datetime(3) NOT NULL,
  `BYTEARRAY_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DOUBLE_` double NULL DEFAULT NULL,
  `LONG_` bigint NULL DEFAULT NULL,
  `TEXT_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TEXT2_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  PRIMARY KEY (`ID_`) USING BTREE,
  INDEX `ACT_IDX_HI_DETAIL_PROC_INST`(`PROC_INST_ID_`) USING BTREE,
  INDEX `ACT_IDX_HI_DETAIL_ACT_INST`(`ACT_INST_ID_`) USING BTREE,
  INDEX `ACT_IDX_HI_DETAIL_TIME`(`TIME_`) USING BTREE,
  INDEX `ACT_IDX_HI_DETAIL_NAME`(`NAME_`) USING BTREE,
  INDEX `ACT_IDX_HI_DETAIL_TASK_ID`(`TASK_ID_`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_hi_detail
-- ----------------------------

-- ----------------------------
-- Table structure for act_hi_identitylink
-- ----------------------------
DROP TABLE IF EXISTS `act_hi_identitylink`;
CREATE TABLE `act_hi_identitylink`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `GROUP_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `USER_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TASK_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  PRIMARY KEY (`ID_`) USING BTREE,
  INDEX `ACT_IDX_HI_IDENT_LNK_USER`(`USER_ID_`) USING BTREE,
  INDEX `ACT_IDX_HI_IDENT_LNK_TASK`(`TASK_ID_`) USING BTREE,
  INDEX `ACT_IDX_HI_IDENT_LNK_PROCINST`(`PROC_INST_ID_`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_hi_identitylink
-- ----------------------------

-- ----------------------------
-- Table structure for act_hi_procinst
-- ----------------------------
DROP TABLE IF EXISTS `act_hi_procinst`;
CREATE TABLE `act_hi_procinst`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `PROC_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `BUSINESS_KEY_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_DEF_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `START_TIME_` datetime(3) NOT NULL,
  `END_TIME_` datetime(3) NULL DEFAULT NULL,
  `DURATION_` bigint NULL DEFAULT NULL,
  `START_USER_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `START_ACT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `END_ACT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `SUPER_PROCESS_INSTANCE_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DELETE_REASON_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TENANT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT '',
  `NAME_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  PRIMARY KEY (`ID_`) USING BTREE,
  UNIQUE INDEX `PROC_INST_ID_`(`PROC_INST_ID_`) USING BTREE,
  INDEX `ACT_IDX_HI_PRO_INST_END`(`END_TIME_`) USING BTREE,
  INDEX `ACT_IDX_HI_PRO_I_BUSKEY`(`BUSINESS_KEY_`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_hi_procinst
-- ----------------------------

-- ----------------------------
-- Table structure for act_hi_taskinst
-- ----------------------------
DROP TABLE IF EXISTS `act_hi_taskinst`;
CREATE TABLE `act_hi_taskinst`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `PROC_DEF_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TASK_DEF_KEY_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `EXECUTION_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `NAME_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PARENT_TASK_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DESCRIPTION_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `OWNER_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `ASSIGNEE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `START_TIME_` datetime(3) NOT NULL,
  `CLAIM_TIME_` datetime(3) NULL DEFAULT NULL,
  `END_TIME_` datetime(3) NULL DEFAULT NULL,
  `DURATION_` bigint NULL DEFAULT NULL,
  `DELETE_REASON_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PRIORITY_` int NULL DEFAULT NULL,
  `DUE_DATE_` datetime(3) NULL DEFAULT NULL,
  `FORM_KEY_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `CATEGORY_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TENANT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT '',
  PRIMARY KEY (`ID_`) USING BTREE,
  INDEX `ACT_IDX_HI_TASK_INST_PROCINST`(`PROC_INST_ID_`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_hi_taskinst
-- ----------------------------

-- ----------------------------
-- Table structure for act_hi_varinst
-- ----------------------------
DROP TABLE IF EXISTS `act_hi_varinst`;
CREATE TABLE `act_hi_varinst`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `PROC_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `EXECUTION_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TASK_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `NAME_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `VAR_TYPE_` varchar(100) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `REV_` int NULL DEFAULT NULL,
  `BYTEARRAY_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DOUBLE_` double NULL DEFAULT NULL,
  `LONG_` bigint NULL DEFAULT NULL,
  `TEXT_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TEXT2_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `CREATE_TIME_` datetime(3) NULL DEFAULT NULL,
  `LAST_UPDATED_TIME_` datetime(3) NULL DEFAULT NULL,
  PRIMARY KEY (`ID_`) USING BTREE,
  INDEX `ACT_IDX_HI_PROCVAR_PROC_INST`(`PROC_INST_ID_`) USING BTREE,
  INDEX `ACT_IDX_HI_PROCVAR_NAME_TYPE`(`NAME_`, `VAR_TYPE_`) USING BTREE,
  INDEX `ACT_IDX_HI_PROCVAR_TASK_ID`(`TASK_ID_`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_hi_varinst
-- ----------------------------

-- ----------------------------
-- Table structure for act_procdef_info
-- ----------------------------
DROP TABLE IF EXISTS `act_procdef_info`;
CREATE TABLE `act_procdef_info`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `PROC_DEF_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `REV_` int NULL DEFAULT NULL,
  `INFO_JSON_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  PRIMARY KEY (`ID_`) USING BTREE,
  UNIQUE INDEX `ACT_UNIQ_INFO_PROCDEF`(`PROC_DEF_ID_`) USING BTREE,
  INDEX `ACT_IDX_INFO_PROCDEF`(`PROC_DEF_ID_`) USING BTREE,
  INDEX `ACT_FK_INFO_JSON_BA`(`INFO_JSON_ID_`) USING BTREE,
  CONSTRAINT `ACT_FK_INFO_JSON_BA` FOREIGN KEY (`INFO_JSON_ID_`) REFERENCES `act_ge_bytearray` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_INFO_PROCDEF` FOREIGN KEY (`PROC_DEF_ID_`) REFERENCES `act_re_procdef` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_procdef_info
-- ----------------------------

-- ----------------------------
-- Table structure for act_re_deployment
-- ----------------------------
DROP TABLE IF EXISTS `act_re_deployment`;
CREATE TABLE `act_re_deployment`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `NAME_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `CATEGORY_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `KEY_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TENANT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT '',
  `DEPLOY_TIME_` timestamp(3) NULL DEFAULT NULL,
  `ENGINE_VERSION_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  PRIMARY KEY (`ID_`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_re_deployment
-- ----------------------------

-- ----------------------------
-- Table structure for act_re_model
-- ----------------------------
DROP TABLE IF EXISTS `act_re_model`;
CREATE TABLE `act_re_model`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `REV_` int NULL DEFAULT NULL,
  `NAME_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `KEY_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `CATEGORY_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `CREATE_TIME_` timestamp(3) NULL DEFAULT NULL,
  `LAST_UPDATE_TIME_` timestamp(3) NULL DEFAULT NULL,
  `VERSION_` int NULL DEFAULT NULL,
  `META_INFO_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DEPLOYMENT_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `EDITOR_SOURCE_VALUE_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `EDITOR_SOURCE_EXTRA_VALUE_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TENANT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT '',
  PRIMARY KEY (`ID_`) USING BTREE,
  INDEX `ACT_FK_MODEL_SOURCE`(`EDITOR_SOURCE_VALUE_ID_`) USING BTREE,
  INDEX `ACT_FK_MODEL_SOURCE_EXTRA`(`EDITOR_SOURCE_EXTRA_VALUE_ID_`) USING BTREE,
  INDEX `ACT_FK_MODEL_DEPLOYMENT`(`DEPLOYMENT_ID_`) USING BTREE,
  CONSTRAINT `ACT_FK_MODEL_DEPLOYMENT` FOREIGN KEY (`DEPLOYMENT_ID_`) REFERENCES `act_re_deployment` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_MODEL_SOURCE` FOREIGN KEY (`EDITOR_SOURCE_VALUE_ID_`) REFERENCES `act_ge_bytearray` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_MODEL_SOURCE_EXTRA` FOREIGN KEY (`EDITOR_SOURCE_EXTRA_VALUE_ID_`) REFERENCES `act_ge_bytearray` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_re_model
-- ----------------------------

-- ----------------------------
-- Table structure for act_re_procdef
-- ----------------------------
DROP TABLE IF EXISTS `act_re_procdef`;
CREATE TABLE `act_re_procdef`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `REV_` int NULL DEFAULT NULL,
  `CATEGORY_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `NAME_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `KEY_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `VERSION_` int NOT NULL,
  `DEPLOYMENT_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `RESOURCE_NAME_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DGRM_RESOURCE_NAME_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DESCRIPTION_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `HAS_START_FORM_KEY_` tinyint NULL DEFAULT NULL,
  `HAS_GRAPHICAL_NOTATION_` tinyint NULL DEFAULT NULL,
  `SUSPENSION_STATE_` int NULL DEFAULT NULL,
  `TENANT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT '',
  `ENGINE_VERSION_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  PRIMARY KEY (`ID_`) USING BTREE,
  UNIQUE INDEX `ACT_UNIQ_PROCDEF`(`KEY_`, `VERSION_`, `TENANT_ID_`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_re_procdef
-- ----------------------------

-- ----------------------------
-- Table structure for act_ru_deadletter_job
-- ----------------------------
DROP TABLE IF EXISTS `act_ru_deadletter_job`;
CREATE TABLE `act_ru_deadletter_job`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `REV_` int NULL DEFAULT NULL,
  `TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `EXCLUSIVE_` tinyint(1) NULL DEFAULT NULL,
  `EXECUTION_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROCESS_INSTANCE_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_DEF_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `EXCEPTION_STACK_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `EXCEPTION_MSG_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DUEDATE_` timestamp(3) NULL DEFAULT NULL,
  `REPEAT_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `HANDLER_TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `HANDLER_CFG_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TENANT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT '',
  PRIMARY KEY (`ID_`) USING BTREE,
  INDEX `ACT_FK_DEADLETTER_JOB_EXECUTION`(`EXECUTION_ID_`) USING BTREE,
  INDEX `ACT_FK_DEADLETTER_JOB_PROCESS_INSTANCE`(`PROCESS_INSTANCE_ID_`) USING BTREE,
  INDEX `ACT_FK_DEADLETTER_JOB_PROC_DEF`(`PROC_DEF_ID_`) USING BTREE,
  INDEX `ACT_FK_DEADLETTER_JOB_EXCEPTION`(`EXCEPTION_STACK_ID_`) USING BTREE,
  CONSTRAINT `ACT_FK_DEADLETTER_JOB_EXCEPTION` FOREIGN KEY (`EXCEPTION_STACK_ID_`) REFERENCES `act_ge_bytearray` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_DEADLETTER_JOB_EXECUTION` FOREIGN KEY (`EXECUTION_ID_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_DEADLETTER_JOB_PROC_DEF` FOREIGN KEY (`PROC_DEF_ID_`) REFERENCES `act_re_procdef` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_DEADLETTER_JOB_PROCESS_INSTANCE` FOREIGN KEY (`PROCESS_INSTANCE_ID_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_ru_deadletter_job
-- ----------------------------

-- ----------------------------
-- Table structure for act_ru_event_subscr
-- ----------------------------
DROP TABLE IF EXISTS `act_ru_event_subscr`;
CREATE TABLE `act_ru_event_subscr`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `REV_` int NULL DEFAULT NULL,
  `EVENT_TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `EVENT_NAME_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `EXECUTION_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `ACTIVITY_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `CONFIGURATION_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `CREATED_` timestamp(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  `PROC_DEF_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TENANT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT '',
  PRIMARY KEY (`ID_`) USING BTREE,
  INDEX `ACT_IDX_EVENT_SUBSCR_CONFIG_`(`CONFIGURATION_`) USING BTREE,
  INDEX `ACT_FK_EVENT_EXEC`(`EXECUTION_ID_`) USING BTREE,
  CONSTRAINT `ACT_FK_EVENT_EXEC` FOREIGN KEY (`EXECUTION_ID_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_ru_event_subscr
-- ----------------------------

-- ----------------------------
-- Table structure for act_ru_execution
-- ----------------------------
DROP TABLE IF EXISTS `act_ru_execution`;
CREATE TABLE `act_ru_execution`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `REV_` int NULL DEFAULT NULL,
  `PROC_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `BUSINESS_KEY_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PARENT_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_DEF_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `SUPER_EXEC_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `ROOT_PROC_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `ACT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `IS_ACTIVE_` tinyint NULL DEFAULT NULL,
  `IS_CONCURRENT_` tinyint NULL DEFAULT NULL,
  `IS_SCOPE_` tinyint NULL DEFAULT NULL,
  `IS_EVENT_SCOPE_` tinyint NULL DEFAULT NULL,
  `IS_MI_ROOT_` tinyint NULL DEFAULT NULL,
  `SUSPENSION_STATE_` int NULL DEFAULT NULL,
  `CACHED_ENT_STATE_` int NULL DEFAULT NULL,
  `TENANT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT '',
  `NAME_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `START_TIME_` datetime(3) NULL DEFAULT NULL,
  `START_USER_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `LOCK_TIME_` timestamp(3) NULL DEFAULT NULL,
  `IS_COUNT_ENABLED_` tinyint NULL DEFAULT NULL,
  `EVT_SUBSCR_COUNT_` int NULL DEFAULT NULL,
  `TASK_COUNT_` int NULL DEFAULT NULL,
  `JOB_COUNT_` int NULL DEFAULT NULL,
  `TIMER_JOB_COUNT_` int NULL DEFAULT NULL,
  `SUSP_JOB_COUNT_` int NULL DEFAULT NULL,
  `DEADLETTER_JOB_COUNT_` int NULL DEFAULT NULL,
  `VAR_COUNT_` int NULL DEFAULT NULL,
  `ID_LINK_COUNT_` int NULL DEFAULT NULL,
  PRIMARY KEY (`ID_`) USING BTREE,
  INDEX `ACT_IDX_EXEC_BUSKEY`(`BUSINESS_KEY_`) USING BTREE,
  INDEX `ACT_IDC_EXEC_ROOT`(`ROOT_PROC_INST_ID_`) USING BTREE,
  INDEX `ACT_FK_EXE_PROCINST`(`PROC_INST_ID_`) USING BTREE,
  INDEX `ACT_FK_EXE_PARENT`(`PARENT_ID_`) USING BTREE,
  INDEX `ACT_FK_EXE_SUPER`(`SUPER_EXEC_`) USING BTREE,
  INDEX `ACT_FK_EXE_PROCDEF`(`PROC_DEF_ID_`) USING BTREE,
  CONSTRAINT `ACT_FK_EXE_PARENT` FOREIGN KEY (`PARENT_ID_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_EXE_PROCDEF` FOREIGN KEY (`PROC_DEF_ID_`) REFERENCES `act_re_procdef` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_EXE_PROCINST` FOREIGN KEY (`PROC_INST_ID_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `ACT_FK_EXE_SUPER` FOREIGN KEY (`SUPER_EXEC_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_ru_execution
-- ----------------------------

-- ----------------------------
-- Table structure for act_ru_identitylink
-- ----------------------------
DROP TABLE IF EXISTS `act_ru_identitylink`;
CREATE TABLE `act_ru_identitylink`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `REV_` int NULL DEFAULT NULL,
  `GROUP_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `USER_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TASK_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_DEF_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  PRIMARY KEY (`ID_`) USING BTREE,
  INDEX `ACT_IDX_IDENT_LNK_USER`(`USER_ID_`) USING BTREE,
  INDEX `ACT_IDX_IDENT_LNK_GROUP`(`GROUP_ID_`) USING BTREE,
  INDEX `ACT_IDX_ATHRZ_PROCEDEF`(`PROC_DEF_ID_`) USING BTREE,
  INDEX `ACT_FK_TSKASS_TASK`(`TASK_ID_`) USING BTREE,
  INDEX `ACT_FK_IDL_PROCINST`(`PROC_INST_ID_`) USING BTREE,
  CONSTRAINT `ACT_FK_ATHRZ_PROCEDEF` FOREIGN KEY (`PROC_DEF_ID_`) REFERENCES `act_re_procdef` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_IDL_PROCINST` FOREIGN KEY (`PROC_INST_ID_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_TSKASS_TASK` FOREIGN KEY (`TASK_ID_`) REFERENCES `act_ru_task` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_ru_identitylink
-- ----------------------------

-- ----------------------------
-- Table structure for act_ru_job
-- ----------------------------
DROP TABLE IF EXISTS `act_ru_job`;
CREATE TABLE `act_ru_job`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `REV_` int NULL DEFAULT NULL,
  `TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `LOCK_EXP_TIME_` timestamp(3) NULL DEFAULT NULL,
  `LOCK_OWNER_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `EXCLUSIVE_` tinyint(1) NULL DEFAULT NULL,
  `EXECUTION_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROCESS_INSTANCE_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_DEF_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `RETRIES_` int NULL DEFAULT NULL,
  `EXCEPTION_STACK_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `EXCEPTION_MSG_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DUEDATE_` timestamp(3) NULL DEFAULT NULL,
  `REPEAT_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `HANDLER_TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `HANDLER_CFG_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TENANT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT '',
  PRIMARY KEY (`ID_`) USING BTREE,
  INDEX `ACT_FK_JOB_EXECUTION`(`EXECUTION_ID_`) USING BTREE,
  INDEX `ACT_FK_JOB_PROCESS_INSTANCE`(`PROCESS_INSTANCE_ID_`) USING BTREE,
  INDEX `ACT_FK_JOB_PROC_DEF`(`PROC_DEF_ID_`) USING BTREE,
  INDEX `ACT_FK_JOB_EXCEPTION`(`EXCEPTION_STACK_ID_`) USING BTREE,
  CONSTRAINT `ACT_FK_JOB_EXCEPTION` FOREIGN KEY (`EXCEPTION_STACK_ID_`) REFERENCES `act_ge_bytearray` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_JOB_EXECUTION` FOREIGN KEY (`EXECUTION_ID_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_JOB_PROC_DEF` FOREIGN KEY (`PROC_DEF_ID_`) REFERENCES `act_re_procdef` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_JOB_PROCESS_INSTANCE` FOREIGN KEY (`PROCESS_INSTANCE_ID_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_ru_job
-- ----------------------------

-- ----------------------------
-- Table structure for act_ru_suspended_job
-- ----------------------------
DROP TABLE IF EXISTS `act_ru_suspended_job`;
CREATE TABLE `act_ru_suspended_job`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `REV_` int NULL DEFAULT NULL,
  `TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `EXCLUSIVE_` tinyint(1) NULL DEFAULT NULL,
  `EXECUTION_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROCESS_INSTANCE_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_DEF_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `RETRIES_` int NULL DEFAULT NULL,
  `EXCEPTION_STACK_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `EXCEPTION_MSG_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DUEDATE_` timestamp(3) NULL DEFAULT NULL,
  `REPEAT_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `HANDLER_TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `HANDLER_CFG_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TENANT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT '',
  PRIMARY KEY (`ID_`) USING BTREE,
  INDEX `ACT_FK_SUSPENDED_JOB_EXECUTION`(`EXECUTION_ID_`) USING BTREE,
  INDEX `ACT_FK_SUSPENDED_JOB_PROCESS_INSTANCE`(`PROCESS_INSTANCE_ID_`) USING BTREE,
  INDEX `ACT_FK_SUSPENDED_JOB_PROC_DEF`(`PROC_DEF_ID_`) USING BTREE,
  INDEX `ACT_FK_SUSPENDED_JOB_EXCEPTION`(`EXCEPTION_STACK_ID_`) USING BTREE,
  CONSTRAINT `ACT_FK_SUSPENDED_JOB_EXCEPTION` FOREIGN KEY (`EXCEPTION_STACK_ID_`) REFERENCES `act_ge_bytearray` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_SUSPENDED_JOB_EXECUTION` FOREIGN KEY (`EXECUTION_ID_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_SUSPENDED_JOB_PROC_DEF` FOREIGN KEY (`PROC_DEF_ID_`) REFERENCES `act_re_procdef` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_SUSPENDED_JOB_PROCESS_INSTANCE` FOREIGN KEY (`PROCESS_INSTANCE_ID_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_ru_suspended_job
-- ----------------------------

-- ----------------------------
-- Table structure for act_ru_task
-- ----------------------------
DROP TABLE IF EXISTS `act_ru_task`;
CREATE TABLE `act_ru_task`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `REV_` int NULL DEFAULT NULL,
  `EXECUTION_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_DEF_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `NAME_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PARENT_TASK_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DESCRIPTION_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TASK_DEF_KEY_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `OWNER_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `ASSIGNEE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DELEGATION_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PRIORITY_` int NULL DEFAULT NULL,
  `CREATE_TIME_` timestamp(3) NULL DEFAULT NULL,
  `DUE_DATE_` datetime(3) NULL DEFAULT NULL,
  `CATEGORY_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `SUSPENSION_STATE_` int NULL DEFAULT NULL,
  `TENANT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT '',
  `FORM_KEY_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `CLAIM_TIME_` datetime(3) NULL DEFAULT NULL,
  PRIMARY KEY (`ID_`) USING BTREE,
  INDEX `ACT_IDX_TASK_CREATE`(`CREATE_TIME_`) USING BTREE,
  INDEX `ACT_FK_TASK_EXE`(`EXECUTION_ID_`) USING BTREE,
  INDEX `ACT_FK_TASK_PROCINST`(`PROC_INST_ID_`) USING BTREE,
  INDEX `ACT_FK_TASK_PROCDEF`(`PROC_DEF_ID_`) USING BTREE,
  CONSTRAINT `ACT_FK_TASK_EXE` FOREIGN KEY (`EXECUTION_ID_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_TASK_PROCDEF` FOREIGN KEY (`PROC_DEF_ID_`) REFERENCES `act_re_procdef` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_TASK_PROCINST` FOREIGN KEY (`PROC_INST_ID_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_ru_task
-- ----------------------------

-- ----------------------------
-- Table structure for act_ru_timer_job
-- ----------------------------
DROP TABLE IF EXISTS `act_ru_timer_job`;
CREATE TABLE `act_ru_timer_job`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `REV_` int NULL DEFAULT NULL,
  `TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `LOCK_EXP_TIME_` timestamp(3) NULL DEFAULT NULL,
  `LOCK_OWNER_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `EXCLUSIVE_` tinyint(1) NULL DEFAULT NULL,
  `EXECUTION_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROCESS_INSTANCE_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_DEF_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `RETRIES_` int NULL DEFAULT NULL,
  `EXCEPTION_STACK_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `EXCEPTION_MSG_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DUEDATE_` timestamp(3) NULL DEFAULT NULL,
  `REPEAT_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `HANDLER_TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `HANDLER_CFG_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TENANT_ID_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT '',
  PRIMARY KEY (`ID_`) USING BTREE,
  INDEX `ACT_FK_TIMER_JOB_EXECUTION`(`EXECUTION_ID_`) USING BTREE,
  INDEX `ACT_FK_TIMER_JOB_PROCESS_INSTANCE`(`PROCESS_INSTANCE_ID_`) USING BTREE,
  INDEX `ACT_FK_TIMER_JOB_PROC_DEF`(`PROC_DEF_ID_`) USING BTREE,
  INDEX `ACT_FK_TIMER_JOB_EXCEPTION`(`EXCEPTION_STACK_ID_`) USING BTREE,
  CONSTRAINT `ACT_FK_TIMER_JOB_EXCEPTION` FOREIGN KEY (`EXCEPTION_STACK_ID_`) REFERENCES `act_ge_bytearray` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_TIMER_JOB_EXECUTION` FOREIGN KEY (`EXECUTION_ID_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_TIMER_JOB_PROC_DEF` FOREIGN KEY (`PROC_DEF_ID_`) REFERENCES `act_re_procdef` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_TIMER_JOB_PROCESS_INSTANCE` FOREIGN KEY (`PROCESS_INSTANCE_ID_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_ru_timer_job
-- ----------------------------

-- ----------------------------
-- Table structure for act_ru_variable
-- ----------------------------
DROP TABLE IF EXISTS `act_ru_variable`;
CREATE TABLE `act_ru_variable`  (
  `ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `REV_` int NULL DEFAULT NULL,
  `TYPE_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `NAME_` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL,
  `EXECUTION_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `PROC_INST_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TASK_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `BYTEARRAY_ID_` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `DOUBLE_` double NULL DEFAULT NULL,
  `LONG_` bigint NULL DEFAULT NULL,
  `TEXT_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  `TEXT2_` varchar(4000) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL,
  PRIMARY KEY (`ID_`) USING BTREE,
  INDEX `ACT_IDX_VARIABLE_TASK_ID`(`TASK_ID_`) USING BTREE,
  INDEX `ACT_FK_VAR_EXE`(`EXECUTION_ID_`) USING BTREE,
  INDEX `ACT_FK_VAR_PROCINST`(`PROC_INST_ID_`) USING BTREE,
  INDEX `ACT_FK_VAR_BYTEARRAY`(`BYTEARRAY_ID_`) USING BTREE,
  CONSTRAINT `ACT_FK_VAR_BYTEARRAY` FOREIGN KEY (`BYTEARRAY_ID_`) REFERENCES `act_ge_bytearray` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_VAR_EXE` FOREIGN KEY (`EXECUTION_ID_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `ACT_FK_VAR_PROCINST` FOREIGN KEY (`PROC_INST_ID_`) REFERENCES `act_ru_execution` (`ID_`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of act_ru_variable
-- ----------------------------

-- ----------------------------
-- Table structure for conf_archives
-- ----------------------------
DROP TABLE IF EXISTS `conf_archives`;
CREATE TABLE `conf_archives`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `ARCHIVES_NAME` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '档案名称',
  `ARCHIVES_YEAR` datetime(0) NOT NULL COMMENT '档案年份',
  `ARCHIVES_CODE` varchar(40) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '档案编号',
  `ARCHIVES_CLASSIFIED` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '档案密级',
  `ARCHIVES_STORAGE_LOCATION` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '档案存放地点',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '档案管理' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of conf_archives
-- ----------------------------

-- ----------------------------
-- Table structure for conf_bill_rule
-- ----------------------------
DROP TABLE IF EXISTS `conf_bill_rule`;
CREATE TABLE `conf_bill_rule`  (
  `ID` decimal(20, 0) NOT NULL COMMENT 'id',
  `NAME` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编号名',
  `CODE` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编号编码',
  `RULE` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '规则设置',
  `THIS_NUMBER` decimal(20, 0) NULL DEFAULT NULL COMMENT '当前流水号',
  `START_NUMBER` decimal(20, 0) NULL DEFAULT NULL COMMENT '开始编号',
  `NUMBER_LENGTH` decimal(20, 0) NULL DEFAULT NULL COMMENT '流水编号位数',
  `NUMBER_TYPE` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '编号类型(relatedCode contractTypeCode  subjectCode)',
  `THIS_NUMBER_DATE` datetime(0) NULL DEFAULT NULL COMMENT '当前编号生成的时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '流水规则表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of conf_bill_rule
-- ----------------------------
INSERT INTO `conf_bill_rule` VALUES (1, '审批单编号', 'APPROVE_ORDER_RULE', '[{\"string\":\"SP-\",\"type\":\"1\"},{\"type\":\"2\"},{\"string\":\"\",\"type\":\"3\"}]', 59, 1, 6, '0', '2024-09-02 20:10:52', '0', 'admin', '2022-07-20 09:54:21', 'zxcmAdmin', '2024-09-02 20:10:52', '00000000');
INSERT INTO `conf_bill_rule` VALUES (2, '变更单编号', 'CHANGE_ORDER_RULE', '[{\"string\":\"BGSP-\",\"type\":\"1\"},{\"string\":\"\",\"type\":\"2\"},{\"string\":\"\",\"type\":\"3\"}]', 10, 1, 6, '0', '2024-08-28 19:29:54', '0', 'admin', '2022-07-20 09:54:21', 'zxcmAdmin', '2024-08-28 19:29:54', '00000000');
INSERT INTO `conf_bill_rule` VALUES (3, '合同编号', 'CODE_RULE', '[{\"string\":\"\",\"type\":\"subject\"},{\"string\":\"-\",\"type\":\"1\"},{\"string\":\"\",\"type\":\"6\"},{\"string\":\"-\",\"type\":\"1\"},{\"string\":\"\",\"type\":\"8\"},{\"string\":\"-\",\"type\":\"1\"},{\"string\":\"\",\"type\":\"2\"},{\"string\":\"-\",\"type\":\"1\"},{\"string\":\"\",\"type\":\"3\"}]', 0, 1, 4, 'contractTypeCode', '2024-06-25 17:52:47', '0', 'admin', '2022-07-20 09:54:21', 'zxcmAdmin', '2024-09-02 20:12:21', '00000000');
INSERT INTO `conf_bill_rule` VALUES (4, '子合同编号', 'SUB_CODE_RULE', '[{\"string\":\"\",\"type\":\"relateCode\"},{\"string\":\"-Z\",\"type\":\"1\"},{\"string\":\"\",\"type\":\"number\"}]', 0, 1, 3, 'relatedCode', '2024-06-24 11:21:29', '0', 'admin', '2022-07-20 09:54:21', 'zxcmAdmin', '2024-08-26 15:19:58', '00000000');
INSERT INTO `conf_bill_rule` VALUES (5, '补充协议编号', 'SP_CODE_RULE', '[{\"string\":\"\",\"type\":\"relateCode\"},{\"string\":\"-B\",\"type\":\"1\"},{\"string\":\"\",\"type\":\"number\"}]', 0, 1, 3, 'relatedCode', '2024-06-24 11:21:29', '0', 'admin', '2022-07-20 09:54:21', 'zxcmAdmin', '2024-08-25 19:39:22', '00000000');
INSERT INTO `conf_bill_rule` VALUES (6, '模板编号', 'TEMPLATE_RULE', '[{\"string\":\"TEM-\",\"type\":\"1\"},{\"string\":\"\",\"type\":\"2\"},{\"string\":\"\",\"type\":\"3\"}]', 3, 1, 6, '0', '2024-08-29 15:02:58', '0', 'admin', '2022-07-20 09:54:21', 'zxcmAdmin', '2024-08-29 15:02:58', '00000000');
INSERT INTO `conf_bill_rule` VALUES (7, '档案编号', 'ARCHIVE_RULE', '[{\"string\":\"AR-\",\"type\":\"1\"},{\"string\":\"\",\"type\":\"2\"},{\"string\":\"\",\"type\":\"3\"}]', 1, 1, 4, '0', '2024-08-08 19:34:13', '0', 'admin', '2022-07-20 09:54:21', 'zxcmAdmin', '2024-08-08 19:34:13', '00000000');
INSERT INTO `conf_bill_rule` VALUES (8, '条款编号', 'TEMPLATE_TERM_CODE_RULE', '[{\"string\":\"TERM-\",\"type\":\"1\"},{\"string\":\"\",\"type\":\"2\"},{\"string\":\"\",\"type\":\"3\"}]', 0, 1, 6, '0', '2024-06-12 11:14:20', '0', 'admin', '2022-07-20 09:54:21', 'zxcmAdmin', '2024-06-12 11:14:20', '00000000');

-- ----------------------------
-- Table structure for conf_bill_rule_ext
-- ----------------------------
DROP TABLE IF EXISTS `conf_bill_rule_ext`;
CREATE TABLE `conf_bill_rule_ext`  (
  `ID` bigint NOT NULL COMMENT 'id',
  `code` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '编号规则',
  `type` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '独立编号类型，主体、类型、父合同等',
  `type_key` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '独立编号的key',
  `THIS_NUMBER` decimal(20, 0) NULL DEFAULT NULL COMMENT '当前流水号',
  `START_NUMBER` decimal(20, 0) NULL DEFAULT NULL COMMENT '开始编号',
  `NUMBER_LENGTH` decimal(20, 0) NULL DEFAULT NULL COMMENT '流水编号位数',
  `NUMBER_TYPE` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '编号类型（自动累加、日累加、月累加、年累加）',
  `THIS_NUMBER_DATE` datetime(0) NULL DEFAULT NULL COMMENT '当前编号生成的时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '编号扩展表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of conf_bill_rule_ext
-- ----------------------------

-- ----------------------------
-- Table structure for conf_contract_counterpart
-- ----------------------------
DROP TABLE IF EXISTS `conf_contract_counterpart`;
CREATE TABLE `conf_contract_counterpart`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `CONTRACT_COUNTERPART_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '相对方名称',
  `USCC` varchar(36) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '统一社会信用代码',
  `COMPANY_TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `REGISTERED_CAPITAL` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '注册资本',
  `LEGAL_PERSON_NAME` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '法人姓名',
  `LEGAL_PERSON_ID_CARD` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '法人手机号',
  `BUSINESS_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '经营状态',
  `BUSINESS_START_DATE` datetime(0) NULL DEFAULT NULL COMMENT '营业期限开始时间',
  `BUSINESS_END_DATE` datetime(0) NULL DEFAULT NULL COMMENT '营业期限结束时间',
  `CONTACTS` varchar(4000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '联系人',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `hide` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `BANK_JSON` varchar(4000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '银行卡信息',
  `CONTRACT_COUNTERPART_CODE` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `TEL` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `FAX` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `AREA_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `AREA_CODE` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `FOREVER` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `ADDRESS` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `STATUS` char(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0',
  `COLL_TIMES` int NULL DEFAULT NULL,
  `LAST_CREDIT` datetime(0) NULL DEFAULT NULL,
  `CREDIT_STATUS` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `CONTRACT_COUNTERPART_HEAD` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '相对方负责人',
  `BUSINESS_SCOPE` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '营业范围',
  `AVERAGE_SCORE` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '相对方评价平均分',
  `TYC_RESULT` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '天检查结果',
  `DISPUTE_STATUS` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '纠纷状态',
  `BAN` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '是否被拉黑',
  `BAN_REASON` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '拉黑原因',
  `BAN_TIME` datetime(0) NULL DEFAULT NULL COMMENT '拉黑时间',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '相对方' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of conf_contract_counterpart
-- ----------------------------

-- ----------------------------
-- Table structure for conf_counterpart_evaluate
-- ----------------------------
DROP TABLE IF EXISTS `conf_counterpart_evaluate`;
CREATE TABLE `conf_counterpart_evaluate`  (
  `ID` decimal(20, 0) NOT NULL COMMENT '对象存储主键',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '上传人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID',
  `CONTRACT_COUNTERPART_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '相对方id',
  `CONTRACT_COUNTERPART_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '相对方名',
  `BUSINESS_STATUS` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '经营状态',
  `YEAR` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '年份',
  `CONTRACT_TIME` datetime(0) NULL DEFAULT NULL COMMENT '合同签订时间',
  `SPEED` decimal(3, 1) NULL DEFAULT NULL,
  `SERVICE` decimal(3, 1) NULL DEFAULT NULL,
  `QUALITY` decimal(3, 1) NULL DEFAULT NULL,
  `TOTAL` decimal(3, 1) NULL DEFAULT NULL,
  `EVAL_USER_ID` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '评价人id',
  `EVAL_USER_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '评价人',
  `EVAL_TIME` datetime(0) NULL DEFAULT NULL COMMENT '评价时间',
  `STATUS` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '状态',
  `NUM` int NULL DEFAULT NULL,
  `REMARK` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `CONTRACT_ID` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同编号',
  `CONTRACT_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同名称',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '相对方评价' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of conf_counterpart_evaluate
-- ----------------------------

-- ----------------------------
-- Table structure for conf_document
-- ----------------------------
DROP TABLE IF EXISTS `conf_document`;
CREATE TABLE `conf_document`  (
  `id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `parent_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '文档父级',
  `type` int NULL DEFAULT NULL COMMENT '文档分类',
  `full_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '文件名称',
  `file_path` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '文件路径',
  `file_size` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '文件大小',
  `file_extension` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '文件后缀',
  `read_count` int NULL DEFAULT NULL COMMENT '阅读数量',
  `is_share` int NULL DEFAULT NULL COMMENT '是否共享',
  `share_time` datetime(0) NULL DEFAULT NULL COMMENT '共享时间',
  `upload_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '下载地址',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建日期',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新日期',
  `REMARK` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '在线文档管理模块\r\n' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of conf_document
-- ----------------------------

-- ----------------------------
-- Table structure for conf_file
-- ----------------------------
DROP TABLE IF EXISTS `conf_file`;
CREATE TABLE `conf_file`  (
  `ID` decimal(20, 0) NOT NULL COMMENT '对象存储主键',
  `FILE_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '文件名',
  `ORIGINAL_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '原名',
  `FILE_SUFFIX` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '文件后缀名',
  `URL` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT 'URL地址',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '上传人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID',
  `MODULE` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模块',
  `ONLYOFFICE_KEY` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'onlyofficeKey',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = 'OSS对象存储表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of conf_file
-- ----------------------------

-- ----------------------------
-- Table structure for conf_fulfil_template
-- ----------------------------
DROP TABLE IF EXISTS `conf_fulfil_template`;
CREATE TABLE `conf_fulfil_template`  (
  `ID` decimal(20, 0) NOT NULL COMMENT 'ID',
  `NAME` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '名称',
  `CONTRACT_TYPE` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '合同类型',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `JSON` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '模板配置',
  `CONTRACT_TYPE_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '合同类型id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '履约范例配置' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of conf_fulfil_template
-- ----------------------------

-- ----------------------------
-- Table structure for conf_overdue_remind
-- ----------------------------
DROP TABLE IF EXISTS `conf_overdue_remind`;
CREATE TABLE `conf_overdue_remind`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `TASK_TYPE` decimal(20, 0) NOT NULL COMMENT '任务类型',
  `REMIND_RULE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '提醒规则',
  `HIGH_FIRST_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '高级第一个类型',
  `HIGH_FIRST_DAY` decimal(5, 0) NULL DEFAULT NULL COMMENT '高级第一个天数',
  `HIGH_SECOND_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '高级第二个类型',
  `HIGH_SECOND_DAY` decimal(5, 0) NULL DEFAULT NULL COMMENT '高级第二个天',
  `MIDDLE_FIRST_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '中间第一个类型',
  `MIDDLE_FIRST_DAY` decimal(5, 0) NULL DEFAULT NULL COMMENT '中间第一个天数',
  `MIDDLE_SECOND_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '中间第二个类型',
  `MIDDLE_SECOND_DAY` decimal(5, 0) NULL DEFAULT NULL COMMENT '中间第二个天数',
  `LOW_FIRST_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '低第一个类型',
  `LOW_FIRST_DAY` decimal(5, 0) NULL DEFAULT NULL COMMENT '低第一个天',
  `LOW_SECOND_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '低第二个类型',
  `LOW_SECODE_DAY` decimal(5, 0) NULL DEFAULT NULL COMMENT '低第二个天',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '超期提醒' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of conf_overdue_remind
-- ----------------------------
INSERT INTO `conf_overdue_remind` VALUES ('1551544666359185409', 1, '3;5;10;15', '1', 0, '2', 0, '0', 6, '0', 1, '0', 10, '0', 7, 'admin', '2022-07-25 20:27:29', 'admin', '2022-11-25 14:53:07', '0', NULL, '00000000');
INSERT INTO `conf_overdue_remind` VALUES ('1551545010405359618', 0, '3;5;10;15', '0', 3, '1', 2, '0', 6, '0', 4, '0', 10, '0', 7, 'admin', '2022-07-25 20:28:51', 'admin', '2022-08-05 19:33:14', '0', NULL, '00000000');
INSERT INTO `conf_overdue_remind` VALUES ('1555100767655157761', 2, '3;5;10;15', '0', 0, '2', 0, '0', 6, '0', 1, '0', 10, '0', 7, 'admin', '2022-08-04 15:58:10', 'admin', '2022-11-25 14:55:22', '0', NULL, '00000000');
INSERT INTO `conf_overdue_remind` VALUES ('1559872828571127810', 3, '3;5;10;15', '0', 0, '2', 0, '0', 6, '0', 1, '0', 10, '0', 7, 'admin', '2022-08-17 20:00:38', 'zxcmAdmin', '2023-08-04 11:24:37', '0', NULL, '00000000');
INSERT INTO `conf_overdue_remind` VALUES ('1775347107700781056', 1, '3;5;10;15', '1', 0, '2', 0, '0', 6, '0', 1, '0', 10, '0', 7, 'admin', '2022-07-25 20:27:29', 'admin', '2022-11-25 14:53:07', '0', NULL, '000003');
INSERT INTO `conf_overdue_remind` VALUES ('1775347107713363968', 0, '3;5;10;15', '0', 3, '1', 2, '0', 6, '0', 4, '0', 10, '0', 7, 'admin', '2022-07-25 20:28:51', 'admin', '2022-08-05 19:33:14', '0', NULL, '000003');
INSERT INTO `conf_overdue_remind` VALUES ('1775347107717558272', 2, '3;5;10;15', '0', 0, '2', 0, '0', 6, '0', 1, '0', 10, '0', 7, 'admin', '2022-08-04 15:58:10', 'admin', '2022-11-25 14:55:22', '0', NULL, '000003');
INSERT INTO `conf_overdue_remind` VALUES ('1775347107721752576', 3, '3;5;10;15', '0', 0, '2', 0, '0', 6, '0', 1, '0', 10, '0', 7, 'admin', '2022-08-17 20:00:38', 'zxcmAdmin', '2023-08-04 11:24:37', '0', NULL, '000003');
INSERT INTO `conf_overdue_remind` VALUES ('1775416367751999489', 1, '3;5;10;15', '1', 0, '2', 0, '0', 6, '0', 1, '0', 10, '0', 7, 'admin', '2022-07-25 20:27:29', 'admin', '2022-11-25 14:53:07', '0', NULL, '000004');
INSERT INTO `conf_overdue_remind` VALUES ('1775416367756193792', 0, '3;5;10;15', '0', 3, '1', 2, '0', 6, '0', 4, '0', 10, '0', 7, 'admin', '2022-07-25 20:28:51', 'admin', '2022-08-05 19:33:14', '0', NULL, '000004');
INSERT INTO `conf_overdue_remind` VALUES ('1775416367756193793', 2, '3;5;10;15', '0', 0, '2', 0, '0', 6, '0', 1, '0', 10, '0', 7, 'admin', '2022-08-04 15:58:10', 'admin', '2022-11-25 14:55:22', '0', NULL, '000004');
INSERT INTO `conf_overdue_remind` VALUES ('1775416367760388096', 3, '3;5;10;15', '0', 0, '2', 0, '0', 6, '0', 1, '0', 10, '0', 7, 'admin', '2022-08-17 20:00:38', 'zxcmAdmin', '2023-08-04 11:24:37', '0', NULL, '000004');


-- ----------------------------
-- Table structure for conf_seal
-- ----------------------------
DROP TABLE IF EXISTS `conf_seal`;
CREATE TABLE `conf_seal`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `SEAL_FORM` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '印章形态',
  `SIGNING_SUBJECT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '签约主体id',
  `SIGNING_SUBJECT_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '签约主体名称',
  `SEAL_TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '印章类型',
  `SEAL_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '印章名称',
  `STAMPED_BY_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '盖章人id',
  `STAMPED_BY_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '盖章人名称',
  `CUSTODY_DEPARTMENT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '保管部门id',
  `CUSTODY_DEPARTMENT_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '保管部门名称',
  `SEAL_STATUS` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '印章状态',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `STAMPED_BY_ID_PATH` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '盖章人部门与用户id路径',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同印章表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of conf_seal
-- ----------------------------

-- ----------------------------
-- Table structure for conf_signing_subject
-- ----------------------------
DROP TABLE IF EXISTS `conf_signing_subject`;
CREATE TABLE `conf_signing_subject`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `SIGNING_SUBJECT_CODE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '签约主体编号',
  `SIGNING_SUBJECT_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '签约主体名称',
  `BUSINESS_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '企业经营状态',
  `USCC` varchar(36) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '统一社会信用代码',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `STATUS` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '可用状态',
  `LEGAL_PERSON_NAME` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '法人姓名',
  `LEGAL_PERSON_ID_CARD` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '法人身份证号',
  `BUSINESS_START_DATE` date NULL DEFAULT NULL,
  `BUSINESS_END_DATE` date NULL DEFAULT NULL,
  `FOREVER` smallint NULL DEFAULT NULL,
  `REGISTERED_CAPITAL` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `TEL` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `FAX` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `AREA_CODE` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `AREA_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `BANK_JSON` varchar(4000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '银行卡信息',
  `CONTACTS` varchar(4000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `ADDRESS` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '签约主体表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of conf_signing_subject
-- ----------------------------

-- ----------------------------
-- Table structure for contract_archives_file
-- ----------------------------
DROP TABLE IF EXISTS `contract_archives_file`;
CREATE TABLE `contract_archives_file`  (
  `ID` decimal(20, 0) NOT NULL COMMENT '主键',
  `CONTRACT_DRAFT_ID` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '对应合同ID',
  `CONTRACT_FILE_TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '归档类型：1合同文件或者 2履约凭证',
  `CONTRACT_ARCHIVE_TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同文件小类型： 1合同附件/2合同正文/3付款凭证/4发票/6其他附件/8其他；履约凭证：3付款凭证/4发票/6收款凭证/8发票',
  `FILE_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '文件ID',
  `STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '归档状态:1待归档/2已归档',
  `TENANT_ID` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户',
  `FILE_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `UPLOAD_USER_ID` decimal(20, 0) NULL DEFAULT NULL,
  `UPLOAD_USER_NAME` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `ARCHIVE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '归档时间',
  `ARCHIVE_USER_ID` decimal(20, 0) NULL DEFAULT NULL,
  `OTHER_ID` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同归档文档' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_archives_file
-- ----------------------------

-- ----------------------------
-- Table structure for contract_audit_form
-- ----------------------------
DROP TABLE IF EXISTS `contract_audit_form`;
CREATE TABLE `contract_audit_form`  (
  `ID` decimal(20, 0) NOT NULL COMMENT 'id',
  `CONTRACT_ID` decimal(20, 0) NOT NULL COMMENT '合同id',
  `SUBJECTS` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '签约主体',
  `PARTNERS` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '合同相对方',
  `CURRENCY` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '币种',
  `AMOUNT` decimal(14, 2) NULL DEFAULT NULL COMMENT '合同金额',
  `INOUTTYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '收支类型',
  `PROJECT_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '所属项目',
  `EFFECTIVE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '生效时间',
  `END_TIME` datetime(0) NULL DEFAULT NULL COMMENT '截止时间',
  `STAMP_ORDER` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '盖章顺序',
  `STAMP_TYPE` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '印章类型',
  `REMARKS` varchar(400) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `APPLY_USER_ID` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '申请人',
  `APPLY_DEPT` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '申请部门',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `APPLY_USER_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '申请人姓名',
  `APPLY_DEPT_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '申请部门名',
  `UPLOAD_FILE` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '文件上传',
  `SUBJECT_NAMES` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '签约主体',
  `PARTNER_NAMES` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '相对方',
  `CONTRACT_NAME` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '合同名',
  `AUDIT_CODE` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '审批单号',
  `AUDIT_STATUS` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '审核状态',
  `INSTANCE_DEF_KEY` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '流程编号',
  `INSTANCE_ID` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '流程实例id',
  `RELATED_CONTRACT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联合同id',
  `RELATED_CONTRACT_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联合同名称',
  `RELATED_CONTRACT_CODE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联合同编号',
  `RELATED_TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联类型',
  `RELATED_TIME` datetime(0) NULL DEFAULT NULL COMMENT '关联时间',
  `EXCLUDE_TAX_AMOUNT` decimal(14, 2) NULL DEFAULT NULL COMMENT '总金额（不含税）',
  `TAX` decimal(10, 2) NULL DEFAULT NULL COMMENT '税率',
  `TAX_AMOUNT` decimal(14, 2) NULL DEFAULT NULL COMMENT '增值税税额',
  `INVOICE_TYPE` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '开票类型',
  `CURRENT_TASK` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '当前待办任务',
  `CURRENT_ASSIGNEE` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '当前处理人',
  `IS_TEMPLATE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否是公司模板',
  `PROJECT_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT ' 是否续签\r\n项目名',
  `PROJECT_MANAGER` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '项目经理',
  `PROJECT_CODE` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '项目编号',
  `MONEY_PERIOD` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同账期',
  `RENEWAL` varchar(10) CHARACTER SET latin7 COLLATE latin7_general_ci NULL DEFAULT NULL COMMENT ' 是否续签',
  `RENEWAL_TEXT` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '续签条款',
  `CLAUSES` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '合同条款',
  `MERCHANT` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '相对方的甲方乙方信息',
  `MODIFY_FILES` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '修订中的文件',
  `STAMP_INSTANCE_ID` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '盖章流程id',
  `STAMP_INSTANCE_DEF_KEY` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '盖章流程编号',
  `CONTRACT_CODE` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同编号',
  `end_time_type` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '结束时间类型，分为固定截止时间和无固定截止时间',
  PRIMARY KEY (`ID`) USING BTREE,
  INDEX `audit_form_contract`(`CONTRACT_ID`) USING BTREE,
  INDEX `audit_form_instance`(`INSTANCE_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同审批单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_audit_form
-- ----------------------------
INSERT INTO `contract_audit_form` VALUES (1808415252157837313, 1808387567994023937, '[\"1806159142587854849\"]', '[\"1747526296545861634\"]', 'CNY', 98520.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '1', '[\"0\"]', '12312313123', '1', '100', 'zxcmAdmin', '2024-07-03 16:19:30', 'zxcmAdmin', '2024-07-09 22:31:18', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '测试', '发起合同草拟', 'SP-20240703000008', '2', 'swhtsp', '1808415356419846144', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '', '', 'N', NULL, NULL, NULL, '账期', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1747526296545861634\",\"contractCounterpartName\":\"测试\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[{\\\"key\\\":1705477698829,\\\"name\\\":\\\"123\\\",\\\"tel\\\":\\\"123\\\",\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"remarks\\\":\\\"\\\"}]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":\"法人\",\"legalPersonIdCard\":\"151515151515151515\",\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-01-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-03-07\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[法人姓名： -> 法人]，[法人身份证： -> 151515151515151515]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":\"2024-01-18 14:58:44\",\"creditStatus\":\"normal\",\"contractCounterpartHead\":\"1\",\"businessScope\":null,\"headName\":null,\"averageScore\":\"4.3\",\"disputeStatus\":\"0\",\"tycResult\":\"{\\\"actualCapital\\\":\\\"\\\",\\\"zyrylist\\\":[],\\\"regStatus\\\":\\\"存续\\\",\\\"wfxxJsonObject\\\":[],\\\"estiblishTime\\\":\\\"1212508800000\\\",\\\"regInstitute\\\":\\\"通川区市场监督管理局\\\",\\\"businessScope\\\":\\\"日用杂品零售。\\\",\\\"regLocation\\\":\\\"达州市通川区健民路136号\\\",\\\"gdlist\\\":[],\\\"legalPersonName\\\":\\\"测试\\\",\\\"creditCode\\\":\\\"\\\",\\\"sxrJsonObject\\\":[],\\\"errlist\\\":[],\\\"dyJsonObject\\\":[],\\\"name\\\":\\\"测试\\\",\\\"approvedTime\\\":\\\"1212508800000\\\",\\\"fromTime\\\":\\\"1212508800000\\\",\\\"companyOrgType\\\":\\\"个体工商户\\\",\\\"bzxrJsonObject\\\":[],\\\"orgNumber\\\":\\\"\\\",\\\"toTime\\\":\\\"1262188800000\\\"}\",\"ban\":\"0\",\"banReason\":\"\",\"banTime\":\"2024-03-07 19:47:41\",\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-CG-CODE_1-20240703-0001', NULL);
INSERT INTO `contract_audit_form` VALUES (1808420455728820225, 1808410823060893697, '[\"1806159142587854849\"]', '[\"1747526296545861634\"]', 'CNY', 98520.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '2', '[\"0\"]', '去问驱蚊器为', '1', '100', 'zxcmAdmin', '2024-07-03 16:40:10', 'zxcmAdmin', '2024-07-03 16:40:17', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '测试', '合同名', 'SP-20240703000009', '1', 'swhtsp', '1808420481888694272', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '合同审批', '超级管理员', 'N', NULL, NULL, NULL, '请问', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1747526296545861634\",\"contractCounterpartName\":\"测试\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[{\\\"key\\\":1705477698829,\\\"name\\\":\\\"123\\\",\\\"tel\\\":\\\"123\\\",\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"remarks\\\":\\\"\\\"}]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":\"法人\",\"legalPersonIdCard\":\"151515151515151515\",\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-01-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-03-07\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[法人姓名： -> 法人]，[法人身份证： -> 151515151515151515]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":\"2024-01-18 14:58:44\",\"creditStatus\":\"normal\",\"contractCounterpartHead\":\"1\",\"businessScope\":null,\"headName\":null,\"averageScore\":\"4.3\",\"disputeStatus\":\"0\",\"tycResult\":\"{\\\"actualCapital\\\":\\\"\\\",\\\"zyrylist\\\":[],\\\"regStatus\\\":\\\"存续\\\",\\\"wfxxJsonObject\\\":[],\\\"estiblishTime\\\":\\\"1212508800000\\\",\\\"regInstitute\\\":\\\"通川区市场监督管理局\\\",\\\"businessScope\\\":\\\"日用杂品零售。\\\",\\\"regLocation\\\":\\\"达州市通川区健民路136号\\\",\\\"gdlist\\\":[],\\\"legalPersonName\\\":\\\"测试\\\",\\\"creditCode\\\":\\\"\\\",\\\"sxrJsonObject\\\":[],\\\"errlist\\\":[],\\\"dyJsonObject\\\":[],\\\"name\\\":\\\"测试\\\",\\\"approvedTime\\\":\\\"1212508800000\\\",\\\"fromTime\\\":\\\"1212508800000\\\",\\\"companyOrgType\\\":\\\"个体工商户\\\",\\\"bzxrJsonObject\\\":[],\\\"orgNumber\\\":\\\"\\\",\\\"toTime\\\":\\\"1262188800000\\\"}\",\"ban\":\"0\",\"banReason\":\"\",\"banTime\":\"2024-03-07 19:47:41\",\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-CG-CODE_1-20240703-0002', NULL);
INSERT INTO `contract_audit_form` VALUES (1808685674778714113, 1808685329876901889, '[\"1806159142587854849\"]', '[\"1747526296545861634\"]', 'CNY', 98520.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '1', '[\"0\"]', '摘要', '1', '100', 'zxcmAdmin', '2024-07-04 10:14:03', 'zxcmAdmin', '2024-07-04 10:14:54', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '测试', '合同审批流程演示', 'SP-20240704000010', '4', 'swhtsp', '1808685704671518720', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '审批取消', '合同草拟人', 'N', NULL, NULL, NULL, '账期', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1747526296545861634\",\"contractCounterpartName\":\"测试\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[{\\\"key\\\":1705477698829,\\\"name\\\":\\\"123\\\",\\\"tel\\\":\\\"123\\\",\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"remarks\\\":\\\"\\\"}]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":\"法人\",\"legalPersonIdCard\":\"151515151515151515\",\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-01-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-03-07\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[法人姓名： -> 法人]，[法人身份证： -> 151515151515151515]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":\"2024-01-18 14:58:44\",\"creditStatus\":\"normal\",\"contractCounterpartHead\":\"1\",\"businessScope\":null,\"headName\":null,\"averageScore\":\"4.3\",\"disputeStatus\":\"0\",\"tycResult\":\"{\\\"actualCapital\\\":\\\"\\\",\\\"zyrylist\\\":[],\\\"regStatus\\\":\\\"存续\\\",\\\"wfxxJsonObject\\\":[],\\\"estiblishTime\\\":\\\"1212508800000\\\",\\\"regInstitute\\\":\\\"通川区市场监督管理局\\\",\\\"businessScope\\\":\\\"日用杂品零售。\\\",\\\"regLocation\\\":\\\"达州市通川区健民路136号\\\",\\\"gdlist\\\":[],\\\"legalPersonName\\\":\\\"测试\\\",\\\"creditCode\\\":\\\"\\\",\\\"sxrJsonObject\\\":[],\\\"errlist\\\":[],\\\"dyJsonObject\\\":[],\\\"name\\\":\\\"测试\\\",\\\"approvedTime\\\":\\\"1212508800000\\\",\\\"fromTime\\\":\\\"1212508800000\\\",\\\"companyOrgType\\\":\\\"个体工商户\\\",\\\"bzxrJsonObject\\\":[],\\\"orgNumber\\\":\\\"\\\",\\\"toTime\\\":\\\"1262188800000\\\"}\",\"ban\":\"0\",\"banReason\":\"\",\"banTime\":\"2024-03-07 19:47:41\",\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-CG-CODE_1-20240704-0003', NULL);
INSERT INTO `contract_audit_form` VALUES (1808685916072828929, 1808685329876901889, '[\"1806159142587854849\"]', '[\"1747526296545861634\"]', 'CNY', 98520.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '1', '[\"0\"]', '摘要', '1', '100', 'zxcmAdmin', '2024-07-04 10:15:01', '18306806281', '2024-07-04 10:25:41', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '测试', '合同审批流程演示', 'SP-20240704000011', '2', 'swhtsp', '1808685929058394112', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '', '', 'N', NULL, NULL, NULL, '账期', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1747526296545861634\",\"contractCounterpartName\":\"测试\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[{\\\"key\\\":1705477698829,\\\"name\\\":\\\"123\\\",\\\"tel\\\":\\\"123\\\",\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"remarks\\\":\\\"\\\"}]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":\"法人\",\"legalPersonIdCard\":\"151515151515151515\",\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-01-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-03-07\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[法人姓名： -> 法人]，[法人身份证： -> 151515151515151515]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":\"2024-01-18 14:58:44\",\"creditStatus\":\"normal\",\"contractCounterpartHead\":\"1\",\"businessScope\":null,\"headName\":null,\"averageScore\":\"4.3\",\"disputeStatus\":\"0\",\"tycResult\":\"{\\\"actualCapital\\\":\\\"\\\",\\\"zyrylist\\\":[],\\\"regStatus\\\":\\\"存续\\\",\\\"wfxxJsonObject\\\":[],\\\"estiblishTime\\\":\\\"1212508800000\\\",\\\"regInstitute\\\":\\\"通川区市场监督管理局\\\",\\\"businessScope\\\":\\\"日用杂品零售。\\\",\\\"regLocation\\\":\\\"达州市通川区健民路136号\\\",\\\"gdlist\\\":[],\\\"legalPersonName\\\":\\\"测试\\\",\\\"creditCode\\\":\\\"\\\",\\\"sxrJsonObject\\\":[],\\\"errlist\\\":[],\\\"dyJsonObject\\\":[],\\\"name\\\":\\\"测试\\\",\\\"approvedTime\\\":\\\"1212508800000\\\",\\\"fromTime\\\":\\\"1212508800000\\\",\\\"companyOrgType\\\":\\\"个体工商户\\\",\\\"bzxrJsonObject\\\":[],\\\"orgNumber\\\":\\\"\\\",\\\"toTime\\\":\\\"1262188800000\\\"}\",\"ban\":\"0\",\"banReason\":\"\",\"banTime\":\"2024-03-07 19:47:41\",\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-CG-CODE_1-20240704-0003', NULL);
INSERT INTO `contract_audit_form` VALUES (1810588917297332225, 1810248889148915714, '[\"1806159142587854849\"]', '[\"1747526296545861634\",\"1810248698446495746\"]', 'CNY', 98520.00, '1', NULL, '2024-07-09 00:00:00', NULL, '1', '[\"0\"]', '123213', '1', '100', 'zxcmAdmin', '2024-07-09 16:16:52', 'zxcmAdmin', '2024-07-09 16:16:57', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '测试、没有联系人', '没有联系人', 'SP-20240709000012', '1', 'swhtsp', '1810588935349616640', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '合同审批', '沈总', 'N', NULL, NULL, NULL, '12312313', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1747526296545861634\",\"contractCounterpartName\":\"测试\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[{\\\"key\\\":1705477698829,\\\"name\\\":\\\"123\\\",\\\"tel\\\":\\\"123\\\",\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"remarks\\\":\\\"\\\"}]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":\"法人\",\"legalPersonIdCard\":\"151515151515151515\",\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-01-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-03-07\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[法人姓名： -> 法人]，[法人身份证： -> 151515151515151515]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":\"2024-01-18 14:58:44\",\"creditStatus\":\"normal\",\"contractCounterpartHead\":\"1\",\"businessScope\":null,\"headName\":null,\"averageScore\":\"4.3\",\"disputeStatus\":\"0\",\"tycResult\":\"{\\\"actualCapital\\\":\\\"\\\",\\\"zyrylist\\\":[],\\\"regStatus\\\":\\\"存续\\\",\\\"wfxxJsonObject\\\":[],\\\"estiblishTime\\\":\\\"1212508800000\\\",\\\"regInstitute\\\":\\\"通川区市场监督管理局\\\",\\\"businessScope\\\":\\\"日用杂品零售。\\\",\\\"regLocation\\\":\\\"达州市通川区健民路136号\\\",\\\"gdlist\\\":[],\\\"legalPersonName\\\":\\\"测试\\\",\\\"creditCode\\\":\\\"\\\",\\\"sxrJsonObject\\\":[],\\\"errlist\\\":[],\\\"dyJsonObject\\\":[],\\\"name\\\":\\\"测试\\\",\\\"approvedTime\\\":\\\"1212508800000\\\",\\\"fromTime\\\":\\\"1212508800000\\\",\\\"companyOrgType\\\":\\\"个体工商户\\\",\\\"bzxrJsonObject\\\":[],\\\"orgNumber\\\":\\\"\\\",\\\"toTime\\\":\\\"1262188800000\\\"}\",\"ban\":\"0\",\"banReason\":\"\",\"banTime\":\"2024-03-07 19:47:41\",\"signType\":\"2\",\"tab\":\"he\"},{\"id\":\"1810248698446495746\",\"contractCounterpartName\":\"没有联系人\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1808685021243236353\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-CG-CODE_1-20240709-0004', NULL);
INSERT INTO `contract_audit_form` VALUES (1810617214639013890, 1810601769835970562, '[\"1806159142587854849\"]', '[\"1810248698446495746\",\"1810248698446495746\"]', 'CNY', 98520.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '1', '[\"0\"]', '123123', '1', '100', 'zxcmAdmin', '2024-07-09 18:09:18', 'zxcmAdmin', '2024-07-09 18:09:28', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '没有联系人、没有联系人', '测试123', 'SP-20240709000013', '1', 'swhtsp', '1810617244758310912', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '合同审批', '沈总', 'N', NULL, NULL, NULL, '123123123', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1810248698446495746\",\"contractCounterpartName\":\"没有联系人\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1808685021243236353\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"},{\"id\":\"1810248698446495746\",\"contractCounterpartName\":\"没有联系人\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1808685021243236353\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-CG-CODE_1-20240709-0005', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1810619655627472897, 1810617324336840705, '[\"1806159142587854849\"]', '[\"1747526296545861634\"]', 'CNY', 98520.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-10 00:00:00', '2', '[\"0\"]', '士大夫士大夫士大夫', '1', '100', 'zxcmAdmin', '2024-07-09 18:19:00', 'zxcmAdmin', '2024-07-09 18:19:15', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '测试', '测试新合同', 'SP-20240709000014', '1', 'swhtsp', '1810619713076854784', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '合同审批', '沈总', 'N', NULL, NULL, NULL, '啊手动阀', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1747526296545861634\",\"contractCounterpartName\":\"测试\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[{\\\"key\\\":1705477698829,\\\"name\\\":\\\"123\\\",\\\"tel\\\":\\\"123\\\",\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"remarks\\\":\\\"\\\"}]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":\"法人\",\"legalPersonIdCard\":\"151515151515151515\",\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-01-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-03-07\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[法人姓名： -> 法人]，[法人身份证： -> 151515151515151515]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":\"2024-01-18 14:58:44\",\"creditStatus\":\"normal\",\"contractCounterpartHead\":\"1\",\"businessScope\":null,\"headName\":null,\"averageScore\":\"4.3\",\"disputeStatus\":\"0\",\"tycResult\":\"{\\\"actualCapital\\\":\\\"\\\",\\\"zyrylist\\\":[],\\\"regStatus\\\":\\\"存续\\\",\\\"wfxxJsonObject\\\":[],\\\"estiblishTime\\\":\\\"1212508800000\\\",\\\"regInstitute\\\":\\\"通川区市场监督管理局\\\",\\\"businessScope\\\":\\\"日用杂品零售。\\\",\\\"regLocation\\\":\\\"达州市通川区健民路136号\\\",\\\"gdlist\\\":[],\\\"legalPersonName\\\":\\\"测试\\\",\\\"creditCode\\\":\\\"\\\",\\\"sxrJsonObject\\\":[],\\\"errlist\\\":[],\\\"dyJsonObject\\\":[],\\\"name\\\":\\\"测试\\\",\\\"approvedTime\\\":\\\"1212508800000\\\",\\\"fromTime\\\":\\\"1212508800000\\\",\\\"companyOrgType\\\":\\\"个体工商户\\\",\\\"bzxrJsonObject\\\":[],\\\"orgNumber\\\":\\\"\\\",\\\"toTime\\\":\\\"1262188800000\\\"}\",\"ban\":\"0\",\"banReason\":\"\",\"banTime\":\"2024-03-07 19:47:41\",\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-CG-CODE_1-20240709-0006', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1810630273856176130, 1810629857240154114, '[\"1810239871089238018\"]', '[\"1747526296545861634\"]', 'CNY', 0.00, '2', NULL, '2024-07-09 00:00:00', '2024-07-17 00:00:00', '1', '[\"3\",\"2\"]', '1', '1', '100', 'zxcmAdmin', '2024-07-09 19:01:12', 'zxcmAdmin', '2024-07-09 19:01:12', '0', '00000000', '超级管理员', '总公司', '[]', '啊手动阀阿达啊爱的色放啊', '测试', '测试模板ui0709', NULL, '0', 'swhtsp', NULL, NULL, NULL, NULL, 'main', NULL, 0.00, 0.00, 0.00, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '1', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1810239871089238018\",\"signingSubjectCode\":\"手动阀手动阀\",\"signingSubjectName\":\"啊手动阀阿达啊爱的色放啊\",\"businessStatus\":\"1\",\"uscc\":\"啊手动阀阿达啊\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-07-08 17:09:53\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1747526296545861634\",\"contractCounterpartName\":\"测试\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[{\\\"key\\\":1705477698829,\\\"name\\\":\\\"123\\\",\\\"tel\\\":\\\"123\\\",\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"remarks\\\":\\\"\\\"}]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":\"法人\",\"legalPersonIdCard\":\"151515151515151515\",\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-01-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-03-07\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[法人姓名： -> 法人]，[法人身份证： -> 151515151515151515]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":\"2024-01-18 14:58:44\",\"creditStatus\":\"normal\",\"contractCounterpartHead\":\"1\",\"businessScope\":null,\"headName\":null,\"averageScore\":\"4.3\",\"disputeStatus\":\"0\",\"tycResult\":\"{\\\"actualCapital\\\":\\\"\\\",\\\"zyrylist\\\":[],\\\"regStatus\\\":\\\"存续\\\",\\\"wfxxJsonObject\\\":[],\\\"estiblishTime\\\":\\\"1212508800000\\\",\\\"regInstitute\\\":\\\"通川区市场监督管理局\\\",\\\"businessScope\\\":\\\"日用杂品零售。\\\",\\\"regLocation\\\":\\\"达州市通川区健民路136号\\\",\\\"gdlist\\\":[],\\\"legalPersonName\\\":\\\"测试\\\",\\\"creditCode\\\":\\\"\\\",\\\"sxrJsonObject\\\":[],\\\"errlist\\\":[],\\\"dyJsonObject\\\":[],\\\"name\\\":\\\"测试\\\",\\\"approvedTime\\\":\\\"1212508800000\\\",\\\"fromTime\\\":\\\"1212508800000\\\",\\\"companyOrgType\\\":\\\"个体工商户\\\",\\\"bzxrJsonObject\\\":[],\\\"orgNumber\\\":\\\"\\\",\\\"toTime\\\":\\\"1262188800000\\\"}\",\"ban\":\"0\",\"banReason\":\"\",\"banTime\":\"2024-03-07 19:47:41\",\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, '手动阀手动阀-YYS-CODE_1-20240709-0001', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1810640629789884417, 1810640415762939905, '[\"1806159142587854849\"]', '[\"1747526296545861634\"]', 'CNY', 985620.00, '1', NULL, '2024-07-09 00:00:00', NULL, '1', '[\"1\"]', '23423', '1', '100', 'zxcmAdmin', '2024-07-09 19:42:21', 'zxcmAdmin', '2024-07-09 22:31:11', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '测试', '无截止时间的合同', 'SP-20240709000015', '2', 'swhtsp', '1810640643656253440', NULL, NULL, NULL, 'main', NULL, 912611.11, 8.00, 73008.89, 'special', '', '', 'N', NULL, NULL, NULL, '234234', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1747526296545861634\",\"contractCounterpartName\":\"测试\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[{\\\"key\\\":1705477698829,\\\"name\\\":\\\"123\\\",\\\"tel\\\":\\\"123\\\",\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"remarks\\\":\\\"\\\"}]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":\"法人\",\"legalPersonIdCard\":\"151515151515151515\",\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-01-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-03-07\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[法人姓名： -> 法人]，[法人身份证： -> 151515151515151515]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":\"2024-01-18 14:58:44\",\"creditStatus\":\"normal\",\"contractCounterpartHead\":\"1\",\"businessScope\":null,\"headName\":null,\"averageScore\":\"4.3\",\"disputeStatus\":\"0\",\"tycResult\":\"{\\\"actualCapital\\\":\\\"\\\",\\\"zyrylist\\\":[],\\\"regStatus\\\":\\\"存续\\\",\\\"wfxxJsonObject\\\":[],\\\"estiblishTime\\\":\\\"1212508800000\\\",\\\"regInstitute\\\":\\\"通川区市场监督管理局\\\",\\\"businessScope\\\":\\\"日用杂品零售。\\\",\\\"regLocation\\\":\\\"达州市通川区健民路136号\\\",\\\"gdlist\\\":[],\\\"legalPersonName\\\":\\\"测试\\\",\\\"creditCode\\\":\\\"\\\",\\\"sxrJsonObject\\\":[],\\\"errlist\\\":[],\\\"dyJsonObject\\\":[],\\\"name\\\":\\\"测试\\\",\\\"approvedTime\\\":\\\"1212508800000\\\",\\\"fromTime\\\":\\\"1212508800000\\\",\\\"companyOrgType\\\":\\\"个体工商户\\\",\\\"bzxrJsonObject\\\":[],\\\"orgNumber\\\":\\\"\\\",\\\"toTime\\\":\\\"1262188800000\\\"}\",\"ban\":\"0\",\"banReason\":\"\",\"banTime\":\"2024-03-07 19:47:41\",\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-CG-CODE_1-20240709-0007', 'open');
INSERT INTO `contract_audit_form` VALUES (1810694146365943810, 1810642048957808642, '[\"1806159142587854849\"]', '[\"1747526296545861634\"]', 'CNY', 9850.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-09 00:00:00', '1', '[\"0\"]', '士大夫胜多负少', '1', '100', 'zxcmAdmin', '2024-07-09 23:15:00', 'zxcmAdmin', '2024-07-09 23:15:06', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '测试', '选择的内容', 'SP-20240709000016', '1', 'swhtsp', '1810694163482898432', NULL, NULL, NULL, 'main', NULL, 9120.37, 8.00, 729.63, 'special', '合同审批', '沈总', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1747526296545861634\",\"contractCounterpartName\":\"测试\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[{\\\"key\\\":1705477698829,\\\"name\\\":\\\"123\\\",\\\"tel\\\":\\\"123\\\",\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"remarks\\\":\\\"\\\"}]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":\"法人\",\"legalPersonIdCard\":\"151515151515151515\",\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-01-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-03-07\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[法人姓名： -> 法人]，[法人身份证： -> 151515151515151515]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":\"2024-01-18 14:58:44\",\"creditStatus\":\"normal\",\"contractCounterpartHead\":\"1\",\"businessScope\":null,\"headName\":null,\"averageScore\":\"4.3\",\"disputeStatus\":\"0\",\"tycResult\":\"{\\\"actualCapital\\\":\\\"\\\",\\\"zyrylist\\\":[],\\\"regStatus\\\":\\\"存续\\\",\\\"wfxxJsonObject\\\":[],\\\"estiblishTime\\\":\\\"1212508800000\\\",\\\"regInstitute\\\":\\\"通川区市场监督管理局\\\",\\\"businessScope\\\":\\\"日用杂品零售。\\\",\\\"regLocation\\\":\\\"达州市通川区健民路136号\\\",\\\"gdlist\\\":[],\\\"legalPersonName\\\":\\\"测试\\\",\\\"creditCode\\\":\\\"\\\",\\\"sxrJsonObject\\\":[],\\\"errlist\\\":[],\\\"dyJsonObject\\\":[],\\\"name\\\":\\\"测试\\\",\\\"approvedTime\\\":\\\"1212508800000\\\",\\\"fromTime\\\":\\\"1212508800000\\\",\\\"companyOrgType\\\":\\\"个体工商户\\\",\\\"bzxrJsonObject\\\":[],\\\"orgNumber\\\":\\\"\\\",\\\"toTime\\\":\\\"1262188800000\\\"}\",\"ban\":\"0\",\"banReason\":\"\",\"banTime\":\"2024-03-07 19:47:41\",\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-CG-CODE_1-20240709-0008', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1810697077957947393, 1810696805344964610, '[\"1806159142587854849\"]', '[\"1747526296545861634\"]', 'CNY', 98520.00, '1', NULL, '2024-07-09 00:00:00', '2024-07-23 00:00:00', '2', '[\"0\"]', '12312313213123', '1', '100', '18306806281', '2024-07-09 23:26:39', 'zxcmAdmin', '2024-07-29 20:03:23', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '测试', '新发起草拟', 'SP-20240709000017', '2', 'swhtsp', '1810698609617104896', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '印章负责人审批', '印章负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"\\\",\\\"key\\\":\\\"1808685023852093441\\\",\\\"name\\\":\\\"沈总\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"18306806281\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1747526296545861634\",\"contractCounterpartName\":\"测试\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[{\\\"key\\\":1705477698829,\\\"name\\\":\\\"123\\\",\\\"tel\\\":\\\"123\\\",\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"remarks\\\":\\\"\\\"}]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":\"法人\",\"legalPersonIdCard\":\"151515151515151515\",\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-01-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-03-07\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[法人姓名： -> 法人]，[法人身份证： -> 151515151515151515]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":\"2024-01-18 14:58:44\",\"creditStatus\":\"normal\",\"contractCounterpartHead\":\"1\",\"businessScope\":null,\"headName\":null,\"averageScore\":\"4.3\",\"disputeStatus\":\"0\",\"tycResult\":\"{\\\"actualCapital\\\":\\\"\\\",\\\"zyrylist\\\":[],\\\"regStatus\\\":\\\"存续\\\",\\\"wfxxJsonObject\\\":[],\\\"estiblishTime\\\":\\\"1212508800000\\\",\\\"regInstitute\\\":\\\"通川区市场监督管理局\\\",\\\"businessScope\\\":\\\"日用杂品零售。\\\",\\\"regLocation\\\":\\\"达州市通川区健民路136号\\\",\\\"gdlist\\\":[],\\\"legalPersonName\\\":\\\"测试\\\",\\\"creditCode\\\":\\\"\\\",\\\"sxrJsonObject\\\":[],\\\"errlist\\\":[],\\\"dyJsonObject\\\":[],\\\"name\\\":\\\"测试\\\",\\\"approvedTime\\\":\\\"1212508800000\\\",\\\"fromTime\\\":\\\"1212508800000\\\",\\\"companyOrgType\\\":\\\"个体工商户\\\",\\\"bzxrJsonObject\\\":[],\\\"orgNumber\\\":\\\"\\\",\\\"toTime\\\":\\\"1262188800000\\\"}\",\"ban\":\"0\",\"banReason\":\"\",\"banTime\":\"2024-03-07 19:47:41\",\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-CG-CODE_1-20240709-0009', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1810860515048898560, 1810860514918875137, '[\"1806159142587854849\"]', '[\"1747526296545861634\"]', 'CNY', 0.00, '0', NULL, '2022-08-01 00:00:00', '2022-08-31 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-07-10 10:16:06', 'zxcmAdmin', '2024-07-10 10:16:06', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '测试', '存量合同名称1不可重复', 'CLHTCODE1', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0.00, 5.00, 0.00, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":null,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":\"1\",\"contractCounterpartName\":\"测试\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1747526296545861634\",\"legalPersonIdCard\":\"151515151515151515\",\"legalPersonName\":\"法人\",\"params\":{},\"registeredCapital\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-01-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-03-07\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[法人姓名： -> 法人]，[法人身份证： -> 151515151515151515]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":null}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE1', NULL);
INSERT INTO `contract_audit_form` VALUES (1810860690060427264, 1810860689955569665, '[\"1806159142587854849\"]', '[\"1747526296545861634\"]', 'CNY', 0.00, '0', NULL, '2022-08-01 00:00:00', NULL, '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-07-10 10:16:47', 'zxcmAdmin', '2024-07-10 10:16:47', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '测试', '存量合同名称1不可重复', 'CLHTCODE2', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0.00, 5.00, 0.00, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":null,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":\"1\",\"contractCounterpartName\":\"测试\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1747526296545861634\",\"legalPersonIdCard\":\"151515151515151515\",\"legalPersonName\":\"法人\",\"params\":{},\"registeredCapital\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-01-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-03-07\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[法人姓名： -> 法人]，[法人身份证： -> 151515151515151515]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":null}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE2', NULL);
INSERT INTO `contract_audit_form` VALUES (1810864210360745984, 1810864210243305473, '[\"1806159142587854849\"]', '[\"1747526296545861634\"]', 'CNY', 0.00, '0', NULL, '2022-08-01 00:00:00', NULL, '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-07-10 10:30:47', 'zxcmAdmin', '2024-07-10 10:30:47', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '测试', '存量合同名称1不可重复', 'CLHTCODE3', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0.00, 5.00, 0.00, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":null,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":\"1\",\"contractCounterpartName\":\"测试\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1747526296545861634\",\"legalPersonIdCard\":\"151515151515151515\",\"legalPersonName\":\"法人\",\"params\":{},\"registeredCapital\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-01-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-03-07\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[法人姓名： -> 法人]，[法人身份证： -> 151515151515151515]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":null}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE3', '无固定期限');
INSERT INTO `contract_audit_form` VALUES (1810866727526141952, 1810866727341592576, '[\"1806159142587854849\"]', '[\"1747526296545861634\"]', 'CNY', 0.00, '0', NULL, '2022-08-01 00:00:00', NULL, '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-07-10 10:41:16', 'zxcmAdmin', '2024-07-10 10:41:16', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '测试', '存量合同名称1不可重复', 'CLHTCODE4', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0.00, 5.00, 0.00, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":null,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":\"1\",\"contractCounterpartName\":\"测试\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1747526296545861634\",\"legalPersonIdCard\":\"151515151515151515\",\"legalPersonName\":\"法人\",\"params\":{},\"registeredCapital\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-01-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-03-07\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[法人姓名： -> 法人]，[法人身份证： -> 151515151515151515]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":null}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE4', '无固定期限');
INSERT INTO `contract_audit_form` VALUES (1810867720414367744, 1810867720284344320, '[\"1806159142587854849\"]', '[\"1747526296545861634\"]', 'CNY', 0.00, '0', NULL, '2022-08-01 00:00:00', NULL, '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-07-10 10:44:44', 'zxcmAdmin', '2024-07-10 10:44:44', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '测试', '存量合同名称1不可重复', 'CLHTCODE5', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0.00, 5.00, 0.00, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":null,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":\"1\",\"contractCounterpartName\":\"测试\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1747526296545861634\",\"legalPersonIdCard\":\"151515151515151515\",\"legalPersonName\":\"法人\",\"params\":{},\"registeredCapital\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-01-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-03-07\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[法人姓名： -> 法人]，[法人身份证： -> 151515151515151515]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":null}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE5', 'open');
INSERT INTO `contract_audit_form` VALUES (1814908858674827266, 1814908211061706754, '[\"1806159142587854849\"]', '[\"1814274952422256642\"]', 'CNY', 3454355345.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '1', '[\"0\"]', '十分士大夫犯得上发', '1', '100', 'zxcmAdmin', '2024-07-21 14:22:46', 'zxcmAdmin', '2024-08-06 22:50:26', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '测试123', '测试合同草拟', 'SP-20240721000018', '2', 'swhtsp', '1814908879696678912', NULL, NULL, NULL, 'main', NULL, 3198477171.30, 8.00, 255878173.70, 'special', '', '', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814274952422256642\",\"contractCounterpartName\":\"测试123\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-DSF-CODE_1-20240721-0001', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1814910256233697281, 1814909463346663425, '[\"1806159142587854849\"]', '[\"1814274952422256642\"]', 'CNY', 980243.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '2', '[\"0\"]', '手动阀手动阀', '1', '1810908835008000002', 'zxcmAdmin', '2024-07-21 14:28:19', 'zxcmAdmin', '2024-07-21 14:35:04', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '测试123', '选定部门提交合同', 'SP-20240721000019', '2', 'swhtsp', '1814910277444292608', NULL, NULL, NULL, 'main', NULL, 907632.41, 8.00, 72610.59, 'special', '', '', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814274952422256642\",\"contractCounterpartName\":\"测试123\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-DSF-部门1-20240721-0002', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1814927141587243009, 1814923928037347329, '[\"1806159142587854849\"]', '[\"1814274952422256642\"]', 'CNY', 982374924.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '1', '[\"0\"]', '士大夫大师傅', '1', '1810908835008000002', 'zxcmAdmin', '2024-07-21 15:35:25', 'zxcmAdmin', '2024-07-21 15:35:29', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '测试123', '测试合同', 'SP-20240721000020', '1', 'swhtsp', '1814927158750334976', NULL, NULL, NULL, 'main', NULL, 909606411.11, 8.00, 72768512.89, 'special', '合同修订', '超级管理员', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814274952422256642\",\"contractCounterpartName\":\"测试123\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, NULL, 'fixed');
INSERT INTO `contract_audit_form` VALUES (1814948808543490050, 1811407314323034113, '[\"1806159142587854849\"]', '[\"1814274952422256642\"]', 'CNY', 5756765.00, '2', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '1', '[\"0\"]', '撒旦发大师傅', '1', '1810908835008000002', 'zxcmAdmin', '2024-07-21 17:01:31', 'zxcmAdmin', '2024-07-29 19:47:57', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '测试123', '手动阀手动阀', 'SP-20240721000021', '2', 'swhtsp', '1814948834036596736', NULL, NULL, NULL, 'main', NULL, 5330337.96, 8.00, 426427.04, 'special', '印章负责人审批', '印章负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814274952422256642\",\"contractCounterpartName\":\"测试123\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', '{}', NULL, NULL, 'DEMO-CG-部门1-20240729-0010', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1815046804601884674, 1815046566747099138, '[\"1806159142587854849\"]', '[\"1747526296545861634\"]', 'CNY', 98520.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '1', '[\"0\"]', '12312312', '1', '100', 'zxcmAdmin', '2024-07-21 23:30:55', 'zxcmAdmin', '2024-07-21 23:33:28', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '谱尼测试集团股份有限公司', '测试合同草拟', 'SP-20240721000022', '2', 'swhtsp', '1815046836071874560', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '印章负责人审批', '印章负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1747526296545861634\",\"contractCounterpartName\":\"谱尼测试集团股份有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91110108740053589U\",\"companyType\":\"0\",\"contacts\":\"[{\\\"key\\\":1705477698829,\\\"name\\\":\\\"123\\\",\\\"tel\\\":\\\"123\\\",\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"remarks\\\":\\\"\\\"}]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":\"法人\",\"legalPersonIdCard\":\"151515151515151515\",\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-01-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-03-07\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[信用状态：normal -> ]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-05-23\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[法人姓名： -> 法人]，[法人身份证： -> 151515151515151515]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-07-19\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[相对方名称：测试 -> 谱尼测试集团股份有限公司]，[统一社会信用代码： -> 111111111111111111]\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-07-19\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[统一社会信用代码：111111111111111111 -> 91110108740053589U]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":\"2024-01-18 14:58:44\",\"creditStatus\":\"normal\",\"contractCounterpartHead\":\"1\",\"businessScope\":null,\"headName\":null,\"averageScore\":\"4.3\",\"disputeStatus\":\"0\",\"tycResult\":\"{\\\"actualCapital\\\":\\\"\\\",\\\"zyrylist\\\":[],\\\"regStatus\\\":\\\"存续\\\",\\\"wfxxJsonObject\\\":[],\\\"estiblishTime\\\":\\\"1212508800000\\\",\\\"regInstitute\\\":\\\"通川区市场监督管理局\\\",\\\"businessScope\\\":\\\"日用杂品零售。\\\",\\\"regLocation\\\":\\\"达州市通川区健民路136号\\\",\\\"gdlist\\\":[],\\\"legalPersonName\\\":\\\"测试\\\",\\\"creditCode\\\":\\\"\\\",\\\"sxrJsonObject\\\":[],\\\"errlist\\\":[],\\\"dyJsonObject\\\":[],\\\"name\\\":\\\"测试\\\",\\\"approvedTime\\\":\\\"1212508800000\\\",\\\"fromTime\\\":\\\"1212508800000\\\",\\\"companyOrgType\\\":\\\"个体工商户\\\",\\\"bzxrJsonObject\\\":[],\\\"orgNumber\\\":\\\"\\\",\\\"toTime\\\":\\\"1262188800000\\\"}\",\"ban\":\"0\",\"banReason\":\"\",\"banTime\":\"2024-03-07 19:47:41\",\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-DSF-CODE_1-20240721-0003', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1816368852918120450, 1815048853750075394, '[\"1806159142587854849\"]', '[\"1814270496569597954\"]', 'CNY', 98520.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '2', '[\"0\"]', '123123213', '1', '100', 'zxcmAdmin', '2024-07-25 15:04:16', 'zxcmAdmin', '2024-07-25 15:04:21', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '晋中信息学院', '法国德国', 'SP-20240725000023', '1', 'swhtsp', '1816368874380374016', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '合同修订', '超级管理员', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270496569597954\",\"contractCounterpartName\":\"晋中信息学院\",\"contractCounterpartCode\":null,\"uscc\":\"52140000556572055A\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, NULL, 'fixed');
INSERT INTO `contract_audit_form` VALUES (1816371446906400769, 1816369955067965442, '[\"1806159142587854849\"]', '[\"1814270496569597954\"]', 'CNY', 9856.20, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '1', '[\"0\"]', '摘要', '1', '100', 'zxcmAdmin', '2024-07-25 15:14:34', 'zxcmAdmin', '2024-07-25 15:14:38', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '晋中信息学院', '测试合同审批', 'SP-20240725000024', '1', 'swhtsp', '1816371462798618624', NULL, NULL, NULL, 'main', NULL, 9126.11, 8.00, 730.09, 'special', '合同修订', '超级管理员', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270496569597954\",\"contractCounterpartName\":\"晋中信息学院\",\"contractCounterpartCode\":null,\"uscc\":\"52140000556572055A\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, NULL, 'fixed');
INSERT INTO `contract_audit_form` VALUES (1817735160570175490, 1816750270852640769, '[\"1806159142587854849\"]', '[\"1814270496569597954\"]', 'CNY', 98562.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '2', '[\"0\"]', '1231231232131231', '1', '100', 'zxcmAdmin', '2024-07-29 09:33:29', 'zxcmAdmin', '2024-08-11 15:35:29', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '晋中信息学院', '新建测试文档', 'SP-20240729000025', '2', 'swhtsp', '1817735181495558144', NULL, NULL, NULL, 'main', NULL, 91261.11, 8.00, 7300.89, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270496569597954\",\"contractCounterpartName\":\"晋中信息学院\",\"contractCounterpartCode\":null,\"uscc\":\"52140000556572055A\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-CODE_1-20240808-0011', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1817889309303517185, 1817888403015086081, '[\"1806159142587854849\"]', '[\"1814270301911949314\"]', 'CNY', 98520.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '1', '[\"0\"]', '123123', '1', '100', 'zxcmAdmin', '2024-07-29 19:46:01', 'zxcmAdmin', '2024-08-07 19:47:57', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '晋中信息学院1', '测试一下', 'SP-20240729000026', '2', 'swhtsp', '1817889336805568512', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270301911949314\",\"contractCounterpartName\":\"晋中信息学院1\",\"contractCounterpartCode\":null,\"uscc\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-07-19\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[相对方名称：晋中信息学院 -> 晋中信息学院1]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-CODE_1-20240807-0009', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1817893585040039938, 1817893396468326402, '[\"1806159142587854849\"]', '[\"1814270496569597954\"]', 'CNY', 985620.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '2', '[\"0\"]', '123123123', '1', '100', 'zxcmAdmin', '2024-07-29 20:03:00', 'zxcmAdmin', '2024-08-07 10:19:25', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '晋中信息学院', '测试草拟', 'SP-20240729000027', '2', 'swhtsp', '1817893602618368000', NULL, NULL, NULL, 'main', NULL, 912611.11, 8.00, 73008.89, 'special', '待复核', '复核负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270496569597954\",\"contractCounterpartName\":\"晋中信息学院\",\"contractCounterpartCode\":null,\"uscc\":\"52140000556572055A\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-CODE_1-20240807-0010', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1817894525281361922, 1817894112729620481, '[\"1806159142587854849\"]', '[\"1814270496569597954\"]', 'CNY', 98560.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '1', '[\"0\"]', '12312312312', '1810908847511220225', '100', 'zxcmAdmin', '2024-07-29 20:06:44', 'zxcmAdmin', '2024-08-18 17:13:08', '0', '00000000', '管理员', '总公司', '[]', '肇新合同有限公司', '晋中信息学院', '重新走一个', 'SP-20240729000028', '2', 'swhtsp', '1817894538002685952', NULL, NULL, NULL, 'main', NULL, 91259.26, 8.00, 7300.74, 'special', '待复核', '复核负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1810908847511220225\\\",\\\"name\\\":\\\"管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"zxcmAdmin\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270496569597954\",\"contractCounterpartName\":\"晋中信息学院\",\"contractCounterpartCode\":null,\"uscc\":\"52140000556572055A\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-CODE_1-20240729-0003', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1817896029207781378, 1817895873519411201, '[\"1806159142587854849\"]', '[\"1814270496569597954\"]', 'CNY', 98520.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '1', '[\"0\"]', '123123213213', '1810908847511220225', '100', 'zxcmAdmin', '2024-07-29 20:12:43', 'zxcmAdmin', '2024-07-29 20:16:22', '0', '00000000', '管理员', '总公司', '[]', '肇新合同有限公司', '晋中信息学院', '走起', 'SP-20240729000029', '2', 'swhtsp', '1817896098254413824', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '印章负责人审批', '印章负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1810908847511220225\\\",\\\"name\\\":\\\"管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"zxcmAdmin\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270496569597954\",\"contractCounterpartName\":\"晋中信息学院\",\"contractCounterpartCode\":null,\"uscc\":\"52140000556572055A\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-CODE_1-20240729-0002', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1818089849379725313, 1818089611055177729, '[\"1806159142587854849\"]', '[\"1814270765499981826\"]', 'CNY', 98520.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '1', '[\"0\"]', '12312312323', '1810908847511220225', '100', 'zxcmAdmin', '2024-07-30 09:02:53', 'zxcmAdmin', '2024-08-18 17:10:08', '0', '00000000', '管理员', '总公司', '[]', '肇新合同有限公司', '深圳壹基金公益基金会', '测试', 'SP-20240730000030', '2', 'swhtsp', '1818089872595197952', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '待复核', '复核负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1810908847511220225\\\",\\\"name\\\":\\\"管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"zxcmAdmin\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270765499981826\",\"contractCounterpartName\":\"深圳壹基金公益基金会\",\"contractCounterpartCode\":null,\"uscc\":\"53440300567057518C\",\"companyType\":\"0\",\"contacts\":\"[{\\\"key\\\":1721444380492,\\\"name\\\":\\\"123\\\",\\\"tel\\\":\\\"0086zxcmAdmin\\\",\\\"email\\\":\\\"\\\",\\\"remarks\\\":\\\"备注\\\",\\\"address\\\":\\\"地址\\\"}]\",\"bankJson\":\"[]\",\"registeredCapital\":\"5000万\",\"address\":\"广东\",\"legalPersonName\":\"马蔚华\",\"legalPersonIdCard\":null,\"businessStatus\":\"normal\",\"businessStartDate\":\"2010-12-03\",\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-07-20\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-07-20\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-07-26\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[经营状态： -> 正常]，[法人姓名： -> 马蔚华]，[注册开始时间： -> 2010-12-03]，[注册资本： -> 5000万]，[注册地址： -> 广东]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-CODE_1-20240730-0004', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1818094531682533378, 1818094334281809922, '[\"1806159142587854849\"]', '[\"1814270765499981826\"]', 'CNY', 98520.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '1', '[\"0\"]', '123123', '1810908847511220225', '100', 'zxcmAdmin', '2024-07-30 09:21:30', 'zxcmAdmin', '2024-07-30 15:42:04', '0', '00000000', '管理员', '总公司', '[]', '肇新合同有限公司', '深圳壹基金公益基金会', '势力扩大就发生了', 'SP-20240730000031', '2', 'swhtsp', '1818094546408734720', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '', '', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1810908847511220225\\\",\\\"name\\\":\\\"管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"zxcmAdmin\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270765499981826\",\"contractCounterpartName\":\"深圳壹基金公益基金会\",\"contractCounterpartCode\":null,\"uscc\":\"53440300567057518C\",\"companyType\":\"0\",\"contacts\":\"[{\\\"key\\\":1721444380492,\\\"name\\\":\\\"123\\\",\\\"tel\\\":\\\"0086zxcmAdmin\\\",\\\"email\\\":\\\"\\\",\\\"remarks\\\":\\\"备注\\\",\\\"address\\\":\\\"地址\\\"}]\",\"bankJson\":\"[]\",\"registeredCapital\":\"5000万\",\"address\":\"广东\",\"legalPersonName\":\"马蔚华\",\"legalPersonIdCard\":null,\"businessStatus\":\"normal\",\"businessStartDate\":\"2010-12-03\",\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-07-20\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-07-20\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-07-26\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[经营状态： -> 正常]，[法人姓名： -> 马蔚华]，[注册开始时间： -> 2010-12-03]，[注册资本： -> 5000万]，[注册地址： -> 广东]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-CODE_1-20240730-0005', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1818102459571380226, 1818102282198458369, '[\"1806159142587854849\"]', '[\"1814270496569597954\"]', 'CNY', 98520.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '1', '[\"0\"]', '1231233', '1810908847511220225', '100', 'zxcmAdmin', '2024-07-30 09:53:00', 'zxcmAdmin', '2024-07-30 11:10:24', '0', '00000000', '管理员', '总公司', '[]', '肇新合同有限公司', '晋中信息学院', '手动阀手动阀', 'SP-20240730000032', '2', 'swhtsp', '1818102478802264064', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '', '', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1810908847511220225\\\",\\\"name\\\":\\\"管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"zxcmAdmin\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270496569597954\",\"contractCounterpartName\":\"晋中信息学院\",\"contractCounterpartCode\":null,\"uscc\":\"52140000556572055A\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-CODE_1-20240730-0006', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1818220656727445505, 1818217291566043138, '[\"1806159142587854849\"]', '[\"1814270496569597954\"]', 'CNY', 98520.00, '1', NULL, '2024-07-01 00:00:00', '2024-07-31 00:00:00', '2', '[\"0\"]', '1231323', '1', '100', 'zxcmAdmin', '2024-07-30 17:42:40', 'zxcmAdmin', '2024-08-09 16:09:18', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '晋中信息学院', 'sdfsdf', 'SP-20240730000033', '2', 'swhtsp', '1818220671210377216', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '', '', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270496569597954\",\"contractCounterpartName\":\"晋中信息学院\",\"contractCounterpartCode\":null,\"uscc\":\"52140000556572055A\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-CODE_1-20240730-0007', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1820301189938679810, 1820101241309761537, '[\"1806159142587854849\"]', '[\"1814270102091112450\"]', 'CNY', 98520.00, '1', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '2', '[\"0\"]', '123123', '1', '100', 'zxcmAdmin', '2024-08-05 11:29:58', 'zxcmAdmin', '2024-08-09 12:54:22', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '山西肇新科技有限公司', '12发士大夫士大夫', 'SP-20240805000034', '1', 'swhtsp', '1820301205549879296', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '审批人', '超级管理员', 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270102091112450\",\"contractCounterpartName\":\"山西肇新科技有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91140105MA0LLW8Q1D\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"100万人民币\",\"address\":\"山西\",\"legalPersonName\":\"范忠\",\"legalPersonIdCard\":null,\"businessStatus\":\"1\",\"businessStartDate\":\"2021-08-25\",\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-07-26\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[经营状态： -> 存续]，[法人姓名： -> 范忠]，[注册开始时间： -> 2021-08-25]，[注册资本： -> 100万人民币]，[注册地址： -> 山西]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, NULL, 'fixed');
INSERT INTO `contract_audit_form` VALUES (1820362749331640321, 1820362424772202498, '[\"1806159142587854849\"]', '[\"1814270496569597954\"]', 'CNY', 98520.00, '1', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '1', '[\"0\"]', '手动阀手动阀', '1', '100', 'zxcmAdmin', '2024-08-05 15:34:35', 'zxcmAdmin', '2024-08-09 16:09:47', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '晋中信息学院', '新流程', 'SP-20240805000035', '2', 'swhtsp', '1820362764741513216', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '待复核', '复核负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270496569597954\",\"contractCounterpartName\":\"晋中信息学院\",\"contractCounterpartCode\":null,\"uscc\":\"52140000556572055A\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-CODE_1-20240809-0012', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1820407764200198146, 1820407120244510721, '[\"1806159142587854849\"]', '[\"1814270765499981826\"]', 'CNY', 98950.00, '1', NULL, '2024-08-01 00:00:00', '2024-08-29 00:00:00', '2', '[\"0\"]', '12313123', '1', '100', 'zxcmAdmin', '2024-08-05 18:33:27', 'zxcmAdmin', '2024-08-06 22:49:08', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '深圳壹基金公益基金会', '可怜见立刻是', 'SP-20240805000036', '2', 'swhtsp', '1820407800459956224', NULL, NULL, NULL, 'main', NULL, 91620.37, 8.00, 7329.63, 'special', '', '', 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270765499981826\",\"contractCounterpartName\":\"深圳壹基金公益基金会\",\"contractCounterpartCode\":null,\"uscc\":\"53440300567057518C\",\"companyType\":\"0\",\"contacts\":\"[{\\\"key\\\":1721444380492,\\\"name\\\":\\\"123\\\",\\\"tel\\\":\\\"0086zxcmAdmin\\\",\\\"email\\\":\\\"\\\",\\\"remarks\\\":\\\"备注\\\",\\\"address\\\":\\\"地址\\\"}]\",\"bankJson\":\"[]\",\"registeredCapital\":\"5000万\",\"address\":\"广东\",\"legalPersonName\":\"马蔚华\",\"legalPersonIdCard\":null,\"businessStatus\":\"normal\",\"businessStartDate\":\"2010-12-03\",\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-07-20\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-07-20\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-07-26\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[经营状态： -> 正常]，[法人姓名： -> 马蔚华]，[注册开始时间： -> 2010-12-03]，[注册资本： -> 5000万]，[注册地址： -> 广东]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-CODE_1-20240805-0008', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1821384120857792514, 1821008404844691458, '[\"1806159142587854849\"]', '[\"1814270496569597954\"]', 'CNY', 98520.00, '1', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '2', '[\"0\"]', '123123123', '1', '100', 'zxcmAdmin', '2024-08-08 11:13:09', 'zxcmAdmin', '2024-08-08 11:13:54', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '晋中信息学院', '测试协同', 'SP-20240808000037', '1', 'swhtsp', '1821384306980032512', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '合同修订', '超级管理员', 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270496569597954\",\"contractCounterpartName\":\"晋中信息学院\",\"contractCounterpartCode\":null,\"uscc\":\"52140000556572055A\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, NULL, 'fixed');
INSERT INTO `contract_audit_form` VALUES (1821390055756009473, 1821389804848549889, '[\"1806159142587854849\"]', '[\"1814270496569597954\"]', 'CNY', 98520.00, '1', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '2', '[\"0\"]', '123123', '1', '100', 'zxcmAdmin', '2024-08-08 11:36:44', 'zxcmAdmin', '2024-08-12 14:57:06', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '晋中信息学院', '测试审批', 'SP-20240808000038', '1', 'swhtsp', '1821390153399406592', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '审批人', '管理员', 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270496569597954\",\"contractCounterpartName\":\"晋中信息学院\",\"contractCounterpartCode\":null,\"uscc\":\"52140000556572055A\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, NULL, 'fixed');
INSERT INTO `contract_audit_form` VALUES (1821391944128139266, 1821391546399068162, '[\"1806159142587854849\"]', '[\"1814270765499981826\"]', 'CNY', 98520.00, '1', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '2', '[\"0\"]', '请问请问请问请问', '1', '100', 'zxcmAdmin', '2024-08-08 11:44:14', 'zxcmAdmin', '2024-08-08 11:44:25', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '深圳壹基金公益基金会', '士大夫', 'SP-20240808000039', '1', 'swhtsp', '1821391960381067264', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '合同修订', '超级管理员', 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270765499981826\",\"contractCounterpartName\":\"深圳壹基金公益基金会\",\"contractCounterpartCode\":null,\"uscc\":\"53440300567057518C\",\"companyType\":\"0\",\"contacts\":\"[{\\\"key\\\":1721444380492,\\\"name\\\":\\\"123\\\",\\\"tel\\\":\\\"0086zxcmAdmin\\\",\\\"email\\\":\\\"\\\",\\\"remarks\\\":\\\"备注\\\",\\\"address\\\":\\\"地址\\\"}]\",\"bankJson\":\"[]\",\"registeredCapital\":\"5000万\",\"address\":\"广东\",\"legalPersonName\":\"马蔚华\",\"legalPersonIdCard\":null,\"businessStatus\":\"normal\",\"businessStartDate\":\"2010-12-03\",\"businessEndDate\":null,\"remarks\":\"[{\\\"date\\\":\\\"2024-07-20\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-07-20\\\",\\\"userId\\\":1,\\\"result\\\":\\\"联系人修改\\\",\\\"username\\\":\\\"超级管理员\\\"},{\\\"date\\\":\\\"2024-07-26\\\",\\\"userId\\\":1,\\\"result\\\":\\\"[经营状态： -> 正常]，[法人姓名： -> 马蔚华]，[注册开始时间： -> 2010-12-03]，[注册资本： -> 5000万]，[注册地址： -> 广东]\\\",\\\"username\\\":\\\"超级管理员\\\"}]\",\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, NULL, 'fixed');
INSERT INTO `contract_audit_form` VALUES (1821485873422929921, 1821485622511276033, '[\"1806159142587854849\"]', '[\"1814270496569597954\"]', 'CNY', 98520.00, '1', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '2', '[\"0\"]', '123123123', '1', '100', 'zxcmAdmin', '2024-08-08 17:57:28', 'zxcmAdmin', '2024-08-12 17:54:02', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '晋中信息学院', '测试合同', 'SP-20240808000040', '1', 'swhtsp', '1821485903357677568', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '审批人', '管理员', 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270496569597954\",\"contractCounterpartName\":\"晋中信息学院\",\"contractCounterpartCode\":null,\"uscc\":\"52140000556572055A\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', '{}', NULL, NULL, NULL, 'fixed');
INSERT INTO `contract_audit_form` VALUES (1822805221605396482, 1822530728483954690, '[\"1806159142587854849\"]', '[\"1814270496569597954\"]', 'CNY', 98520.00, '1', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '2', '[\"0\"]', '112313123123123', '1', '100', 'zxcmAdmin', '2024-08-12 09:20:06', 'zxcmAdmin', '2024-08-12 09:21:21', '0', '00000000', '超级管理员', '总公司', '[]', '肇新合同有限公司', '晋中信息学院', '234234234撒旦发射点', 'SP-20240812000041', '2', 'swhtsp', '1822805249216499712', '1820407120244510721', '可怜见立刻是', 'DEMO-YYS-CODE_1-20240805-0008', 'main', '2024-08-12 09:20:05', 91222.22, 8.00, 7297.78, 'special', '印章负责人审批', '印章负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1814270496569597954\",\"contractCounterpartName\":\"晋中信息学院\",\"contractCounterpartCode\":null,\"uscc\":\"52140000556572055A\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":null,\"address\":null,\"legalPersonName\":null,\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":null,\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":\"1810908847511220225\",\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-CODE_1-20240812-0013', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344579441500160, 1824344579353419777, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-01 00:00:00', '2022-08-31 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档1', 'CLHTCODE111', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE111', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344579533774848, 1824344579475054593, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-02 00:00:00', '2022-09-01 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档2', 'CLHTCODE112', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE112', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344579621855232, 1824344579563134977, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-03 00:00:00', '2022-09-02 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档3', 'CLHTCODE113', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE113', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344579714129920, 1824344579651215361, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-04 00:00:00', '2022-09-03 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档4', 'CLHTCODE114', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE114', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344579810598912, 1824344579743490049, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-05 00:00:00', '2022-09-04 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档5', 'CLHTCODE115', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE115', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344579907067904, 1824344579839959041, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-06 00:00:00', '2022-09-05 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档6', 'CLHTCODE116', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE116', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344580007731200, 1824344579940622337, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-07 00:00:00', '2022-09-06 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档7', 'CLHTCODE117', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE117', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344580125171712, 1824344580041285633, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-08 00:00:00', '2022-09-07 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档8', 'CLHTCODE118', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE118', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344580234223616, 1824344580162920449, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-09 00:00:00', '2022-09-08 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档9', 'CLHTCODE119', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE119', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344580330692608, 1824344580263583745, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-10 00:00:00', '2022-09-09 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档10', 'CLHTCODE120', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE120', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344580427161600, 1824344580355858433, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-11 00:00:00', '2022-09-10 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档11', 'CLHTCODE121', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE121', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344580578156544, 1824344580469104641, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-12 00:00:00', '2022-09-11 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档12', 'CLHTCODE122', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE122', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344580880146432, 1824344580657848321, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-13 00:00:00', '2022-09-12 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档13', 'CLHTCODE123', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE123', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344581165359104, 1824344580972421121, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-14 00:00:00', '2022-09-13 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档14', 'CLHTCODE124', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE124', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344581446377472, 1824344581253439489, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-15 00:00:00', '2022-09-14 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档15', 'CLHTCODE125', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE125', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344581538652160, 1824344581484126209, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-16 00:00:00', '2022-09-15 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档16', 'CLHTCODE126', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE126', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344581618343936, 1824344581559623681, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-17 00:00:00', '2022-09-16 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档17', 'CLHTCODE127', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE127', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344581706424320, 1824344581643509761, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-18 00:00:00', '2022-09-17 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档18', 'CLHTCODE128', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE128', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1824344581786116096, 1824344581731590145, '[\"1806159142587854849\"]', '[\"1822959429784809474\"]', 'CNY', 0.00, '0', NULL, '2022-08-19 00:00:00', '2022-09-18 00:00:00', '1', '[\"0\",\"1\"]', '必填项', '1', '100', 'zxcmAdmin', '2024-08-16 15:16:58', 'zxcmAdmin', '2024-08-16 15:16:58', '0', '00000000', '超级管理员', '总公司', NULL, '肇新合同有限公司', '为华蓝云（深圳）信息科技有限公司', '存量合同名称测试归档19', 'CLHTCODE129', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 30.40, 5.00, 1.60, 'special', NULL, NULL, 'Y', NULL, NULL, NULL, '必填项', NULL, NULL, NULL, '{\"cfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"ban\":\"0\",\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessScope\":null,\"businessStartDate\":1661443200000,\"businessStatus\":null,\"companyType\":\"0\",\"contacts\":\"[]\",\"contractCounterpartHead\":null,\"contractCounterpartName\":\"为华蓝云（深圳）信息科技有限公司\",\"createBy\":null,\"createTime\":null,\"disputeStatus\":\"0\",\"fax\":null,\"forever\":0,\"id\":\"1822959429784809474\",\"legalPersonIdCard\":null,\"legalPersonName\":\"伍相忠\",\"params\":{},\"registeredCapital\":\"1000万\",\"remarks\":null,\"searchValue\":null,\"signType\":\"2\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91440300MA5HG3GU41\"}],\"sfs\":[{\"address\":null,\"areaCode\":null,\"areaName\":null,\"bankJson\":\"[]\",\"businessEndDate\":null,\"businessStartDate\":null,\"businessStatus\":\"1\",\"contacts\":\"[]\",\"createBy\":null,\"createTime\":1719456871000,\"fax\":null,\"forever\":0,\"id\":\"1806159142587854849\",\"legalPersonIdCard\":null,\"legalPersonName\":null,\"params\":{},\"registeredCapital\":null,\"remarks\":null,\"searchValue\":null,\"signType\":\"1\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"status\":\"0\",\"tel\":null,\"updateBy\":null,\"updateTime\":null,\"uscc\":\"91110000000000000X\"}]}', NULL, NULL, NULL, 'CLHTCODE129', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1826452875434651650, 1824290906912923650, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 98520.00, '1', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '手动阀手动阀', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-22 10:54:34', 'zxcmAdmin', '2024-08-22 10:57:14', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '手动阀手动阀', 'SP-20240822000042', '2', 'swhtsp', '1826452892136370176', '1810860514918875137', '存量合同名称1不可重复', 'CLHTCODE1', 'main', '2024-08-22 10:54:34', 91222.22, 8.00, 7297.78, 'special', '印章负责人审批', '印章负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240822-0014', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1826455695558832130, 1824289639201316866, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 98520.00, '1', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '撒发射点发射点', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-22 11:05:46', 'zxcmAdmin', '2024-08-22 11:09:26', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '深深的反思', 'SP-20240822000043', '2', 'swhtsp', '1826455709542641664', '1810860514918875137', '存量合同名称1不可重复', 'CLHTCODE1', 'main', '2024-08-22 11:05:46', 91222.22, 8.00, 7297.78, 'special', '印章负责人审批', '印章负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240822-0015', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1826457739711606785, 1824288157970276354, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 9850.00, '1', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '风格化风格化', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-22 11:13:54', 'zxcmAdmin', '2024-08-22 11:39:05', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '1231231', 'SP-20240822000044', '2', 'swhtsp', '1826457767922495488', '1810860514918875137', '存量合同名称1不可重复', 'CLHTCODE1', 'main', '2024-08-22 11:13:54', 9120.37, 8.00, 729.63, 'special', '印章负责人审批', '印章负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240822-0016', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1826466741430382593, 1824286705180811265, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '13213啊十大大苏打', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-22 11:49:40', 'zxcmAdmin', '2024-08-22 11:54:10', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '123123', 'SP-20240822000045', '2', 'swhtsp', '1826466774624104448', '1810860514918875137', '存量合同名称1不可重复', 'CLHTCODE1', 'main', '2024-08-22 11:49:40', 0.00, 0.00, 0.00, 'special', '印章负责人审批', '印章负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240822-0017', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1827356606279815169, 1827356309729939458, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '213123', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-24 22:45:40', 'zxcmAdmin', '2024-08-25 16:03:04', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '批量合同创建', 'SP-20240824000046', '2', 'swhtsp', '1827356625745580032', NULL, NULL, NULL, 'main', NULL, 0.00, 0.00, 0.00, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240825-0018', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1827627296388042753, 1827627009346654210, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 98560.00, '1', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '手动阀手动阀', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-25 16:41:18', 'zxcmAdmin', '2024-08-25 16:50:28', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '合同拆分测试', 'SP-20240825000047', '2', 'swhtsp', '1827627336280068096', NULL, NULL, NULL, 'main', NULL, 91259.26, 8.00, 7300.74, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240825-0019', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1827630265393238017, 1827630110745055233, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '1', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '1231233213', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-25 16:53:06', 'zxcmAdmin', '2024-08-25 19:32:39', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '冰河1', 'SP-20240825000048', '2', 'swhtsp', '1827630283357442048', NULL, NULL, NULL, 'main', NULL, 91222.22, 8.00, 7297.78, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240825-0020', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1827670818579398657, 1827670817723760641, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '1', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '1231233213', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-25 16:53:06', 'zxcmAdmin', '2024-08-25 19:34:15', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '冰河2', 'SP-20240825000048', '2', 'swhtsp', '1827630283357442048', '1827630110745055233', NULL, 'DEMO-YYS-部门1-20240825-0020', 'sub', NULL, NULL, 8.00, NULL, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240825-0020-Z001', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1827670823692255233, 1827670822899531778, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '1', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '1231233213', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-25 16:53:06', 'zxcmAdmin', '2024-08-25 19:34:16', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '冰河3', 'SP-20240825000048', '2', 'swhtsp', '1827630283357442048', NULL, NULL, NULL, 'main', NULL, NULL, 8.00, NULL, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240825-0021', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1827671663085731842, 1827671502758461441, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 11.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '123123123', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-25 19:37:36', 'zxcmAdmin', '2024-08-25 19:41:33', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '天天都开心1', 'SP-20240825000049', '2', 'swhtsp', '1827671880816246784', '1810640415762939905', '无截止时间的合同', 'DEMO-CG-CODE_1-20240709-0007', 'main', '2024-08-25 19:37:35', 0.00, 8.00, 0.00, 'special', '', '', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240825-0022', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1827672108634062851, 1827672108634062850, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 22.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '123123123', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-25 19:37:36', 'zxcmAdmin', '2024-08-25 19:41:20', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '天天都开心2', 'SP-20240825000049', '2', 'swhtsp', '1827671880816246784', '1810640415762939905', '无截止时间的合同', 'DEMO-CG-CODE_1-20240709-0007', 'main', '2024-08-25 19:37:35', NULL, 8.00, NULL, 'special', '待复核', '复核负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240825-0023', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1827672109162545155, 1827672109162545154, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 33.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '123123123', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-25 19:37:36', 'zxcmAdmin', '2024-08-25 19:39:22', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '天天都开心3', 'SP-20240825000049', '2', 'swhtsp', '1827671880816246784', '1827671502758461441', '天天都开心1', 'DEMO-YYS-部门1-20240825-0022', 'sub', '2024-08-25 19:39:22', NULL, 8.00, NULL, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240825-0022-Z001', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1827672109741359106, 1827672109678444546, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 44.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '123123123', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-25 19:37:36', 'zxcmAdmin', '2024-08-25 19:39:22', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '天天都开心4', 'SP-20240825000049', '2', 'swhtsp', '1827671880816246784', '1827671502758461441', '天天都开心1', 'DEMO-YYS-部门1-20240825-0022', 'sub', '2024-08-25 19:39:22', NULL, 8.00, NULL, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240825-0022-Z002', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1827672110198538243, 1827672110198538242, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 55.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '123123123', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-25 19:37:36', 'zxcmAdmin', '2024-08-25 19:39:22', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '天天都开心5', 'SP-20240825000049', '2', 'swhtsp', '1827671880816246784', '1827671502758461441', '天天都开心1', 'DEMO-YYS-部门1-20240825-0022', 'sp', '2024-08-25 19:39:22', NULL, 8.00, NULL, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240825-0022-B001', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1827917513946861570, 1827917283071397889, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 11.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '现场v现场v', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-26 11:54:31', 'zxcmAdmin', '2024-08-26 15:19:58', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '多个文件的分拆', 'SP-20240826000050', '2', 'swhtsp', '1827917598504030208', NULL, NULL, NULL, 'main', NULL, 0.00, 0.00, 0.00, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240826-0024', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1827969217908215810, 1827969217841106946, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 22.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '现场v现场v', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-26 11:54:31', 'zxcmAdmin', '2024-08-26 15:19:58', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '多个文件的分拆', 'SP-20240826000050', '2', 'swhtsp', '1827917598504030208', '1827917283071397889', '多个文件的分拆', 'DEMO-YYS-部门1-20240826-0024', 'sub', '2024-08-26 15:19:58', 22.00, 0.00, 0.00, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240826-0024-Z001', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1827969218361200642, 1827969218298286082, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 33.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '现场v现场v', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-26 11:54:31', 'zxcmAdmin', '2024-08-26 15:19:58', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '多个文件的分拆', 'SP-20240826000050', '2', 'swhtsp', '1827917598504030208', NULL, NULL, NULL, 'main', NULL, 33.00, 0.00, 0.00, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240826-0025', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1827969969288417281, 1827969656816963586, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '123123', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-26 15:22:57', 'zxcmAdmin', '2024-08-29 12:08:59', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '测试批量合同被修订后', 'SP-20240826000051', '2', 'swhtsp', '1827970044894941184', NULL, NULL, NULL, 'main', NULL, 0.00, 0.00, 0.00, 'special', '待复核', '复核负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', '{}', NULL, NULL, 'DEMO-YYS-部门1-20240826-0026', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1827970387552800770, 1827970387552800769, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '123123', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-26 15:22:57', 'zxcmAdmin', '2024-08-26 15:24:37', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '测试批量合同被修订后', 'SP-20240826000051', '2', 'swhtsp', '1827970044894941184', NULL, NULL, NULL, 'main', NULL, 0.00, 0.00, 0.00, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', '{}', NULL, NULL, 'DEMO-YYS-部门1-20240826-0027', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1827983271066374146, 1827971299235106818, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '123123123', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-26 16:15:49', 'zxcmAdmin', '2024-08-28 11:27:23', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '合并的合同不允许修改文件', 'SP-20240826000052', '2', 'swhtsp', '1827983573987397632', NULL, NULL, NULL, 'main', NULL, 0.00, 0.00, 0.00, 'special', '', '', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240828-0028', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1828635605018611713, 1827971299235106818, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '123123123', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-28 11:27:57', 'zxcmAdmin', '2024-08-28 11:34:34', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '合并的合同不允许修改文件', 'SP-20240828000053', '2', 'swhtsp', '1828635625004470272', NULL, NULL, NULL, 'main', NULL, 0.00, 0.00, 0.00, 'special', '', '', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240828-0028', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1828637474969378817, 1827971299235106818, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '123123123', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-28 11:35:23', 'zxcmAdmin', '2024-08-28 11:35:50', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '合并的合同不允许修改文件', 'SP-20240828000054', '2', 'swhtsp', '1828637493009080320', NULL, NULL, NULL, 'main', NULL, 0.00, 0.00, 0.00, 'special', '印章负责人审批', '印章负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240828-0028', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1828689209289105409, 1824286622456553474, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '123123', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-28 15:00:58', 'zxcmAdmin', '2024-08-28 15:01:19', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', 'sdsdf ', 'SP-20240828000055', '2', 'swhtsp', '1828689223524573184', '1808685329876901889', '合同审批流程演示', 'DEMO-CG-CODE_1-20240704-0003', 'main', '2024-08-28 15:00:57', 0.00, 0.00, 0.00, 'special', '印章负责人审批', '印章负责人', 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240828-0029', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1828689552177651714, 1824280542586413058, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '123123', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-28 15:02:19', 'zxcmAdmin', '2024-08-28 15:02:39', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', 'sdfsdfs', 'SP-20240828000056', '3', 'swhtsp', '1828689567897903104', '1808387567994023937', '发起合同草拟', 'DEMO-CG-CODE_1-20240703-0001', 'main', '2024-08-28 15:02:19', 0.00, 0.00, 0.00, 'special', '审批失败', '合同草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, NULL, 'fixed');
INSERT INTO `contract_audit_form` VALUES (1828696967765843969, 1824280461254664193, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '123123123123', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-28 15:31:47', 'zxcmAdmin', '2024-08-28 15:32:32', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', 'sdfsdf', 'SP-20240828000057', '1', 'swhtsp', '1828697092185677824', NULL, NULL, NULL, 'main', NULL, 0.00, 0.00, 0.00, 'special', '合同修订', '超级管理员', 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, NULL, 'fixed');
INSERT INTO `contract_audit_form` VALUES (1828704004683882498, 1824280156693667841, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '123123123', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-28 15:59:45', 'zxcmAdmin', '2024-09-01 17:06:08', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', 'sdfsdfs', 'SP-20240828000058', '1', 'swhtsp', '1828704022182518784', NULL, NULL, NULL, 'main', NULL, 0.00, 0.00, 0.00, 'special', '总经理审批', '管理员', 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, NULL, 'fixed');
INSERT INTO `contract_audit_form` VALUES (1829053044042866690, 1829052382353661954, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-08-01 00:00:00', '2024-08-31 00:00:00', '0', '[\"0\"]', '12312323', '1', '1810908835008000002', 'zxcmAdmin', '2024-08-29 15:06:43', 'zxcmAdmin', '2024-08-29 15:06:43', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '合同草拟', NULL, '0', 'swhtsp', NULL, NULL, NULL, NULL, 'main', NULL, 0.00, 0.00, 0.00, 'special', NULL, NULL, 'N', NULL, NULL, NULL, '', NULL, NULL, '[]', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, NULL, 'fixed');
INSERT INTO `contract_audit_form` VALUES (1830579124725628929, 1830577846305964034, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-09-01 00:00:00', '2024-09-30 00:00:00', '0', '[\"0\"]', '123131123', '1', '1810908835008000002', 'zxcmAdmin', '2024-09-02 20:10:49', 'zxcmAdmin', '2024-09-02 20:12:21', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '合同名1', 'SP-20240902000059', '2', 'swhtsp', '1830579141540593664', NULL, NULL, NULL, 'main', NULL, 0.00, 0.00, 0.00, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240902-0030', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1830579512388370434, 1830579512321261570, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-09-01 00:00:00', '2024-09-30 00:00:00', '0', '[\"0\"]', '123131123', '1', '1810908835008000002', 'zxcmAdmin', '2024-09-02 20:10:49', 'zxcmAdmin', '2024-09-02 20:12:21', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '合同名2', 'SP-20240902000059', '2', 'swhtsp', '1830579141540593664', NULL, NULL, NULL, 'main', NULL, 0.00, 0.00, 0.00, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240902-0031', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1830579512979767298, 1830579512912658434, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-09-01 00:00:00', '2024-09-30 00:00:00', '0', '[\"0\"]', '123131123', '1', '1810908835008000002', 'zxcmAdmin', '2024-09-02 20:10:49', 'zxcmAdmin', '2024-09-02 20:12:21', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '合同名3', 'SP-20240902000059', '2', 'swhtsp', '1830579141540593664', NULL, NULL, NULL, 'main', NULL, 0.00, 0.00, 0.00, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240902-0032', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1830579513634078722, 1830579513566969857, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-09-01 00:00:00', '2024-09-30 00:00:00', '0', '[\"0\"]', '123131123', '1', '1810908835008000002', 'zxcmAdmin', '2024-09-02 20:10:49', 'zxcmAdmin', '2024-09-02 20:12:21', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '合同名4', 'SP-20240902000059', '2', 'swhtsp', '1830579141540593664', NULL, NULL, NULL, 'main', NULL, 0.00, 0.00, 0.00, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240902-0033', 'fixed');
INSERT INTO `contract_audit_form` VALUES (1830579514095452163, 1830579514095452162, '[\"1806159142587854849\"]', '[\"1822959429654786049\"]', 'CNY', 0.00, '0', NULL, '2024-09-01 00:00:00', '2024-09-30 00:00:00', '0', '[\"0\"]', '123131123', '1', '1810908835008000002', 'zxcmAdmin', '2024-09-02 20:10:49', 'zxcmAdmin', '2024-09-02 20:12:21', '0', '00000000', '超级管理员', '部门1', '[]', '肇新合同有限公司', '万马网络信息（深圳）有限公司', '合同名5', 'SP-20240902000059', '2', 'swhtsp', '1830579141540593664', NULL, NULL, NULL, 'main', NULL, 0.00, 0.00, 0.00, 'special', '上传双章合同', '草拟人', 'N', NULL, NULL, NULL, '', NULL, NULL, '', '{\"sfs\":[{\"id\":\"1806159142587854849\",\"signingSubjectCode\":\"DEMO\",\"signingSubjectName\":\"肇新合同有限公司\",\"businessStatus\":\"1\",\"uscc\":\"91110000000000000X\",\"remarks\":null,\"status\":\"0\",\"disabled\":null,\"createTime\":\"2024-06-27 10:54:31\",\"legalPersonName\":null,\"legalPersonIdCard\":null,\"registeredCapital\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"address\":null,\"bankJson\":\"[]\",\"contacts\":\"[{\\\"email\\\":\\\"admin@zhaoxinms.com\\\",\\\"key\\\":\\\"1\\\",\\\"name\\\":\\\"超级管理员\\\",\\\"remarks\\\":\\\"sysUser\\\",\\\"tel\\\":\\\"\\\"}]\",\"businessStartDate\":null,\"businessEndDate\":null,\"forever\":0,\"signType\":\"1\",\"tab\":\"my\"}],\"cfs\":[{\"id\":\"1822959429654786049\",\"contractCounterpartName\":\"万马网络信息（深圳）有限公司\",\"contractCounterpartCode\":null,\"uscc\":\"91440300MA5HJJUP21\",\"companyType\":\"0\",\"contacts\":\"[]\",\"bankJson\":\"[]\",\"registeredCapital\":\"1000万\",\"address\":null,\"legalPersonName\":\"杨泽泽\",\"legalPersonIdCard\":null,\"businessStatus\":null,\"businessStartDate\":\"2022-10-31\",\"businessEndDate\":null,\"remarks\":null,\"tel\":null,\"fax\":null,\"areaCode\":null,\"areaName\":null,\"status\":0,\"forever\":0,\"collTimes\":0,\"lastCredit\":null,\"creditStatus\":null,\"contractCounterpartHead\":null,\"businessScope\":null,\"headName\":null,\"averageScore\":null,\"disputeStatus\":\"0\",\"tycResult\":null,\"ban\":\"0\",\"banReason\":null,\"banTime\":null,\"signType\":\"2\",\"tab\":\"he\"}]}', NULL, NULL, NULL, 'DEMO-YYS-部门1-20240902-0034', 'fixed');

-- ----------------------------
-- Table structure for contract_borrow
-- ----------------------------
DROP TABLE IF EXISTS `contract_borrow`;
CREATE TABLE `contract_borrow`  (
  `ID` decimal(20, 0) NOT NULL COMMENT '主键',
  `CONTRACT_DRAFT_ID` decimal(20, 0) NOT NULL COMMENT '对应合同ID',
  `BORROW_USER_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '借阅人ID',
  `BORROW_USER_NAME` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '申请人姓名',
  `BORROW_TIME` datetime(0) NULL DEFAULT NULL COMMENT '借阅申请时间',
  `CHECK_USER_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '审批人ID',
  `CHECK_TIME` datetime(0) NULL DEFAULT NULL COMMENT '审批时间',
  `BACK_USER_ID` decimal(65, 30) NULL DEFAULT NULL COMMENT '归还操作人ID',
  `BACK_TIME` datetime(0) NULL DEFAULT NULL COMMENT '归还时间',
  `BACK_PRE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '理论归还时间',
  `STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '申请中0 通过1 拒绝2  已归还3',
  `REFUSE_REASON` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '拒绝理由',
  `TENANT_ID` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户',
  `BORROW_REASON` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '借阅理由',
  `BORROW_TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '借阅类型',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同借阅记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_borrow
-- ----------------------------

-- ----------------------------
-- Table structure for contract_change_form
-- ----------------------------
DROP TABLE IF EXISTS `contract_change_form`;
CREATE TABLE `contract_change_form`  (
  `ID` decimal(20, 0) NOT NULL COMMENT 'id',
  `CONTRACT_ID` decimal(20, 0) NOT NULL COMMENT '合同id',
  `HIS_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '历史id',
  `SUBJECTS` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '签约主体',
  `PARTNERS` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '合同相对方',
  `CURRENCY` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '币种',
  `AMOUNT` decimal(14, 2) NULL DEFAULT NULL COMMENT '合同金额',
  `INOUTTYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '收支类型',
  `PROJECT_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '所属项目',
  `EFFECTIVE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '生效时间',
  `END_TIME` datetime(0) NULL DEFAULT NULL COMMENT '截止时间',
  `STAMP_ORDER` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '盖章顺序',
  `STAMP_TYPE` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '印章类型',
  `REMARKS` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `APPLY_USER_ID` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '申请人',
  `APPLY_DEPT` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '申请部门',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `APPLY_USER_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '申请人姓名',
  `APPLY_DEPT_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '申请部门名',
  `UPLOAD_FILE` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '文件上传',
  `SUBJECT_NAMES` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '签约主体',
  `PARTNER_NAMES` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '相对方',
  `CONTRACT_NAME` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '合同名',
  `CHANGE_REASON` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '变更原因',
  `STOP_TASK_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否中止原合同任务',
  `STOP_TASK_IDS` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '要中止的任务',
  `STAMP_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否需要盖章',
  `CHANGE_TYPE` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '变更类型',
  `CHANGE_AUDIT_STATUS` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '变更审核结果',
  `CHANGE_CODE` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '变更单编号',
  `AUDIT_TIME` datetime(0) NULL DEFAULT NULL COMMENT '审核时间',
  `CHANGE_STATUS` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '变更状态',
  `CONTRACT_CODE` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同编号',
  `CHANGE_STAMP_STATUS` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同盖章状态',
  `CHANGE_REVIEW_STATUS` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同复核状态',
  `INSTANCE_DEF_KEY` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '流程编号',
  `INSTANCE_ID` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '流程实例id',
  `EXCLUDE_TAX_AMOUNT` decimal(14, 2) NULL DEFAULT NULL COMMENT '总金额（不含税）',
  `TAX` decimal(10, 2) NULL DEFAULT NULL COMMENT '税率',
  `TAX_AMOUNT` decimal(14, 2) NULL DEFAULT NULL COMMENT '增值税税额',
  `INVOICE_TYPE` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '开票类型',
  `CURRENT_TASK` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '当前任务',
  `CURRENT_ASSIGNEE` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '当前负责人',
  PRIMARY KEY (`ID`) USING BTREE,
  INDEX `change_form_contract`(`CONTRACT_ID`) USING BTREE,
  INDEX `change_form_insntace`(`INSTANCE_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同审批单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_change_form
-- ----------------------------

-- ----------------------------
-- Table structure for contract_collab
-- ----------------------------
DROP TABLE IF EXISTS `contract_collab`;
CREATE TABLE `contract_collab`  (
  `ID` decimal(20, 0) NOT NULL COMMENT '对象存储主键',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '上传人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID',
  `CONTRACT_ID` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '合同id',
  `INIT_REMARK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '发起协同描述',
  `QUIT_REMARK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '结束协同描述',
  `QUIT_TIME` datetime(0) NULL DEFAULT NULL COMMENT '退出时间',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '协同表，与合同草拟表一一对应' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_collab
-- ----------------------------

-- ----------------------------
-- Table structure for contract_collab_checker
-- ----------------------------
DROP TABLE IF EXISTS `contract_collab_checker`;
CREATE TABLE `contract_collab_checker`  (
  `ID` decimal(20, 0) NOT NULL COMMENT '对象存储主键',
  `CONTRACT_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '合同id',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '上传人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID',
  `FW_CLERK_IDS` varchar(700) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '法务专员审核人',
  `FW_CLERK_NAMES` varchar(700) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '法务专员审核人',
  `CW_CLERK_IDS` varchar(700) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '财务专员审核人',
  `CW_CLERK_NAMES` varchar(700) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '财务专员审核人',
  `FW_SECTOR_IDS` varchar(700) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '法务科长审核人',
  `FW_SECTOR_NAMES` varchar(700) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '法务科长审核人',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '协作审批人设置' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_collab_checker
-- ----------------------------
INSERT INTO `contract_collab_checker` VALUES (1, NULL, NULL, NULL, '2024-03-13 19:19:50', 'zxcmAdmin', '00000000', '1746504366124515329', '法务', '1746504270955757569', '财务', '1746503861906259970', '部门负责人');

-- ----------------------------
-- Table structure for contract_collab_record
-- ----------------------------
DROP TABLE IF EXISTS `contract_collab_record`;
CREATE TABLE `contract_collab_record`  (
  `ID` decimal(20, 0) NOT NULL COMMENT '对象存储主键',
  `CONTRACT_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '合同id',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '上传人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID',
  `FILE_ID` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '所属文件',
  `FILE_NAME` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '文件名',
  `USER_ID` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作用户',
  `USER_NAME` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作用户',
  `type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作类型',
  `content` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '涉及的正文内容',
  `remark` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '评论内容',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_collab_record
-- ----------------------------

-- ----------------------------
-- Table structure for contract_collab_users
-- ----------------------------
DROP TABLE IF EXISTS `contract_collab_users`;
CREATE TABLE `contract_collab_users`  (
  `ID` decimal(20, 0) NOT NULL COMMENT '对象存储主键',
  `CONTRACT_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '合同id',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '上传人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID',
  `USER_ID` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户id',
  `USER_NAME` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `BY_USER_ID` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邀请人id',
  `BY_USER_NAME` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邀请人名',
  `CREATE_USER_ID` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '发起人',
  `CREATE_USER_NAME` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '发起人名',
  `DEL_FLAG` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标识',
  `EXIT_REMARK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '退出原因',
  `EXIT_TIME` datetime(0) NULL DEFAULT NULL COMMENT '退出时间',
  `COOR_ROLE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '协同角色',
  `CHECKED` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否审查过',
  `CHECK_TIME` datetime(0) NULL DEFAULT NULL COMMENT '审查时间',
  `MUST_ROLE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '必须要审查状态',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '协同人员信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_collab_users
-- ----------------------------

-- ----------------------------
-- Table structure for contract_dispute_node
-- ----------------------------
DROP TABLE IF EXISTS `contract_dispute_node`;
CREATE TABLE `contract_dispute_node`  (
  `ID` decimal(30, 0) NOT NULL COMMENT '主键',
  `NAME` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '节点名称',
  `NODE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '节点时间',
  `REMARK` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '情况说明',
  `FILE_INFOS` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '文件ID',
  `CONTRACT_DRAFT_ID` decimal(65, 30) NULL DEFAULT NULL COMMENT '合同ID',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL,
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL,
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '纠纷节点登记' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_dispute_node
-- ----------------------------

-- ----------------------------
-- Table structure for contract_draft
-- ----------------------------
DROP TABLE IF EXISTS `contract_draft`;
CREATE TABLE `contract_draft`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `CONTRACT_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '合同名称',
  `CONTRACT_TYPE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '合同类型',
  `RELATED_CONTRACT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联合同id',
  `RELATED_CONTRACT_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联合同名称',
  `RELATED_CONTRACT_CODE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联合同编号',
  `RELATED_TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'main' COMMENT '关联类型',
  `RELATED_TIME` datetime(0) NULL DEFAULT NULL COMMENT '关联时间',
  `CONTRACT_TEMPLATE_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同模板id',
  `CONTRACT_TEMPLATE_TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同模板类型',
  `DRAFTER_NAME` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '拟稿人',
  `DRAFTER_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '拟稿人id',
  `FILE_GROUPS_VERSION` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '1' COMMENT '文件组版本',
  `FILE_GROUPS_VERSION_NAME` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'V1.0' COMMENT '文件组版本名称',
  `CURRENT_REVIEWER` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '当前审批人',
  `CURRENT_REVIEWER_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '当前审批人id',
  `PROJECT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '所属项目id',
  `PROJECT_NAME` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '所属项目',
  `PROJECT_CODE` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '所属项目编号',
  `FILE_GROUPS_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '文件组id',
  `COORDINATION_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '协同状态',
  `CONTRACT_COLLABORATORS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '协同人',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `CONTRACT_TYPE_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同类型名称',
  `CONTRACT_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '合同状态',
  `CONTRACT_STAMPED_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '1' COMMENT '印章状态',
  `CONTRACT_REVIEW_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '复核状态',
  `CONTRACT_CHANGE_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '变更状态',
  `CONTRACT_APPROVE_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '审批状态',
  `CONTRACT_APPROVE_APPLY_TIME` datetime(0) NULL DEFAULT NULL COMMENT '审批申请时间',
  `CONTRACT_APPROVE_PASS_TIME` datetime(0) NULL DEFAULT NULL COMMENT '审批通过时间',
  `CONTRACT_DISPUTE_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '纠纷状态 0无纠纷状态  1有纠纷状态',
  `DISPUTE_REGISTRANT_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '纠纷登记人名称',
  `DISPUTES_REGISTRANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '纠纷登记人ID',
  `DISPUTES_REGISTER_TIME` datetime(0) NULL DEFAULT NULL COMMENT '纠纷登记时间',
  `CONTRACT_ARCHIVES_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同所属档案',
  `CONTRACT_ARCHIVES_TIME` datetime(0) NULL DEFAULT NULL COMMENT '归档时间',
  `CONTRACT_ARCHIVES_USER_ID` decimal(20, 0) NULL DEFAULT NULL,
  `CONTRACT_CODE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同编号',
  `CONTRACT_DISPUTES_REASON` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '合同纠纷原因',
  `CONTRACT_COLLABORATORS_NAME` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '协同人名称',
  `CONTRACT_CHARGE_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同负责人',
  `CONTRACT_CHARGE_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同负责人名称',
  `END_TIME` datetime(0) NULL DEFAULT NULL COMMENT '合同结束时间',
  `AMOUNT` decimal(14, 2) NULL DEFAULT 0.00 COMMENT '合同金额',
  `SUBJECTS` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '签约主体',
  `PARTNERS` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '合同相对方',
  `CURRENCY` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'CNY' COMMENT '币种',
  `INOUTTYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '收支类型',
  `EFFECTIVE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '生效时间',
  `CHANGE_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT 'bi变更单',
  `AUDIT_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '当前审核单',
  `SEAL_FILES_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '复核文件ID',
  `SUBJECT_NAMES` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '主体名',
  `PARTNER_NAMES` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '相对方名',
  `EXCLUDE_TAX_AMOUNT` decimal(14, 2) NULL DEFAULT 0.00 COMMENT '总金额（不含税）',
  `TAX` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '税率',
  `TAX_AMOUNT` decimal(14, 2) NULL DEFAULT 0.00 COMMENT '增值税税额',
  `INVOICE_TYPE` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '开票类型',
  `CONTRACT_STOCK` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '是否存量合同 0 否 1 是',
  `CONTRACT_STAMPED_TIME` datetime(0) NULL DEFAULT NULL COMMENT '完成用印时间',
  `CONTRACT_CANCEL_REMARK` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '合同作废原因',
  `CONTRACT_CANCEL` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '合同作废状态',
  `IS_TEMPLATE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否是公司模板',
  `PROJECT_MANAGER` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '项目经理',
  `MONEY_PERIOD` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同账期',
  `RENEWAL` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT ' 是否续签',
  `RENEWAL_TEXT` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '续签条款',
  `DRAFTER_DEPART_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '草拟部门',
  `DRAFTER_DEPART_ID` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '草拟部门ID',
  `CLAUSES` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '合同条款',
  `MERCHANT` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '相对方的甲方乙方信息',
  `end_time_type` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '结束时间类型，分为固定截止时间和无固定截止时间',
  `renewed_status` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '续约状态',
  `batch` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '是否批处理合同,0不是1是',
  `batch_json` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '合同拆分规则',
  PRIMARY KEY (`ID`) USING BTREE,
  UNIQUE INDEX `draft_index_code`(`CONTRACT_CODE`, `TENANT_ID`) USING BTREE,
  INDEX `draft_index_status`(`CONTRACT_STATUS`) USING BTREE,
  INDEX `draft_index_charge`(`CONTRACT_CHARGE_ID`) USING BTREE,
  INDEX `draft_index_drafter`(`DRAFTER_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同草拟' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_draft
-- ----------------------------

-- ----------------------------
-- Table structure for contract_draft_files
-- ----------------------------
DROP TABLE IF EXISTS `contract_draft_files`;
CREATE TABLE `contract_draft_files`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `CONTRACT_DRAFT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '草拟合同id',
  `MAIN_FILE_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '文件id',
  `MAIN_FILE_NAME` varchar(300) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `FILE_GROUPS_VERSION` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '1' COMMENT '文件组版本',
  `FILE_GROUPS_VERSION_NAME` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'V1.0' COMMENT '文件组版本名称',
  `CONTRACT_COLLABORATORS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '协同人',
  `COORDINATION_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '协同状态',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `FILE_GROUPS_JSON` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '文件组json',
  `FILE_TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT ' 文件类型 0合同文件 1审批附件',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同文件' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_draft_files
-- ----------------------------

-- ----------------------------
-- Table structure for contract_draft_partnerids
-- ----------------------------
DROP TABLE IF EXISTS `contract_draft_partnerids`;
CREATE TABLE `contract_draft_partnerids`  (
  `ID` decimal(20, 0) NOT NULL COMMENT '对象存储主键',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '上传人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID',
  `PARTNER_ID` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '相对方id',
  `CONTRACT_DRAFT_ID` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同相对方' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_draft_partnerids
-- ----------------------------

-- ----------------------------
-- Table structure for contract_fulfil_task
-- ----------------------------
DROP TABLE IF EXISTS `contract_fulfil_task`;
CREATE TABLE `contract_fulfil_task`  (
  `ID` decimal(20, 0) NOT NULL COMMENT 'ID',
  `NAME` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '名称',
  `CONTRACT_ID` decimal(20, 0) NOT NULL COMMENT '合同id',
  `PRE_TASK_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '前置任务id',
  `DEADLINE` datetime(0) NULL DEFAULT NULL COMMENT '截止时间',
  `IN_OUT_CASH` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '收支类型',
  `TASK_ORDER` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '排序',
  `WARN_DATE` datetime(0) NULL DEFAULT NULL COMMENT '消息提醒时间',
  `ASSIGNEE` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '任务执行人',
  `ASSIGNEE_USER_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '任务执行人',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `ATTACHMENT` decimal(3, 0) NOT NULL COMMENT '是否需要附件',
  `ATTACHMENT_STATUS` decimal(3, 0) NOT NULL COMMENT '附件状态',
  `AMOUNT` decimal(14, 2) NULL DEFAULT NULL COMMENT '任务金额',
  `TASK_STATUS` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '任务状态',
  `TASK_TYPE` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '任务类型',
  `NODE_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT 'nodeId',
  `TYPE` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'node或者task',
  `DONE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '任务结束时间',
  `WARN_FLAG` varchar(5) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '是否已经提醒了',
  `TASK_DESC` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '任务描述',
  PRIMARY KEY (`ID`) USING BTREE,
  INDEX `fulfil_contract_id`(`CONTRACT_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '履约任务' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_fulfil_task
-- ----------------------------

-- ----------------------------
-- Table structure for contract_fulfil_task_message
-- ----------------------------
DROP TABLE IF EXISTS `contract_fulfil_task_message`;
CREATE TABLE `contract_fulfil_task_message`  (
  `ID` decimal(20, 0) NOT NULL COMMENT 'ID',
  `NAME` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '名称',
  `TASK_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '任务id',
  `MESSAGE` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '消息',
  `FILE_TYPE` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '文件类型',
  `FILE_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '文件id',
  `FILE_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '文件名',
  `TYPE` decimal(10, 0) NULL DEFAULT NULL COMMENT '类型',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '履约任务消息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_fulfil_task_message
-- ----------------------------

-- ----------------------------
-- Table structure for contract_his
-- ----------------------------
DROP TABLE IF EXISTS `contract_his`;
CREATE TABLE `contract_his`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `DRAFT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同id',
  `CONTRACT_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '合同名称',
  `CONTRACT_TYPE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '合同类型',
  `RELATED_CONTRACT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联合同id',
  `RELATED_CONTRACT_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联合同名称',
  `RELATED_CONTRACT_CODE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联合同编号',
  `RELATED_TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联类型',
  `RELATED_TIME` datetime(0) NULL DEFAULT NULL COMMENT '关联时间',
  `CONTRACT_TEMPLATE_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同模板id',
  `CONTRACT_TEMPLATE_TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同模板类型',
  `DRAFTER_NAME` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '拟稿人',
  `DRAFTER_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '拟稿人id',
  `FILE_GROUPS_VERSION` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '1' COMMENT '文件组版本',
  `FILE_GROUPS_VERSION_NAME` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'V1.0' COMMENT '文件组版本名称',
  `CURRENT_REVIEWER` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '当前审批人',
  `CURRENT_REVIEWER_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '当前审批人id',
  `PROJECT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '所属项目id',
  `PROJECT_NAME` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '所属项目',
  `PROJECT_CODE` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '所属项目编号',
  `FILE_GROUPS_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '文件组id',
  `COORDINATION_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '协同状态',
  `CONTRACT_COLLABORATORS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '协同人',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `CONTRACT_TYPE_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同类型名称',
  `CONTRACT_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '合同状态',
  `CONTRACT_STAMPED_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '1' COMMENT '印章状态',
  `CONTRACT_REVIEW_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '复核状态',
  `CONTRACT_CHANGE_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '变更状态',
  `CONTRACT_APPROVE_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '审批状态',
  `CONTRACT_APPROVE_APPLY_TIME` datetime(0) NULL DEFAULT NULL COMMENT '审批申请时间',
  `CONTRACT_APPROVE_PASS_TIME` datetime(0) NULL DEFAULT NULL COMMENT '审批通过时间',
  `CONTRACT_DISPUTE_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '纠纷状态 0无纠纷状态  1有纠纷状态',
  `DISPUTE_REGISTRANT_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '纠纷登记人名称',
  `DISPUTES_REGISTRANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '纠纷登记人ID',
  `DISPUTES_REGISTER_TIME` datetime(0) NULL DEFAULT NULL COMMENT '纠纷登记时间',
  `CONTRACT_ARCHIVES_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同所属档案',
  `CONTRACT_ARCHIVES_TIME` datetime(0) NULL DEFAULT NULL COMMENT '归档时间',
  `CONTRACT_ARCHIVES_USER_ID` decimal(20, 0) NULL DEFAULT NULL,
  `CONTRACT_CODE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同编号',
  `CONTRACT_DISPUTES_REASON` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '合同纠纷原因',
  `CONTRACT_COLLABORATORS_NAME` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '协同人名称',
  `CONTRACT_CHARGE_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同负责人',
  `CONTRACT_CHARGE_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同负责人名称',
  `END_TIME` datetime(0) NULL DEFAULT NULL COMMENT '合同结束时间',
  `AMOUNT` decimal(14, 2) NULL DEFAULT NULL COMMENT '合同金额',
  `SUBJECTS` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '签约主体',
  `PARTNERS` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '合同相对方',
  `CURRENCY` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '币种',
  `INOUTTYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '收支类型',
  `EFFECTIVE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '生效时间',
  `CHANGE_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT 'bi变更单',
  `AUDIT_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '当前审核单',
  `SEAL_FILES_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '复核文件ID',
  `SUBJECT_NAMES` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '主体名',
  `PARTNER_NAMES` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '相对方名',
  `EXCLUDE_TAX_AMOUNT` decimal(14, 2) NULL DEFAULT NULL COMMENT '总金额（不含税）',
  `TAX` decimal(14, 2) NULL DEFAULT NULL COMMENT '税率',
  `TAX_AMOUNT` decimal(14, 2) NULL DEFAULT NULL COMMENT '增值税税额',
  `INVOICE_TYPE` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '开票类型',
  `CONTRACT_STOCK` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '是否存量合同 0 否 1 是',
  `CONTRACT_STAMPED_TIME` datetime(0) NULL DEFAULT NULL COMMENT '完成用印时间',
  `IS_TEMPLATE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否是公司模板',
  `PROJECT_MANAGER` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '项目经理',
  `MONEY_PERIOD` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同账期',
  `RENEWAL` varchar(10) CHARACTER SET latin7 COLLATE latin7_general_ci NULL DEFAULT NULL COMMENT ' 是否续签',
  `RENEWAL_TEXT` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '续签条款',
  `CLAUSES` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '合同条款',
  `MERCHANT` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '相对方的甲方乙方信息',
  `DRAFTER_DEPART_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '草拟部门',
  `DRAFTER_DEPART_ID` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '草拟部门ID',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同历史表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_his
-- ----------------------------

-- ----------------------------
-- Table structure for contract_his_files
-- ----------------------------
DROP TABLE IF EXISTS `contract_his_files`;
CREATE TABLE `contract_his_files`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `CONTRACT_DRAFT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '合同草稿id',
  `MAIN_FILE_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '文件id',
  `MAIN_FILE_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `FILE_GROUPS_VERSION` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '1' COMMENT '文件组版本',
  `FILE_GROUPS_VERSION_NAME` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'V1.0' COMMENT '文件组版本名称',
  `CONTRACT_COLLABORATORS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '协同人',
  `COORDINATION_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '协同状态',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `FILE_GROUPS_JSON` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '文件组json',
  `FILE_TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT ' 文件类型 0合同文件 1审批附件',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同历史文件' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_his_files
-- ----------------------------

-- ----------------------------
-- Table structure for contract_point_log
-- ----------------------------
DROP TABLE IF EXISTS `contract_point_log`;
CREATE TABLE `contract_point_log`  (
  `ID` decimal(20, 0) NOT NULL COMMENT '主键',
  `CONTRACT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同id',
  `POINT` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '节点',
  `POINT_DESCRIBE` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '节点描述',
  `BUSINESS_JSON` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '业务基本数据',
  `CREATE_BY_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人id',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建日期',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新日期',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARK` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户标识',
  INDEX `point_log_contract`(`CONTRACT_ID`) USING BTREE,
  INDEX `point_log_type`(`POINT`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同节点日志' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_point_log
-- ----------------------------



-- ----------------------------
-- Table structure for contract_remarks
-- ----------------------------
DROP TABLE IF EXISTS `contract_remarks`;
CREATE TABLE `contract_remarks`  (
  `id` decimal(20, 0) NULL DEFAULT NULL COMMENT '主键',
  `CONTRACT_ID` decimal(64, 0) NULL DEFAULT NULL COMMENT '合同id',
  `REMARKS` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `CREATE_USER_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人id'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同备注' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_remarks
-- ----------------------------

-- ----------------------------
-- Table structure for contract_review
-- ----------------------------
DROP TABLE IF EXISTS `contract_review`;
CREATE TABLE `contract_review`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `CONTRACT_DRAFT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同id',
  `APPLY_REVIEW_TIME` datetime(0) NULL DEFAULT NULL COMMENT '申请复核时间',
  `APPLY_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '申请类型',
  `TAKE_EFFECT_STATUS` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生效状态 0 生效 1失效',
  `REVIEW_APPLICANT` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '复核申请人',
  `REVIEW_SIGN_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '复核签署状态 4 复核中 5 复核失败 6 复核通过',
  `UPLOAD_SEAL_TIME` datetime(0) NULL DEFAULT NULL COMMENT '上传双章时间',
  `REVIEWER_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '复核人id',
  `REVIEW_TIME` datetime(0) NULL DEFAULT NULL COMMENT '复核时间',
  `CONTRACT_EFFECTIVE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '合同生效时间',
  `CONTRACT_END_TIME` datetime(0) NULL DEFAULT NULL COMMENT '合同结束时间',
  `CONTRACT_CHARGE_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同负责人id',
  `FILE_GROUPS_ID` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '双章合同文件组id',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `AUDIT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '审批单id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同复核' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_review
-- ----------------------------

-- ----------------------------
-- Table structure for contract_seal
-- ----------------------------
DROP TABLE IF EXISTS `contract_seal`;
CREATE TABLE `contract_seal`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `CONTRACT_DRAFT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `APPLY_SEAL_TIME` datetime(0) NULL DEFAULT NULL COMMENT '申请盖章时间',
  `APPLY_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '申请类型 0 合同用印 1 变更用印',
  `TAKE_EFFECT_STATUS` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生效状态 0 生效 1失效',
  `SEAL_APPLICANT` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用印申请人',
  `SEAL_SIGN_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '印章批签署状态 0 签署中 1 已签署 2 已拒绝',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `AUDIT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '审批单id',
  `SEAL_STAMPED_IDS` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '盖章人',
  `REMARKS` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同用章' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_seal
-- ----------------------------

-- ----------------------------
-- Table structure for contract_seal_notes
-- ----------------------------
DROP TABLE IF EXISTS `contract_seal_notes`;
CREATE TABLE `contract_seal_notes`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `CONTRACT_DRAFT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同id',
  `CONTRACT_SEAL_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用印申请id',
  `CONF_SEAL_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '印章id',
  `SEAL_USE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '用印时间',
  `SEAL_SIGN_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '印章签署状态 0 待签署 1 确认签署 2 拒绝签署',
  `SEAL_SIGN_REFUSE_REASON` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '印章拒绝签署原因',
  `SIGNING_SUBJECT_NAME` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '签约主体名称',
  `SIGNING_SUBJECT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '签约主体id',
  `SEAL_APPLICANT_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用印申请人名称',
  `SEAL_APPLICANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `SEAL_STAMPED_ID` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '盖章人id',
  `APPLY_TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用印申请类型 0 合同用印 1 变更用印',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同用印记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of contract_seal_notes
-- ----------------------------

-- ----------------------------
-- Table structure for form
-- ----------------------------
DROP TABLE IF EXISTS `form`;
CREATE TABLE `form`  (
  `ID` decimal(20, 0) NOT NULL COMMENT 'id',
  `PARENT_ID` decimal(20, 0) NOT NULL DEFAULT 0 COMMENT '父id',
  `NAME` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '合同类型名',
  `CODE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '合同类型编号',
  `SORT` decimal(10, 0) NOT NULL DEFAULT 0 COMMENT '排序字段',
  `JSON` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '表单配置',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `VUE_MODULE` varchar(40) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '动态表单页面',
  `INSTANCE_DEF_KEY` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '流程编号',
  `CHANGE_INSTANCE_DEF_KEY` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '变更编号',
  `STATUS` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '可用状态',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of form
-- ----------------------------
INSERT INTO `form` VALUES (1805801510534389762, 0, '采购合同', 'CG', 0, '[]', '0', 'zxcmAdmin', '2024-06-26 11:13:25', 'zxcmAdmin', '2024-06-26 11:13:25', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805801619003285505, 0, '销售合同', 'XS', 1, NULL, '0', 'zxcmAdmin', '2024-06-26 11:13:51', 'zxcmAdmin', '2024-06-26 11:13:51', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805804467493543938, 0, '技术合同', 'JS', 3, NULL, '0', 'zxcmAdmin', '2024-06-26 11:25:10', 'zxcmAdmin', '2024-06-26 11:25:10', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805805072131825665, 0, '知识产权合同', 'ZS', 4, NULL, '0', 'zxcmAdmin', '2024-06-26 11:27:34', 'zxcmAdmin', '2024-06-26 11:27:34', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805805174799998977, 0, '租赁合同', 'ZL', 5, NULL, '0', 'zxcmAdmin', '2024-06-26 11:27:59', 'zxcmAdmin', '2024-06-26 11:27:59', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805805289224806402, 0, '运营服务合同', 'YY', 6, NULL, '0', 'zxcmAdmin', '2024-06-26 11:28:26', 'zxcmAdmin', '2024-06-26 11:28:26', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805805527515799554, 0, '股权期权类合同', 'GQ', 7, NULL, '0', 'zxcmAdmin', '2024-06-26 11:29:23', 'zxcmAdmin', '2024-06-26 11:29:23', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805805803442282498, 0, '暂未分类的合同', 'WFL', 8, NULL, '0', 'zxcmAdmin', '2024-06-26 11:30:28', 'zxcmAdmin', '2024-06-26 11:30:28', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805805988113293314, 1805801510534389762, '运营商', 'YYS', 0, '[]', '0', 'zxcmAdmin', '2024-06-26 11:31:12', 'zxcmAdmin', '2024-06-30 18:26:17', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805806100633886722, 1805801510534389762, '第三方', 'DSF', 1, NULL, '0', 'zxcmAdmin', '2024-06-26 11:31:39', 'zxcmAdmin', '2024-06-26 11:31:39', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805806221635362818, 1805801619003285505, '短信', 'DX', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:32:08', 'zxcmAdmin', '2024-06-26 11:32:08', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805806388581244929, 1805801619003285505, '语音', 'YY1', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:32:48', 'zxcmAdmin', '2024-06-26 11:32:48', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805806475084570625, 0, '电子券', 'DZQ', 0, NULL, '2', 'zxcmAdmin', '2024-06-26 11:33:09', 'zxcmAdmin', '2024-06-26 11:33:09', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805806672720175106, 1805801619003285505, '电子券', 'DZQ', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:33:56', 'zxcmAdmin', '2024-06-26 11:33:56', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805806775925219330, 1805801619003285505, '授权通信', 'SQ', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:34:20', 'zxcmAdmin', '2024-06-26 11:34:20', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805806892895969282, 0, '技术服务', 'JSFW', 0, NULL, '2', 'zxcmAdmin', '2024-06-26 11:34:48', 'zxcmAdmin', '2024-06-26 11:34:48', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805806982171729922, 1805804467493543938, '技术服务', 'JSFW', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:35:09', 'zxcmAdmin', '2024-06-26 11:35:09', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805807254889570306, 0, '设备采购', 'SBCG', 0, NULL, '2', 'zxcmAdmin', '2024-06-26 11:36:15', 'zxcmAdmin', '2024-06-26 11:36:15', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805808188780716033, 1805804467493543938, '设备采购', 'SBCG', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:39:57', 'zxcmAdmin', '2024-06-26 11:39:57', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805808290589057025, 0, '软件采购', 'RJCG', 0, NULL, '2', 'zxcmAdmin', '2024-06-26 11:40:21', 'zxcmAdmin', '2024-06-26 11:40:21', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805808384210116609, 1805804467493543938, '软件采购', 'RJCG', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:40:44', 'zxcmAdmin', '2024-06-26 11:40:44', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805808745784287233, 1805805072131825665, '政府资助', 'ZFZZ', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:42:10', 'zxcmAdmin', '2024-06-26 11:42:10', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805808872708120577, 1805805174799998977, '物业租赁', 'WYZL', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:42:40', 'zxcmAdmin', '2024-06-26 11:42:40', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805809010637807617, 1805805174799998977, '码号租赁', 'MHZL', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:43:13', 'zxcmAdmin', '2024-06-26 11:43:13', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805809233627979777, 1805805174799998977, '工商地址租赁', 'GSDZZL', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:44:06', 'zxcmAdmin', '2024-06-26 11:44:06', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805809425836154881, 0, '设施设备租赁', 'SSSBZL', 0, NULL, '2', 'zxcmAdmin', '2024-06-26 11:44:52', 'zxcmAdmin', '2024-06-26 11:44:52', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805809516722528257, 1805805174799998977, '设施设备租赁', 'SSSBZL', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:45:14', 'zxcmAdmin', '2024-06-26 11:45:14', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805809796134477826, 1805805289224806402, '行政采购（固定资产、礼品）', 'XZCG', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:46:20', 'zxcmAdmin', '2024-06-26 11:46:20', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805809879055867906, 1805805289224806402, '装修装饰', 'ZXZS', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:46:40', 'zxcmAdmin', '2024-06-26 11:46:40', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805811735349960706, 1805805289224806402, '维修', 'WX', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:54:03', 'zxcmAdmin', '2024-06-26 11:54:03', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805811908591493122, 1805805289224806402, '代理记账', 'DLJZ', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:54:44', 'zxcmAdmin', '2024-06-26 11:54:44', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805812017299464193, 1805805289224806402, '工商服务', 'GSFW', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:55:10', 'zxcmAdmin', '2024-06-26 11:55:10', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805812109758701569, 1805805289224806402, '律师', 'LS', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:55:32', 'zxcmAdmin', '2024-06-26 11:55:32', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805812305016135682, 1805805289224806402, '审计', 'SJ', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:56:19', 'zxcmAdmin', '2024-06-26 11:56:19', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805812383256682497, 1805805289224806402, '猎头', 'LT', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:56:37', 'zxcmAdmin', '2024-06-26 11:56:37', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805812772584562690, 1805805289224806402, '招聘服务', 'ZPFW', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:58:10', 'zxcmAdmin', '2024-06-26 11:58:10', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805812866918653954, 1805805289224806402, '设计', 'SJ1', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:58:33', 'zxcmAdmin', '2024-06-26 11:58:33', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805812968563417090, 1805805289224806402, '固话', 'GH', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:58:57', 'zxcmAdmin', '2024-06-26 11:58:57', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805813049454764033, 1805805289224806402, '网络', 'WL', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:59:16', 'zxcmAdmin', '2024-06-26 11:59:16', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805813133072408577, 1805805289224806402, '域名', 'YM', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 11:59:36', 'zxcmAdmin', '2024-06-26 11:59:36', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805813227964342274, 0, '办公软件', 'BGRJ', 0, NULL, '2', 'zxcmAdmin', '2024-06-26 11:59:59', 'zxcmAdmin', '2024-06-26 11:59:59', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805813327511953410, 1805805289224806402, '办公软件', 'BGRJ', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 12:00:22', 'zxcmAdmin', '2024-06-26 12:00:22', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805813406100627458, 1805805289224806402, '体检', 'TJ', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 12:00:41', 'zxcmAdmin', '2024-06-26 12:00:41', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805813485209395202, 1805805289224806402, '保险', 'BX', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 12:01:00', 'zxcmAdmin', '2024-06-26 12:01:00', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805813639454924801, 1805805289224806402, '直饮水', 'ZYS', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 12:01:37', 'zxcmAdmin', '2024-06-26 12:01:37', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805813713731854337, 1805805289224806402, '活动', 'HD', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 12:01:54', 'zxcmAdmin', '2024-06-26 12:01:54', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805813885274693633, 1805805527515799554, '股权转让/收购协议', 'GQZR', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 12:02:35', 'zxcmAdmin', '2024-06-26 12:02:35', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805814726580772865, 1805805527515799554, '代持股权协议', 'DC', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 12:05:56', 'zxcmAdmin', '2024-06-26 12:05:56', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805814814103314433, 1805805527515799554, '合伙人出资协议', 'HHR', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 12:06:17', 'zxcmAdmin', '2024-06-26 12:06:17', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805814927148195842, 1805805527515799554, '股东退股协议', 'GDTG', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 12:06:44', 'zxcmAdmin', '2024-06-26 12:06:44', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805815102184890370, 1805805527515799554, '股权激励协议', 'GQJL', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 12:07:25', 'zxcmAdmin', '2024-06-26 12:07:25', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805815250587754498, 1805805803442282498, '各种争议解决协议', 'ZYJJ', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 12:08:01', 'zxcmAdmin', '2024-06-26 12:08:01', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805815813052309505, 1805805803442282498, '借款合同（银行、个人、企业）', 'JK', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 12:10:15', 'zxcmAdmin', '2024-06-26 12:10:15', '00000000', NULL, 'swhtsp', 'swhtbg', '0');
INSERT INTO `form` VALUES (1805815927040909313, 1805805803442282498, '居间合同', 'JJHT', 0, NULL, '0', 'zxcmAdmin', '2024-06-26 12:10:42', 'zxcmAdmin', '2024-06-26 12:10:42', '00000000', NULL, 'swhtsp', 'swhtbg', '0');

-- ----------------------------
-- Table structure for form_field
-- ----------------------------
DROP TABLE IF EXISTS `form_field`;
CREATE TABLE `form_field`  (
  `ID` decimal(20, 0) NOT NULL COMMENT 'id',
  `NAME` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '元素名称',
  `KEY_ID` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '元素ID',
  `TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '类型',
  `JSON` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '字段的设置',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of form_field
-- ----------------------------

-- ----------------------------
-- Table structure for form_table_field
-- ----------------------------
DROP TABLE IF EXISTS `form_table_field`;
CREATE TABLE `form_table_field`  (
  `ID` decimal(20, 0) NOT NULL COMMENT 'id',
  `NAME` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '表头名称',
  `KEY_ID` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '表头ID',
  `TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '类型',
  `JSON` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '字段的设置',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `FIELD_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '父id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '子表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of form_table_field
-- ----------------------------

-- ----------------------------
-- Table structure for gen_table
-- ----------------------------
DROP TABLE IF EXISTS `gen_table`;
CREATE TABLE `gen_table`  (
  `TABLE_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '编号',
  `TABLE_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '表名称',
  `TABLE_COMMENT` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '表描述',
  `SUB_TABLE_NAME` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联子表的表名',
  `SUB_TABLE_FK_NAME` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '子表关联的外键名',
  `CLASS_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '实体类名称',
  `TPL_CATEGORY` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '使用的模板（CRUD单表操作 TREE树表操作）',
  `PACKAGE_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生成包路径',
  `MODULE_NAME` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生成模块名',
  `BUSINESS_NAME` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生成业务名',
  `FUNCTION_NAME` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生成功能名',
  `FUNCTION_AUTHOR` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生成功能作者',
  `GEN_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生成代码方式（0ZIP压缩包 1自定义路径）',
  `GEN_PATH` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生成路径（不填默认项目路径）',
  `OPTIONS` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '其它生成选项',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `REMARK` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '代码生成业务表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_table
-- ----------------------------
INSERT INTO `gen_table` VALUES (1800452093518307329, 'sync_account', '第三方账号表', '', '', 'SyncAccount', 'crud', 'com.ruoyi.sync', 'system', 'account', '第三方账号', 'xiaolei', '0', NULL, '{\"treeCode\":null,\"treeName\":null,\"treeParentCode\":null,\"parentMenuId\":null,\"tenantFlag\":\"2\"}', 'zxcmAdmin', '2024-06-11 16:49:54', 'zxcmAdmin', '2024-06-11 16:58:24', NULL);
INSERT INTO `gen_table` VALUES (1803970799200489474, 'sys_user_manage', '人员数据管理', '', '', 'SysUserManage', 'crud', 'com.ruoyi.system', 'system', 'userManage', '用户数据管辖功能', 'yueyang', '0', NULL, '{\"treeCode\":null,\"treeName\":null,\"treeParentCode\":null,\"parentMenuId\":\"1578230801211191297\",\"tenantFlag\":\"2\"}', 'zxcmAdmin', '2024-06-21 09:56:10', 'zxcmAdmin', '2024-06-22 15:37:34', NULL);
INSERT INTO `gen_table` VALUES (1805164099794153474, 'conf_bill_rule_ext', '编号扩展表', '', '', 'ConfBillRuleExt', 'crud', 'com.ruoyi.conf', 'conf', 'billRuleExt', '编号扩展', 'yueyang', NULL, NULL, '{\"treeCode\":null,\"treeName\":null,\"treeParentCode\":null,\"parentMenuId\":null,\"tenantFlag\":\"2\"}', 'zxcmAdmin', '2024-06-24 15:00:01', 'zxcmAdmin', '2024-06-24 17:04:05', NULL);
INSERT INTO `gen_table` VALUES (1810206435578232833, 'conf_signing_subject', '签约主体表', '', '', 'ConfSigningSubject', 'crud', 'com.ruoyi.system', 'system', 'signingSubject', '签约主体', 'ruoyi', '0', NULL, '{\"treeCode\":null,\"treeName\":null,\"treeParentCode\":null,\"parentMenuId\":null,\"tenantFlag\":\"2\"}', 'zxcmAdmin', '2024-05-27 15:52:24', 'zxcmAdmin', '2024-07-08 14:58:21', NULL);

-- ----------------------------
-- Table structure for gen_table_column
-- ----------------------------
DROP TABLE IF EXISTS `gen_table_column`;
CREATE TABLE `gen_table_column`  (
  `COLUMN_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '编号',
  `TABLE_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '归属表编号',
  `COLUMN_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '列名称',
  `COLUMN_COMMENT` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '列描述',
  `COLUMN_TYPE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '列类型',
  `JAVA_TYPE` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT 'JAVA类型',
  `JAVA_FIELD` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'JAVA字段名',
  `IS_PK` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否主键（1是）',
  `IS_INCREMENT` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否自增（1是）',
  `IS_REQUIRED` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否必填（1是）',
  `IS_INSERT` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否为插入字段（1是）',
  `IS_EDIT` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否编辑字段（1是）',
  `IS_LIST` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否列表字段（1是）',
  `IS_QUERY` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否查询字段（1是）',
  `QUERY_TYPE` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '查询方式（等于、不等于、大于、小于、范围）',
  `HTML_TYPE` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）',
  `DICT_TYPE` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '字典类型',
  `SORT` decimal(11, 0) NULL DEFAULT NULL COMMENT '排序',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '代码生成业务表字段' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------
INSERT INTO `gen_table_column` VALUES (1800452093895794689, 1800452093518307329, 'id', '自然主键', 'varchar(50)', 'String', 'id', '1', '0', '1', NULL, '1', '1', NULL, 'EQ', 'input', NULL, 1, 'zxcmAdmin', '2024-06-11 16:56:45', 'zxcmAdmin', '2024-06-11 16:58:24');
INSERT INTO `gen_table_column` VALUES (1800452093895794690, 1800452093518307329, 'user_id', '用户id', 'varchar(50)', 'String', 'userId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 2, 'zxcmAdmin', '2024-06-11 16:56:45', 'zxcmAdmin', '2024-06-11 16:58:24');
INSERT INTO `gen_table_column` VALUES (1800452093954514946, 1800452093518307329, 'third_type', '第三方类型', 'varchar(50)', 'String', 'thirdType', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', NULL, 3, 'zxcmAdmin', '2024-06-11 16:56:45', 'zxcmAdmin', '2024-06-11 16:58:24');
INSERT INTO `gen_table_column` VALUES (1800452093954514947, 1800452093518307329, 'third_id', '第三方账号id', 'varchar(100)', 'String', 'thirdId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 4, 'zxcmAdmin', '2024-06-11 16:56:45', 'zxcmAdmin', '2024-06-11 16:58:24');
INSERT INTO `gen_table_column` VALUES (1800452093954514948, 1800452093518307329, 'third_name', '第三方账号名', 'varchar(255)', 'String', 'thirdName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', NULL, 5, 'zxcmAdmin', '2024-06-11 16:56:45', 'zxcmAdmin', '2024-06-11 16:58:24');
INSERT INTO `gen_table_column` VALUES (1800452093954514949, 1800452093518307329, 'sort_code', '排序', 'bigint', 'Long', 'sortCode', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 6, 'zxcmAdmin', '2024-06-11 16:56:45', 'zxcmAdmin', '2024-06-11 16:58:24');
INSERT INTO `gen_table_column` VALUES (1800452094025818114, 1800452093518307329, 'tenant_id', '租户id', 'varchar(50)', 'String', 'tenantId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 7, 'zxcmAdmin', '2024-06-11 16:56:45', 'zxcmAdmin', '2024-06-11 16:58:24');
INSERT INTO `gen_table_column` VALUES (1800452094025818115, 1800452093518307329, 'del_flag', '0 未删除 2 已删除', 'char(1)', 'String', 'delFlag', '0', '0', '1', NULL, NULL, NULL, NULL, 'EQ', 'input', NULL, 8, 'zxcmAdmin', '2024-06-11 16:56:45', 'zxcmAdmin', '2024-06-11 16:58:24');
INSERT INTO `gen_table_column` VALUES (1800452094025818116, 1800452093518307329, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', NULL, NULL, NULL, NULL, NULL, 'EQ', 'input', NULL, 9, 'zxcmAdmin', '2024-06-11 16:56:45', 'zxcmAdmin', '2024-06-11 16:58:25');
INSERT INTO `gen_table_column` VALUES (1800452094025818117, 1800452093518307329, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', NULL, NULL, NULL, NULL, NULL, 'EQ', 'datetime', NULL, 10, 'zxcmAdmin', '2024-06-11 16:56:45', 'zxcmAdmin', '2024-06-11 16:58:25');
INSERT INTO `gen_table_column` VALUES (1800452094025818118, 1800452093518307329, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', NULL, NULL, NULL, NULL, NULL, 'EQ', 'input', NULL, 11, 'zxcmAdmin', '2024-06-11 16:56:45', 'zxcmAdmin', '2024-06-11 16:58:25');
INSERT INTO `gen_table_column` VALUES (1800452094025818119, 1800452093518307329, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', NULL, NULL, NULL, NULL, NULL, 'EQ', 'datetime', NULL, 12, 'zxcmAdmin', '2024-06-11 16:56:45', 'zxcmAdmin', '2024-06-11 16:58:25');
INSERT INTO `gen_table_column` VALUES (1803970799326318593, 1803970799200489474, 'manager_user', '管理用户', 'varchar(20)', 'String', 'managerUser', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 2, 'zxcmAdmin', '2024-06-21 09:58:49', 'zxcmAdmin', '2024-06-22 15:37:34');
INSERT INTO `gen_table_column` VALUES (1803970799326318594, 1803970799200489474, 'managed_users', '被管理用户', 'varchar(20)', 'String', 'managedUsers', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 3, 'zxcmAdmin', '2024-06-21 09:58:49', 'zxcmAdmin', '2024-06-22 15:37:34');
INSERT INTO `gen_table_column` VALUES (1803970799326318595, 1803970799200489474, 'TENANT_ID', '租户ID', 'varchar(64)', 'String', 'tenantId', '0', '0', '1', NULL, NULL, NULL, NULL, 'EQ', 'input', NULL, 4, 'zxcmAdmin', '2024-06-21 09:58:49', 'zxcmAdmin', '2024-06-22 15:37:34');
INSERT INTO `gen_table_column` VALUES (1803970799326318596, 1803970799200489474, 'title', '说明', 'varchar(255)', 'String', 'title', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 5, 'zxcmAdmin', '2024-06-21 09:58:49', 'zxcmAdmin', '2024-06-22 15:37:34');
INSERT INTO `gen_table_column` VALUES (1803970799326318597, 1803970799200489474, 'DEL_FLAG', '0 未删除 2 已删除', 'char(1)', 'String', 'delFlag', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 6, 'zxcmAdmin', '2024-06-21 09:58:49', 'zxcmAdmin', '2024-06-22 15:37:34');
INSERT INTO `gen_table_column` VALUES (1803970799326318598, 1803970799200489474, 'CREATE_BY', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '1', NULL, NULL, NULL, NULL, 'EQ', 'input', NULL, 7, 'zxcmAdmin', '2024-06-21 09:58:49', 'zxcmAdmin', '2024-06-22 15:37:34');
INSERT INTO `gen_table_column` VALUES (1803970799326318599, 1803970799200489474, 'CREATE_TIME', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '1', NULL, NULL, NULL, NULL, 'EQ', 'datetime', NULL, 8, 'zxcmAdmin', '2024-06-21 09:58:49', 'zxcmAdmin', '2024-06-22 15:37:34');
INSERT INTO `gen_table_column` VALUES (1803970799326318600, 1803970799200489474, 'UPDATE_BY', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '1', NULL, NULL, NULL, NULL, 'EQ', 'input', NULL, 9, 'zxcmAdmin', '2024-06-21 09:58:49', 'zxcmAdmin', '2024-06-22 15:37:34');
INSERT INTO `gen_table_column` VALUES (1803970799326318601, 1803970799200489474, 'UPDATE_TIME', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '1', NULL, NULL, NULL, NULL, 'EQ', 'datetime', NULL, 10, 'zxcmAdmin', '2024-06-21 09:58:49', 'zxcmAdmin', '2024-06-22 15:37:34');
INSERT INTO `gen_table_column` VALUES (1803970799326318602, 1803970799200489474, 'REMARK', '备注', 'text', 'String', 'REMARK', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'textarea', NULL, 11, 'zxcmAdmin', '2024-06-21 09:58:49', 'zxcmAdmin', '2024-06-22 15:37:34');
INSERT INTO `gen_table_column` VALUES (1803974574287998978, 1803970799200489474, 'id', '主键', 'varchar(20)', 'String', 'id', '1', '0', '1', NULL, '1', '1', NULL, 'EQ', 'input', NULL, 1, 'zxcmAdmin', '2024-06-21 10:13:49', 'zxcmAdmin', '2024-06-22 15:37:34');
INSERT INTO `gen_table_column` VALUES (1805164100058394626, 1805164099794153474, 'ID', 'id', 'bigint', 'Long', 'id', '1', '0', '1', NULL, '1', '1', NULL, 'EQ', 'input', NULL, 1, 'zxcmAdmin', '2024-06-24 17:00:34', 'zxcmAdmin', '2024-06-24 17:04:05');
INSERT INTO `gen_table_column` VALUES (1805164100125503489, 1805164099794153474, 'type', '独立编号类型，主体、类型、父合同等', 'varchar(255)', 'String', 'type', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', NULL, 2, 'zxcmAdmin', '2024-06-24 17:00:34', 'zxcmAdmin', '2024-06-24 17:04:05');
INSERT INTO `gen_table_column` VALUES (1805164100125503490, 1805164099794153474, 'type_key', '独立编号的key', 'varchar(255)', 'String', 'typeKey', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 3, 'zxcmAdmin', '2024-06-24 17:00:34', 'zxcmAdmin', '2024-06-24 17:04:05');
INSERT INTO `gen_table_column` VALUES (1805164100125503491, 1805164099794153474, 'THIS_NUMBER', '当前流水号', 'decimal(20,0)', 'Long', 'thisNumber', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 4, 'zxcmAdmin', '2024-06-24 17:00:34', 'zxcmAdmin', '2024-06-24 17:04:05');
INSERT INTO `gen_table_column` VALUES (1805164100125503492, 1805164099794153474, 'START_NUMBER', '开始编号', 'decimal(20,0)', 'Long', 'startNumber', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 5, 'zxcmAdmin', '2024-06-24 17:00:34', 'zxcmAdmin', '2024-06-24 17:04:05');
INSERT INTO `gen_table_column` VALUES (1805164100125503493, 1805164099794153474, 'NUMBER_LENGTH', '流水编号位数', 'decimal(20,0)', 'Long', 'numberLength', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 6, 'zxcmAdmin', '2024-06-24 17:00:34', 'zxcmAdmin', '2024-06-24 17:04:05');
INSERT INTO `gen_table_column` VALUES (1805164100125503494, 1805164099794153474, 'NUMBER_TYPE', '编号类型（自动累加、日累加、月累加、年累加）', 'varchar(20)', 'String', 'numberType', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', NULL, 7, 'zxcmAdmin', '2024-06-24 17:00:34', 'zxcmAdmin', '2024-06-24 17:04:05');
INSERT INTO `gen_table_column` VALUES (1805164100188418049, 1805164099794153474, 'THIS_NUMBER_DATE', '当前编号生成的时间', 'datetime', 'Date', 'thisNumberDate', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'datetime', NULL, 8, 'zxcmAdmin', '2024-06-24 17:00:34', 'zxcmAdmin', '2024-06-24 17:04:05');
INSERT INTO `gen_table_column` VALUES (1805164100188418050, 1805164099794153474, 'DEL_FLAG', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 9, 'zxcmAdmin', '2024-06-24 17:00:34', 'zxcmAdmin', '2024-06-24 17:04:05');
INSERT INTO `gen_table_column` VALUES (1805164100188418051, 1805164099794153474, 'CREATE_BY', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '1', NULL, NULL, NULL, NULL, 'EQ', 'input', NULL, 10, 'zxcmAdmin', '2024-06-24 17:00:34', 'zxcmAdmin', '2024-06-24 17:04:05');
INSERT INTO `gen_table_column` VALUES (1805164100188418052, 1805164099794153474, 'CREATE_TIME', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '1', NULL, NULL, NULL, NULL, 'EQ', 'datetime', NULL, 11, 'zxcmAdmin', '2024-06-24 17:00:34', 'zxcmAdmin', '2024-06-24 17:04:05');
INSERT INTO `gen_table_column` VALUES (1805164100188418053, 1805164099794153474, 'UPDATE_BY', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '1', NULL, NULL, NULL, NULL, 'EQ', 'input', NULL, 12, 'zxcmAdmin', '2024-06-24 17:00:34', 'zxcmAdmin', '2024-06-24 17:04:05');
INSERT INTO `gen_table_column` VALUES (1805164100188418054, 1805164099794153474, 'UPDATE_TIME', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '1', NULL, NULL, NULL, NULL, 'EQ', 'datetime', NULL, 13, 'zxcmAdmin', '2024-06-24 17:00:34', 'zxcmAdmin', '2024-06-24 17:04:05');
INSERT INTO `gen_table_column` VALUES (1805164100188418055, 1805164099794153474, 'TENANT_ID', '租户id', 'varchar(64)', 'String', 'tenantId', '0', '0', '1', NULL, NULL, NULL, NULL, 'EQ', 'input', NULL, 14, 'zxcmAdmin', '2024-06-24 17:00:34', 'zxcmAdmin', '2024-06-24 17:04:05');
INSERT INTO `gen_table_column` VALUES (1810206435842473985, 1810206435578232833, 'ID', '主键', 'varchar(64)', 'String', 'ID', '1', '0', '1', NULL, '1', '1', NULL, 'EQ', 'input', NULL, 1, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435909582849, 1810206435578232833, 'SIGNING_SUBJECT_CODE', '签约主体编号', 'varchar(100)', 'String', 'signingSubjectCode', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 2, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435909582850, 1810206435578232833, 'SIGNING_SUBJECT_NAME', '签约主体名称', 'varchar(100)', 'String', 'signingSubjectName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', NULL, 3, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435909582851, 1810206435578232833, 'BUSINESS_STATUS', '企业经营状态', 'varchar(10)', 'String', 'businessStatus', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'radio', NULL, 4, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435909582852, 1810206435578232833, 'USCC', '统一社会信用代码', 'varchar(36)', 'String', 'USCC', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 5, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435909582853, 1810206435578232833, 'CREATE_BY', '创建人', 'varchar(64)', 'String', 'createBy', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 6, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435909582854, 1810206435578232833, 'CREATE_TIME', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'datetime', NULL, 7, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435909582855, 1810206435578232833, 'UPDATE_BY', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 8, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435909582856, 1810206435578232833, 'UPDATE_TIME', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'datetime', NULL, 9, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497410, 1810206435578232833, 'DEL_FLAG', '0 未删除 2 已删除', 'char(1)', 'String', 'delFlag', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 10, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497411, 1810206435578232833, 'REMARKS', '备注', 'longtext', 'String', 'REMARKS', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'textarea', NULL, 11, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497412, 1810206435578232833, 'TENANT_ID', '租户id', 'varchar(64)', 'String', 'tenantId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 12, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497413, 1810206435578232833, 'STATUS', '可用状态', 'char(1)', 'String', 'STATUS', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'radio', NULL, 13, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497414, 1810206435578232833, 'LEGAL_PERSON_NAME', '法人姓名', 'varchar(20)', 'String', 'legalPersonName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', NULL, 14, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497415, 1810206435578232833, 'LEGAL_PERSON_ID_CARD', '法人身份证号', 'varchar(50)', 'String', 'legalPersonIdCard', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 15, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497416, 1810206435578232833, 'BUSINESS_START_DATE', '', 'date', 'Date', 'businessStartDate', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'datetime', NULL, 16, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497417, 1810206435578232833, 'BUSINESS_END_DATE', '', 'date', 'Date', 'businessEndDate', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'datetime', NULL, 17, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497418, 1810206435578232833, 'FOREVER', '', 'smallint', 'Long', 'FOREVER', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 18, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497419, 1810206435578232833, 'REGISTERED_CAPITAL', '', 'varchar(64)', 'String', 'registeredCapital', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 19, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497420, 1810206435578232833, 'TEL', '', 'varchar(64)', 'String', 'TEL', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 20, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497421, 1810206435578232833, 'FAX', '', 'varchar(64)', 'String', 'FAX', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 21, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497422, 1810206435578232833, 'AREA_CODE', '', 'varchar(32)', 'String', 'areaCode', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 22, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497423, 1810206435578232833, 'AREA_NAME', '', 'varchar(200)', 'String', 'areaName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', NULL, 23, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497424, 1810206435578232833, 'BANK_JSON', '银行卡信息', 'varchar(4000)', 'String', 'bankJson', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'textarea', NULL, 24, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497425, 1810206435578232833, 'CONTACTS', '', 'varchar(4000)', 'String', 'CONTACTS', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'textarea', NULL, 25, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');
INSERT INTO `gen_table_column` VALUES (1810206435972497426, 1810206435578232833, 'ADDRESS', '', 'varchar(200)', 'String', 'ADDRESS', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', NULL, 26, 'zxcmAdmin', '2024-07-08 14:57:01', 'zxcmAdmin', '2024-07-08 14:58:21');

-- ----------------------------
-- Table structure for notify_announcement
-- ----------------------------
DROP TABLE IF EXISTS `notify_announcement`;
CREATE TABLE `notify_announcement`  (
  `ID` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `TITLE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '标题',
  `MSG_CONTENT` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '内容',
  `START_TIME` datetime(0) NULL DEFAULT NULL COMMENT '开始时间',
  `END_TIME` datetime(0) NULL DEFAULT NULL COMMENT '结束时间',
  `SENDER` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '发布人',
  `PRIORITY` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '优先级（L低，M中，H高）',
  `MSG_CATEGORY` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '消息类型1:通知公告2:系统消息',
  `MSG_TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '通告对象类型（USER:指定用户，ALL:全体用户）',
  `SEND_STATUS` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '发布状态（0未发布，1已发布，2已撤销）',
  `SEND_TIME` datetime(0) NULL DEFAULT NULL COMMENT '发布时间',
  `CANCEL_TIME` datetime(0) NULL DEFAULT NULL COMMENT '撤销时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `BUS_TYPE` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '业务类型(email:邮件 bpm:流程)',
  `BUS_ID` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '业务id',
  `OPEN_TYPE` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '打开方式(组件：component 路由：url)',
  `OPEN_PAGE` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '组件/路由 地址',
  `CREATE_BY` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `USER_IDS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '指定用户',
  `MSG_ABSTRACT` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '摘要',
  `DT_TASK_ID` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '钉钉task_id，用于撤回消息',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '系统通告表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of notify_announcement
-- ----------------------------

-- ----------------------------
-- Table structure for notify_announcement_send
-- ----------------------------
DROP TABLE IF EXISTS `notify_announcement_send`;
CREATE TABLE `notify_announcement_send`  (
  `ID` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `ANNT_ID` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '通告ID',
  `USER_ID` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户id',
  `READ_FLAG` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '阅读状态（0未读，1已读）',
  `READ_TIME` datetime(0) NULL DEFAULT NULL COMMENT '阅读时间',
  `CREATE_BY` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户通告阅读标记表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of notify_announcement_send
-- ----------------------------

-- ----------------------------
-- Table structure for notify_log
-- ----------------------------
DROP TABLE IF EXISTS `notify_log`;
CREATE TABLE `notify_log`  (
  `ID` decimal(20, 0) NOT NULL COMMENT 'ID',
  `TITLE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '消息标题',
  `TYPE` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '发送方式：1短信 2邮件 3微信',
  `RECEIVER` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '接收人',
  `PARAM` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '发送所需参数Json格式',
  `CONTENT` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '推送内容',
  `SEND_TIME` datetime(0) NULL DEFAULT NULL COMMENT '推送时间',
  `SEND_STATUS` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '推送状态 0未推送 1推送成功 2推送失败 -1失败不再发送',
  `SEND_NUM` decimal(11, 0) NULL DEFAULT NULL COMMENT '发送次数 超过5次不再发送',
  `RESULT` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '推送失败原因',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '消息通知记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of notify_log
-- ----------------------------

-- ----------------------------
-- Table structure for notify_schedule
-- ----------------------------
DROP TABLE IF EXISTS `notify_schedule`;
CREATE TABLE `notify_schedule`  (
  `ID` bigint NOT NULL COMMENT 'ID',
  `BIZ_TYPE` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '业务类型，1表是合同到期',
  `TEMPLATE_CODE` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '消息模板code',
  `SPAN_TIME` decimal(10, 0) NULL DEFAULT NULL COMMENT '时间，比如是30天前，7天前等',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL,
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL,
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL,
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `TO_USERS` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '推送给谁，多个用,号隔开',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '消息推送计划任务表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of notify_schedule
-- ----------------------------
INSERT INTO `notify_schedule` VALUES (2, 'contract_end', 'CONTRACT_END_PRE_EMAIL', 45, '1', '2023-06-28 18:20:16', '1', '2023-06-28 18:20:20', '0', '合同到期提醒', '00000000', NULL);
INSERT INTO `notify_schedule` VALUES (3, 'contract_end', 'CONTRACT_END_PRE_EMAIL', 30, '1', '2023-06-28 18:20:16', '1', '2023-06-28 18:20:20', '0', '合同到期提醒', '00000000', NULL);
INSERT INTO `notify_schedule` VALUES (4, 'contract_end', 'CONTRACT_END_PRE_EMAIL', 15, '1', '2023-06-28 18:20:16', '1', '2023-06-28 18:20:20', '0', '合同到期提醒', '00000000', NULL);
INSERT INTO `notify_schedule` VALUES (5, 'contract_end', 'CONTRACT_END_PRE_EMAIL', 1, '1', '2023-06-28 18:20:16', '1', '2023-06-28 18:20:20', '0', '合同到期提醒', '00000000', NULL);
INSERT INTO `notify_schedule` VALUES (6, 'back_contract', 'BACK_CONTRACT_EMAIL', -6, '1', '2023-07-12 11:21:05', 'zxcmAdmin', '2023-07-31 23:23:33', '0', '合同收回提醒', '00000000', NULL);
INSERT INTO `notify_schedule` VALUES (9, 'contract_end', 'CONTRACT_END_PRE', 45, '1', '2023-11-06 16:54:35', '1', '2023-11-06 16:54:35', '0', '合同到期提醒', '00000000', NULL);
INSERT INTO `notify_schedule` VALUES (10, 'contract_end', 'CONTRACT_END_PRE', 30, '1', '2023-11-06 16:54:35', '1', '2023-11-06 16:54:35', '0', '合同到期提醒', '00000000', NULL);
INSERT INTO `notify_schedule` VALUES (11, 'contract_end', 'CONTRACT_END_PRE', 15, '1', '2023-11-06 16:54:36', '1', '2023-11-06 16:54:36', '0', '合同到期提醒', '00000000', NULL);
INSERT INTO `notify_schedule` VALUES (12, 'contract_end', 'CONTRACT_END_PRE', 1, '1', '2023-11-06 16:54:36', '1', '2023-11-06 16:54:36', '0', '合同到期提醒', '00000000', NULL);

-- ----------------------------
-- Table structure for notify_template
-- ----------------------------
DROP TABLE IF EXISTS `notify_template`;
CREATE TABLE `notify_template`  (
  `ID` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `TEMPLATE_NAME` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模板标题',
  `TEMPLATE_CODE` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模板CODE',
  `TEMPLATE_TYPE` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模板类型：1短信 2邮件 3微信',
  `TEMPLATE_CONTENT` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '模板内容',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `OPEN_PAGE` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '跳转的url',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 412 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '消息模板' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of notify_template
-- ----------------------------
INSERT INTO `notify_template` VALUES (100, '合同移交提醒', 'WORK_HANDOVER', '4', '【系统通知】系统管理员将【${user1}】的${num}份合同移交给【${user2}】', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '系统管理员操作合同移交时，接收人、移交人收到通知', '/contract/book');
INSERT INTO `notify_template` VALUES (101, '存量合同确认复核', 'STOCK_CONTRACT_RE_AUDIT_PASS', '4', NULL, 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '存量合同发起复核并复核通过，合同负责人收到通知', NULL);
INSERT INTO `notify_template` VALUES (102, '存量合同复核通过', 'STOCK_CONTRACT_CONFIRM_RE_AUDIT_PASS', '4', NULL, 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '未配置复核，操作者直接确认复核，合同负责人收到通知', NULL);
INSERT INTO `notify_template` VALUES (105, '合同用印结果', 'CONTRACT_USE_SEAL_FINISH', '4', '【系统通知】合同【${contractName}】已完成用印，请注意查看。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '合同用印流程结束，拟稿人收到通知', '/contract/contractAudit');
INSERT INTO `notify_template` VALUES (106, '任务负责人定义', 'CONTRACT_SET_JOB_DIRECTOR', '4', '【系统通知】【${user1}】已于【${date}】将您定义为任务【${taskName}】的任务负责人。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '合同负责人添加任务负责人，任务负责人收到通知', '/fulfil/fulfilTask');
INSERT INTO `notify_template` VALUES (107, '指定合同负责人', 'CONTRACT_SETTING_DIRECTOR', '4', '【系统通知】【${user}】已于【${date}】将您定义为合同【${contractName}】的负责人。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '拟稿人定义合同负责人，合同负责人收到通知', '/contract/book');
INSERT INTO `notify_template` VALUES (108, '合同复核通过', 'CONTRACT_RE_AUDIT_PASS', '4', '【系统通知】合同【${contractName}】已进行复核，复核结果为【复核通过】。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '合同复核通过，拟稿人和合同负责人收到通知', '/contract/contractTask');
INSERT INTO `notify_template` VALUES (109, '合同复核不通过', 'CONTRACT_RE_AUDIT_NO_PASS', '4', '【系统通知】合同【${contractName}】已进行复核，复核结果为【复核不通过】。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '合同复核不通过，拟稿人收到通知', '/contract/contractAudit');
INSERT INTO `notify_template` VALUES (112, '协同人退出', 'CONTRACT_REVIEWER_QUIT', '4', '【系统通知】【${user}】已于【${date}】退出合同【${contractName}】的协同。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '协同人退出协同，拟稿人收到通知', '/contract/contractDraft');
INSERT INTO `notify_template` VALUES (113, '打开协同权限', 'CONTRACT_REVIEWER_OPEN_AUTH', '4', '【系统通知】【${user}】已于【${date}】添加您为合同【${contractName}】的协同人。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '拟稿人打开协同人的协同权限，协同人收到通知', '/draftCoordination');
INSERT INTO `notify_template` VALUES (114, '任务挂起通知', 'CONTRACT_JOB_SUSPEND_DIRECTOR', '4', '【系统通知】任务【${taskName}】已于【${date}】挂起！', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '合同变更中，任务挂起，任务负责人收到通知', '/fulfil/fulfilTask');
INSERT INTO `notify_template` VALUES (115, '任务超期提醒通知', 'CONTRACT_JOB_OVERDUE', '4', '【系统通知】合同【${contractName}】的任务【${taskName}】已于【${date}】达到超时提醒预警线。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '当任务达到预设的超期预警线时，任务负责人和合同负责人收到通知', '/fulfil/fulfilTask');
INSERT INTO `notify_template` VALUES (116, '合同任务完成', 'CONTRACT_JOB_FINISH', '4', '【系统通知】任务【${taskName}】已于【${date}】完成，您可通过“履行跟踪”菜单进入查看任务执行情况！', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '任务负责人完成任务后，合同负责人收到通知', '/fulfil/fulfilTask');
INSERT INTO `notify_template` VALUES (117, '合同任务到期', 'CONTRACT_JOB_EXPIRE', '4', '【系统通知】合同【${contractName}】的任务【${taskName}】将于【${date}】结束，如果还未处理，请及时处理！', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '任务到达到期时间，任务负责人以及合同负责人收到通知', '/fulfil/fulfilTask');
INSERT INTO `notify_template` VALUES (118, '任务关闭通知', 'CONTRACT_JOB_CLOSE_DIRECTOR', '4', '【系统通知】任务【${taskName}】已于【${date}】关闭！', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '合同变更完成后，任务结束，任务负责人收到通知', '/fulfil/fulfilTask');
INSERT INTO `notify_template` VALUES (119, '合同生效', 'CONTRACT_IN_FORCE', '4', '【系统通知】合同【${contractName}】将于【${date}】开始生效。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '合同到达生效时间，合同负责人收到通知', '/contract/contractTask');
INSERT INTO `notify_template` VALUES (120, '拟稿人发起审批', 'CONTRACT_INITIATE_APPROVE', '4', '【系统通知】【${user}】已于【${date}】将合同【${contractName}】发起审批，您无须再协同', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '拟稿人发起审批后，协同人收到通知', '/contract/contractIParticipateIn');
INSERT INTO `notify_template` VALUES (121, '合同定稿', 'CONTRACT_FINALIZED', '4', NULL, 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '拟稿人定稿合同，协同人收到通知', NULL);
INSERT INTO `notify_template` VALUES (122, '合同到期提醒', 'CONTRACT_END_PRE_EMAIL', '2', '<div>\r\n  <includetail>\r\n    <div align=\"center\">\r\n      <div\r\n        class=\"open_email\"\r\n        style=\"\r\n          margin-left: 8px;\r\n          margin-top: 8px;\r\n          margin-bottom: 8px;\r\n          margin-right: 8px;\r\n        \"\r\n      >\r\n        <div>\r\n          <br />\r\n          <span class=\"genEmailContent\">\r\n            <div\r\n              id=\"cTMail-Wrap\"\r\n              style=\"\r\n                word-break: break-all;\r\n                box-sizing: border-box;\r\n                text-align: center;\r\n                min-width: 320px;\r\n                max-width: 660px;\r\n                border: 1px solid #f6f6f6;\r\n                background-color: #f7f8fa;\r\n                margin: auto;\r\n                padding: 20px 0 30px;\r\n                font-family: \'helvetica neue\', PingFangSC-Light, arial,\r\n                  \'hiragino sans gb\', \'microsoft yahei ui\', \'microsoft yahei\',\r\n                  simsun, sans-serif;\r\n              \"\r\n            >\r\n              <div class=\"main-content\" style=\"\">\r\n                <table\r\n                  style=\"\r\n                    width: 100%;\r\n                    font-weight: 300;\r\n                    margin-bottom: 10px;\r\n                    border-collapse: collapse;\r\n                  \"\r\n                >\r\n                  <tbody>\r\n                    <tr style=\"font-weight: 300\">\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                      <td style=\"max-width: 600px\">\r\n                        <p\r\n                          style=\"\r\n                            height: 2px;\r\n                            background-color: #00a4ff;\r\n                            border: 0;\r\n                            font-size: 0;\r\n                            padding: 0;\r\n                            width: 100%;\r\n                            margin-top: 20px;\r\n                          \"\r\n                        ></p>\r\n\r\n                        <div\r\n                          id=\"cTMail-inner\"\r\n                          style=\"\r\n                            background-color: #fff;\r\n                            padding: 23px 0 20px;\r\n                            box-shadow: 0px 1px 1px 0px rgba(122, 55, 55, 0.2);\r\n                            text-align: left;\r\n                          \"\r\n                        >\r\n                          <table\r\n                            style=\"\r\n                              width: 100%;\r\n                              font-weight: 300;\r\n                              margin-bottom: 10px;\r\n                              border-collapse: collapse;\r\n                              text-align: left;\r\n                            \"\r\n                          >\r\n                            <tbody>\r\n                              <tr style=\"font-weight: 300\">\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n\r\n                                <td style=\"max-width: 480px; text-align: left\">\r\n                                  <h1\r\n                                    id=\"cTMail-title\"\r\n                                    style=\"\r\n                                      font-size: 20px;\r\n                                      line-height: 36px;\r\n                                      margin: 0px 0px 22px;\r\n                                    \"\r\n                                  >\r\n                                    合同系统消息提醒\r\n                                  </h1>\r\n\r\n                                  【系统通知】合同【${contractName}】将于【${date}】结束，请注意查看信息。\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      font-size: 14px;\r\n                                      color: rgb(156, 88, 88);\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      word-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <a\r\n                                      id=\"cTMail-btn\"\r\n                                      href=\"${url}\"\r\n                                      title=\"\"\r\n                                      style=\"\r\n                                        font-size: 16px;\r\n                                        line-height: 45px;\r\n                                        display: block;\r\n                                        background-color: rgb(0, 164, 255);\r\n                                        color: rgb(255, 255, 255);\r\n                                        text-align: center;\r\n                                        text-decoration: none;\r\n                                        margin-top: 20px;\r\n                                        border-radius: 3px;\r\n                                      \"\r\n                                    >\r\n                                      点击此处访问系统\r\n                                    </a>\r\n                                  </p>\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      overflow-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <span\r\n                                      style=\"\r\n                                        color: rgb(51, 51, 51);\r\n                                        font-size: 14px;\r\n                                      \"\r\n                                    >\r\n                                      <br />\r\n                                      无法正常显示？请复制以下链接至浏览器打开：\r\n                                      <br />\r\n                                      <a\r\n                                        href=\"\"\r\n                                        title=\"\"\r\n                                        style=\"\r\n                                          color: rgb(0, 164, 255);\r\n                                          text-decoration: none;\r\n                                          word-break: break-all;\r\n                                          overflow-wrap: normal;\r\n                                          font-size: 14px;\r\n                                        \"\r\n                                      >\r\n                                        ${url}\r\n                                      </a>\r\n                                    </span>\r\n                                  </p>\r\n                                </td>\r\n\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n                              </tr>\r\n                            </tbody>\r\n                          </table>\r\n                        </div>\r\n                      </td>\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                    </tr>\r\n                  </tbody>\r\n                </table>\r\n              </div>\r\n            </div>\r\n          </span>\r\n        </div>\r\n      </div>\r\n    </div>\r\n  </includetail>\r\n</div>\r\n', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '合同即将到达结束时间，合同负责人收到通知', NULL);
INSERT INTO `notify_template` VALUES (123, '合同负责人变更', 'CONTRACT_DIRECTOR_CHANGE', '4', '【系统通知】合同【${contractName}】的负责人发生变更，由【${user1}】变更为【${user2}】', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '拟变更合同负责人后，原合同负责人和变更后的合同负责人收到通知', '/contract/book');
INSERT INTO `notify_template` VALUES (124, '删除协同人', 'CONTRACT_DELETE_REVIEWER', '4', '【系统通知】【${user}】已于【${date}】将您移除合同【${contractName}】的协同。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '拟稿人删除协同人，协同人收到通知', '/draftCoordination');
INSERT INTO `notify_template` VALUES (125, '变更单用印结果', 'CONTRACT_CHANGE_USE_SEAL_FINISH', '4', '【系统通知】合同【${contractName}】的变更单已于【${date}】结束用印。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '变更单用印流程结束，申请人收到通知', '/contract/contractAudit');
INSERT INTO `notify_template` VALUES (126, '变更单复核通过', 'CONTRACT_CHANGE_RE_AUDIT_PASS', '4', '【系统通知】合同【${contractName}】的变更已于【${date}】结束复核，复核结果为【复核通过】。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '变更单复核通过，合同负责人收到通知', '/contract/contractTask');
INSERT INTO `notify_template` VALUES (127, '变更单复核不通过', 'CONTRACT_CHANGE_RE_AUDIT_NO_PASS', '4', '【系统通知】合同【${contractName}】的变更已于【${date}】结束复核，复核结果为【不通过】。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '变更单复核不通过，申请人收到通知', '/contract/contractAudit');
INSERT INTO `notify_template` VALUES (128, '变更单到达用印通知', 'CONTRACT_CHANGE_BEING_SEAL', '4', '【系统通知】合同【${contractName}】的变更需要用印，您可以通过“用印管理”菜单进入对合同进行处理。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '变更单到达用印节点，印章管理员收到通知', '/auditFlow/seal');
INSERT INTO `notify_template` VALUES (129, '变更单审批节点到达', 'CONTRACT_CHANGE_BEING_APPROVE', '4', '【系统通知】合同【${contractName}】的变更单当前审批人为您，您可以通过“变更单审批”菜单进入对合同进行审批。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '变更单审批到达审批人节点，审批人收到通知', '/auditFlow/contractAuditForm');
INSERT INTO `notify_template` VALUES (130, '变更单审批通过', 'CONTRACT_CHANGE_APPROVE_PASS', '4', '【系统通知】合同【${contractName}】的变更流程已于【${date}】结束审批流程，审批结果为【审批通过】。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '针对审批通过的变更单，申请人收到通知', '/contract/contractAudit');
INSERT INTO `notify_template` VALUES (131, '变更单审批不通过', 'CONTRACT_CHANGE_APPROVE_NO_PASS', '4', '【系统通知】合同【${contractName}】的变更流程已于【${date}】结束审批流程，审批结果为【审批不通过】。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '针对审批不通过的变更单，申请人收到通知', '/contract/contractAudit');
INSERT INTO `notify_template` VALUES (133, '合同到达用印通知', 'CONTRACT_BEING_SEAL', '4', '【系统通知】合同【${contractName}】当前需要用印，您可通过“用印管理”菜单进入对合同进行处理。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '合同到达用印节点，印章管理员收到通知', '/auditFlow/seal');
INSERT INTO `notify_template` VALUES (134, '审批节点到达', 'CONTRACT_BEING_APPROVE', '4', '【系统通知】合同【${contractName}】当前审批人为您，您可通过“合同审签-审批管理”菜单进入对合同进行审批。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '审批到达审批人节点，审批人收到通知', '/auditFlow/contractAuditForm');
INSERT INTO `notify_template` VALUES (135, '审批通过', 'CONTRACT_APPROVE_PASS', '4', '【系统通知】合同【${contractName}】已于【${date}】结束审批流程，审批结果为【审批通过】。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '针对审批通过的合同，拟稿人收到通知', '/contract/contractAudit');
INSERT INTO `notify_template` VALUES (136, '审批不通过', 'CONTRACT_APPROVE_NO_PASS', '4', '【系统通知】合同【${contractName}】已于【${date}】结束审批流程，审批结果为【审批不通过】。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '针对审批不通过的合同，拟稿人收到通知', '/contract/contractAudit');
INSERT INTO `notify_template` VALUES (138, '添加协同人', 'CONTRACT_ADD_REVIEWER', '4', '【系统通知】【${user}】已于【${date}】将您设置为合同【${contractName}】的协同人', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '拟稿人添加协同人，协同人收到通知', '/draftCoordination');
INSERT INTO `notify_template` VALUES (139, '合同催办消息', 'CONTRACT_COLLAB_INFO', '4', '【系统通知】合同【${contractName}】需要您进行协同【${infoType}】，请您及时处理。', 'admin', '2024-03-13 10:54:07', 'admin', '2024-03-13 10:54:14', '0', '合同催办提醒', '/draftCoordination');
INSERT INTO `notify_template` VALUES (140, '协同完成提醒', 'CONTRACT_REVIEWER_SUCCESS', '4', '【系统通知】【${user}】已于【${date}】完成合同【${contractName}】的协同。', 'admin', '2024-03-13 11:09:01', 'admin', '2024-03-13 11:09:08', '0', '合同协同完成提醒草拟人', '/contract/contractDraft');
INSERT INTO `notify_template` VALUES (141, '协同人退出', 'CONTRACT_REVIEWER_QUIT_SMS', '1', '【系统通知】【${user}】已于【${date}】退出合同【${contractName}】的协同。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '协同人退出协同，拟稿人收到通知', NULL);
INSERT INTO `notify_template` VALUES (142, '删除协同人', 'CONTRACT_DELETE_REVIEWER_SMS', '1', '【系统通知】【${user}】已于【${date}】将您移除合同【${contractName}】的协同。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '拟稿人删除协同人，协同人收到通知', NULL);
INSERT INTO `notify_template` VALUES (143, '添加协同人', 'CONTRACT_ADD_REVIEWER_SMS', '1', '【系统通知】【${user}】已于【${date}】将您设置为合同【${contractName}】的协同人', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '拟稿人添加协同人，协同人收到通知', NULL);
INSERT INTO `notify_template` VALUES (144, '合同催办消息', 'CONTRACT_COLLAB_INFO_SMS', '1', '【系统通知】合同【${contractName}】需要您进行协同【${infoType}】，请您及时处理。', 'admin', '2024-03-13 10:54:07', 'admin', '2024-03-13 10:54:14', '0', '合同催办提醒', NULL);
INSERT INTO `notify_template` VALUES (145, '协同完成提醒', 'CONTRACT_REVIEWER_SUCCESS_SMS', '1', '【系统通知】【${user}】已于【${date}】完成合同【${contractName}】的协同。', 'admin', '2024-03-13 11:09:01', 'admin', '2024-03-13 11:09:08', '0', '合同协同完成提醒草拟人', NULL);
INSERT INTO `notify_template` VALUES (202, '解锁协同权限', 'CONTRACT_REVIEWER_UN_LOCK_AUTH', '4', '【系统通知】【${user}】已于【${date}】将合同【${contractName}】解锁。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '拟稿人解锁协同人的协同权限，协同人收到通知', '/draftCoordination');
INSERT INTO `notify_template` VALUES (203, '锁定协同权限', 'CONTRACT_REVIEWER_LOCK_AUTH', '4', '【系统通知】【${user}】已于【${date}】将合同【${contractName}】锁定。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '拟稿人锁定协同人的协同权限，协同人收到通知', '/draftCoordination');
INSERT INTO `notify_template` VALUES (204, '合同审批通过', 'CONTRACT_APPROVE_PASS_EMAIL', '2', '<div>\r\n  <includetail>\r\n    <div align=\"center\">\r\n      <div\r\n        class=\"open_email\"\r\n        style=\"\r\n          margin-left: 8px;\r\n          margin-top: 8px;\r\n          margin-bottom: 8px;\r\n          margin-right: 8px;\r\n        \"\r\n      >\r\n        <div>\r\n          <br />\r\n          <span class=\"genEmailContent\">\r\n            <div\r\n              id=\"cTMail-Wrap\"\r\n              style=\"\r\n                word-break: break-all;\r\n                box-sizing: border-box;\r\n                text-align: center;\r\n                min-width: 320px;\r\n                max-width: 660px;\r\n                border: 1px solid #f6f6f6;\r\n                background-color: #f7f8fa;\r\n                margin: auto;\r\n                padding: 20px 0 30px;\r\n                font-family: \'helvetica neue\', PingFangSC-Light, arial,\r\n                  \'hiragino sans gb\', \'microsoft yahei ui\', \'microsoft yahei\',\r\n                  simsun, sans-serif;\r\n              \"\r\n            >\r\n              <div class=\"main-content\" style=\"\">\r\n                <table\r\n                  style=\"\r\n                    width: 100%;\r\n                    font-weight: 300;\r\n                    margin-bottom: 10px;\r\n                    border-collapse: collapse;\r\n                  \"\r\n                >\r\n                  <tbody>\r\n                    <tr style=\"font-weight: 300\">\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                      <td style=\"max-width: 600px\">\r\n                        <p\r\n                          style=\"\r\n                            height: 2px;\r\n                            background-color: #00a4ff;\r\n                            border: 0;\r\n                            font-size: 0;\r\n                            padding: 0;\r\n                            width: 100%;\r\n                            margin-top: 20px;\r\n                          \"\r\n                        ></p>\r\n\r\n                        <div\r\n                          id=\"cTMail-inner\"\r\n                          style=\"\r\n                            background-color: #fff;\r\n                            padding: 23px 0 20px;\r\n                            box-shadow: 0px 1px 1px 0px rgba(122, 55, 55, 0.2);\r\n                            text-align: left;\r\n                          \"\r\n                        >\r\n                          <table\r\n                            style=\"\r\n                              width: 100%;\r\n                              font-weight: 300;\r\n                              margin-bottom: 10px;\r\n                              border-collapse: collapse;\r\n                              text-align: left;\r\n                            \"\r\n                          >\r\n                            <tbody>\r\n                              <tr style=\"font-weight: 300\">\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n\r\n                                <td style=\"max-width: 480px; text-align: left\">\r\n                                  <h1\r\n                                    id=\"cTMail-title\"\r\n                                    style=\"\r\n                                      font-size: 20px;\r\n                                      line-height: 36px;\r\n                                      margin: 0px 0px 22px;\r\n                                    \"\r\n                                  >\r\n                                    合同系统消息提醒\r\n                                  </h1>\r\n\r\n                                  【系统通知】合同【${contractName}】编号【${contractCode}】已于【${date}】结束审批流程，审批结果为【审批通过】。\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      font-size: 14px;\r\n                                      color: rgb(51, 51, 51);\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      word-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <a\r\n                                      id=\"cTMail-btn\"\r\n                                      href=\"${url}\"\r\n                                      title=\"\"\r\n                                      style=\"\r\n                                        font-size: 16px;\r\n                                        line-height: 45px;\r\n                                        display: block;\r\n                                        background-color: rgb(0, 164, 255);\r\n                                        color: rgb(255, 255, 255);\r\n                                        text-align: center;\r\n                                        text-decoration: none;\r\n                                        margin-top: 20px;\r\n                                        border-radius: 3px;\r\n                                      \"\r\n                                    >\r\n                                      点击此处访问系统\r\n                                    </a>\r\n                                  </p>\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      overflow-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <span\r\n                                      style=\"\r\n                                        color: rgb(51, 51, 51);\r\n                                        font-size: 14px;\r\n                                      \"\r\n                                    >\r\n                                      <br />\r\n                                      无法正常显示？请复制以下链接至浏览器打开：\r\n                                      <br />\r\n                                      <a\r\n                                        href=\"\"\r\n                                        title=\"\"\r\n                                        style=\"\r\n                                          color: rgb(0, 164, 255);\r\n                                          text-decoration: none;\r\n                                          word-break: break-all;\r\n                                          overflow-wrap: normal;\r\n                                          font-size: 14px;\r\n                                        \"\r\n                                      >\r\n                                        ${url}\r\n                                      </a>\r\n                                    </span>\r\n                                  </p>\r\n                                </td>\r\n\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n                              </tr>\r\n                            </tbody>\r\n                          </table>\r\n                        </div>\r\n                      </td>\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                    </tr>\r\n                  </tbody>\r\n                </table>\r\n              </div>\r\n            </div>\r\n          </span>\r\n        </div>\r\n      </div>\r\n    </div>\r\n  </includetail>\r\n</div>\r\n', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '针对审批通过的合同，拟稿人收到通知', NULL);
INSERT INTO `notify_template` VALUES (205, '合同审批不通过', 'CONTRACT_APPROVE_NO_PASS_EMAIL', '2', '<div>\r\n  <includetail>\r\n    <div align=\"center\">\r\n      <div\r\n        class=\"open_email\"\r\n        style=\"\r\n          margin-left: 8px;\r\n          margin-top: 8px;\r\n          margin-bottom: 8px;\r\n          margin-right: 8px;\r\n        \"\r\n      >\r\n        <div>\r\n          <br />\r\n          <span class=\"genEmailContent\">\r\n            <div\r\n              id=\"cTMail-Wrap\"\r\n              style=\"\r\n                word-break: break-all;\r\n                box-sizing: border-box;\r\n                text-align: center;\r\n                min-width: 320px;\r\n                max-width: 660px;\r\n                border: 1px solid #f6f6f6;\r\n                background-color: #f7f8fa;\r\n                margin: auto;\r\n                padding: 20px 0 30px;\r\n                font-family: \'helvetica neue\', PingFangSC-Light, arial,\r\n                  \'hiragino sans gb\', \'microsoft yahei ui\', \'microsoft yahei\',\r\n                  simsun, sans-serif;\r\n              \"\r\n            >\r\n              <div class=\"main-content\" style=\"\">\r\n                <table\r\n                  style=\"\r\n                    width: 100%;\r\n                    font-weight: 300;\r\n                    margin-bottom: 10px;\r\n                    border-collapse: collapse;\r\n                  \"\r\n                >\r\n                  <tbody>\r\n                    <tr style=\"font-weight: 300\">\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                      <td style=\"max-width: 600px\">\r\n                        <p\r\n                          style=\"\r\n                            height: 2px;\r\n                            background-color: #00a4ff;\r\n                            border: 0;\r\n                            font-size: 0;\r\n                            padding: 0;\r\n                            width: 100%;\r\n                            margin-top: 20px;\r\n                          \"\r\n                        ></p>\r\n\r\n                        <div\r\n                          id=\"cTMail-inner\"\r\n                          style=\"\r\n                            background-color: #fff;\r\n                            padding: 23px 0 20px;\r\n                            box-shadow: 0px 1px 1px 0px rgba(122, 55, 55, 0.2);\r\n                            text-align: left;\r\n                          \"\r\n                        >\r\n                          <table\r\n                            style=\"\r\n                              width: 100%;\r\n                              font-weight: 300;\r\n                              margin-bottom: 10px;\r\n                              border-collapse: collapse;\r\n                              text-align: left;\r\n                            \"\r\n                          >\r\n                            <tbody>\r\n                              <tr style=\"font-weight: 300\">\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n\r\n                                <td style=\"max-width: 480px; text-align: left\">\r\n                                  <h1\r\n                                    id=\"cTMail-title\"\r\n                                    style=\"\r\n                                      font-size: 20px;\r\n                                      line-height: 36px;\r\n                                      margin: 0px 0px 22px;\r\n                                    \"\r\n                                  >\r\n                                    合同系统消息提醒\r\n                                  </h1>\r\n\r\n                                  【系统通知】合同【${contractName}】编号【${contractCode}】已于【${date}】结束审批流程，审批结果为【审批不通过】。\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      font-size: 14px;\r\n                                      color: rgb(51, 51, 51);\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      word-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <a\r\n                                      id=\"cTMail-btn\"\r\n                                      href=\"${url}\"\r\n                                      title=\"\"\r\n                                      style=\"\r\n                                        font-size: 16px;\r\n                                        line-height: 45px;\r\n                                        display: block;\r\n                                        background-color: rgb(0, 164, 255);\r\n                                        color: rgb(255, 255, 255);\r\n                                        text-align: center;\r\n                                        text-decoration: none;\r\n                                        margin-top: 20px;\r\n                                        border-radius: 3px;\r\n                                      \"\r\n                                    >\r\n                                      点击此处访问系统\r\n                                    </a>\r\n                                  </p>\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      overflow-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <span\r\n                                      style=\"\r\n                                        color: rgb(51, 51, 51);\r\n                                        font-size: 14px;\r\n                                      \"\r\n                                    >\r\n                                      <br />\r\n                                      无法正常显示？请复制以下链接至浏览器打开：\r\n                                      <br />\r\n                                      <a\r\n                                        href=\"\"\r\n                                        title=\"\"\r\n                                        style=\"\r\n                                          color: rgb(0, 164, 255);\r\n                                          text-decoration: none;\r\n                                          word-break: break-all;\r\n                                          overflow-wrap: normal;\r\n                                          font-size: 14px;\r\n                                        \"\r\n                                      >\r\n                                        ${url}\r\n                                      </a>\r\n                                    </span>\r\n                                  </p>\r\n                                </td>\r\n\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n                              </tr>\r\n                            </tbody>\r\n                          </table>\r\n                        </div>\r\n                      </td>\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                    </tr>\r\n                  </tbody>\r\n                </table>\r\n              </div>\r\n            </div>\r\n          </span>\r\n        </div>\r\n      </div>\r\n    </div>\r\n  </includetail>\r\n</div>\r\n', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '针对审批不通过的合同，拟稿人收到通知', NULL);
INSERT INTO `notify_template` VALUES (206, '合同借阅审批通过', 'BORROW_PASS_EMAIL', '2', '<div>\r\n  <includetail>\r\n    <div align=\"center\">\r\n      <div\r\n        class=\"open_email\"\r\n        style=\"\r\n          margin-left: 8px;\r\n          margin-top: 8px;\r\n          margin-bottom: 8px;\r\n          margin-right: 8px;\r\n        \"\r\n      >\r\n        <div>\r\n          <br />\r\n          <span class=\"genEmailContent\">\r\n            <div\r\n              id=\"cTMail-Wrap\"\r\n              style=\"\r\n                word-break: break-all;\r\n                box-sizing: border-box;\r\n                text-align: center;\r\n                min-width: 320px;\r\n                max-width: 660px;\r\n                border: 1px solid #f6f6f6;\r\n                background-color: #f7f8fa;\r\n                margin: auto;\r\n                padding: 20px 0 30px;\r\n                font-family: \'helvetica neue\', PingFangSC-Light, arial,\r\n                  \'hiragino sans gb\', \'microsoft yahei ui\', \'microsoft yahei\',\r\n                  simsun, sans-serif;\r\n              \"\r\n            >\r\n              <div class=\"main-content\" style=\"\">\r\n                <table\r\n                  style=\"\r\n                    width: 100%;\r\n                    font-weight: 300;\r\n                    margin-bottom: 10px;\r\n                    border-collapse: collapse;\r\n                  \"\r\n                >\r\n                  <tbody>\r\n                    <tr style=\"font-weight: 300\">\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                      <td style=\"max-width: 600px\">\r\n                        <p\r\n                          style=\"\r\n                            height: 2px;\r\n                            background-color: #00a4ff;\r\n                            border: 0;\r\n                            font-size: 0;\r\n                            padding: 0;\r\n                            width: 100%;\r\n                            margin-top: 20px;\r\n                          \"\r\n                        ></p>\r\n\r\n                        <div\r\n                          id=\"cTMail-inner\"\r\n                          style=\"\r\n                            background-color: #fff;\r\n                            padding: 23px 0 20px;\r\n                            box-shadow: 0px 1px 1px 0px rgba(122, 55, 55, 0.2);\r\n                            text-align: left;\r\n                          \"\r\n                        >\r\n                          <table\r\n                            style=\"\r\n                              width: 100%;\r\n                              font-weight: 300;\r\n                              margin-bottom: 10px;\r\n                              border-collapse: collapse;\r\n                              text-align: left;\r\n                            \"\r\n                          >\r\n                            <tbody>\r\n                              <tr style=\"font-weight: 300\">\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n\r\n                                <td style=\"max-width: 480px; text-align: left\">\r\n                                  <h1\r\n                                    id=\"cTMail-title\"\r\n                                    style=\"\r\n                                      font-size: 20px;\r\n                                      line-height: 36px;\r\n                                      margin: 0px 0px 22px;\r\n                                    \"\r\n                                  >\r\n                                    合同系统消息提醒\r\n                                  </h1>\r\n\r\n                                  【系统通知】您借阅合同【${contractName}】编号【${contractCode}】的申请，在【${date}】结束审批流程，审批结果为【审批通过】。\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      font-size: 14px;\r\n                                      color: rgb(51, 51, 51);\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      word-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <a\r\n                                      id=\"cTMail-btn\"\r\n                                      href=\"${url}\"\r\n                                      title=\"\"\r\n                                      style=\"\r\n                                        font-size: 16px;\r\n                                        line-height: 45px;\r\n                                        display: block;\r\n                                        background-color: rgb(0, 164, 255);\r\n                                        color: rgb(255, 255, 255);\r\n                                        text-align: center;\r\n                                        text-decoration: none;\r\n                                        margin-top: 20px;\r\n                                        border-radius: 3px;\r\n                                      \"\r\n                                    >\r\n                                      点击此处访问系统\r\n                                    </a>\r\n                                  </p>\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      overflow-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <span\r\n                                      style=\"\r\n                                        color: rgb(51, 51, 51);\r\n                                        font-size: 14px;\r\n                                      \"\r\n                                    >\r\n                                      <br />\r\n                                      无法正常显示？请复制以下链接至浏览器打开：\r\n                                      <br />\r\n                                      <a\r\n                                        href=\"\"\r\n                                        title=\"\"\r\n                                        style=\"\r\n                                          color: rgb(0, 164, 255);\r\n                                          text-decoration: none;\r\n                                          word-break: break-all;\r\n                                          overflow-wrap: normal;\r\n                                          font-size: 14px;\r\n                                        \"\r\n                                      >\r\n                                        ${url}\r\n                                      </a>\r\n                                    </span>\r\n                                  </p>\r\n                                </td>\r\n\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n                              </tr>\r\n                            </tbody>\r\n                          </table>\r\n                        </div>\r\n                      </td>\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                    </tr>\r\n                  </tbody>\r\n                </table>\r\n              </div>\r\n            </div>\r\n          </span>\r\n        </div>\r\n      </div>\r\n    </div>\r\n  </includetail>\r\n</div>\r\n', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '针对审批不通过的合同，拟稿人收到通知', NULL);
INSERT INTO `notify_template` VALUES (208, '变更单审批通过', 'CONTRACT_CHANGE_APPROVE_PASS_EMAIL', '2', '<div>\r\n  <includetail>\r\n    <div align=\"center\">\r\n      <div\r\n        class=\"open_email\"\r\n        style=\"\r\n          margin-left: 8px;\r\n          margin-top: 8px;\r\n          margin-bottom: 8px;\r\n          margin-right: 8px;\r\n        \"\r\n      >\r\n        <div>\r\n          <br />\r\n          <span class=\"genEmailContent\">\r\n            <div\r\n              id=\"cTMail-Wrap\"\r\n              style=\"\r\n                word-break: break-all;\r\n                box-sizing: border-box;\r\n                text-align: center;\r\n                min-width: 320px;\r\n                max-width: 660px;\r\n                border: 1px solid #f6f6f6;\r\n                background-color: #f7f8fa;\r\n                margin: auto;\r\n                padding: 20px 0 30px;\r\n                font-family: \'helvetica neue\', PingFangSC-Light, arial,\r\n                  \'hiragino sans gb\', \'microsoft yahei ui\', \'microsoft yahei\',\r\n                  simsun, sans-serif;\r\n              \"\r\n            >\r\n              <div class=\"main-content\" style=\"\">\r\n                <table\r\n                  style=\"\r\n                    width: 100%;\r\n                    font-weight: 300;\r\n                    margin-bottom: 10px;\r\n                    border-collapse: collapse;\r\n                  \"\r\n                >\r\n                  <tbody>\r\n                    <tr style=\"font-weight: 300\">\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                      <td style=\"max-width: 600px\">\r\n                        <p\r\n                          style=\"\r\n                            height: 2px;\r\n                            background-color: #00a4ff;\r\n                            border: 0;\r\n                            font-size: 0;\r\n                            padding: 0;\r\n                            width: 100%;\r\n                            margin-top: 20px;\r\n                          \"\r\n                        ></p>\r\n\r\n                        <div\r\n                          id=\"cTMail-inner\"\r\n                          style=\"\r\n                            background-color: #fff;\r\n                            padding: 23px 0 20px;\r\n                            box-shadow: 0px 1px 1px 0px rgba(122, 55, 55, 0.2);\r\n                            text-align: left;\r\n                          \"\r\n                        >\r\n                          <table\r\n                            style=\"\r\n                              width: 100%;\r\n                              font-weight: 300;\r\n                              margin-bottom: 10px;\r\n                              border-collapse: collapse;\r\n                              text-align: left;\r\n                            \"\r\n                          >\r\n                            <tbody>\r\n                              <tr style=\"font-weight: 300\">\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n\r\n                                <td style=\"max-width: 480px; text-align: left\">\r\n                                  <h1\r\n                                    id=\"cTMail-title\"\r\n                                    style=\"\r\n                                      font-size: 20px;\r\n                                      line-height: 36px;\r\n                                      margin: 0px 0px 22px;\r\n                                    \"\r\n                                  >\r\n                                    合同系统消息提醒\r\n                                  </h1>\r\n\r\n                                  【系统通知】合同【${contractName}】编号【${contractCode}】的变更流程已于【${date}】结束审批流程，审批结果为【审批通过】。\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      font-size: 14px;\r\n                                      color: rgb(51, 51, 51);\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      word-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <a\r\n                                      id=\"cTMail-btn\"\r\n                                      href=\"${url}\"\r\n                                      title=\"\"\r\n                                      style=\"\r\n                                        font-size: 16px;\r\n                                        line-height: 45px;\r\n                                        display: block;\r\n                                        background-color: rgb(0, 164, 255);\r\n                                        color: rgb(255, 255, 255);\r\n                                        text-align: center;\r\n                                        text-decoration: none;\r\n                                        margin-top: 20px;\r\n                                        border-radius: 3px;\r\n                                      \"\r\n                                    >\r\n                                      点击此处访问系统\r\n                                    </a>\r\n                                  </p>\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      overflow-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <span\r\n                                      style=\"\r\n                                        color: rgb(51, 51, 51);\r\n                                        font-size: 14px;\r\n                                      \"\r\n                                    >\r\n                                      <br />\r\n                                      无法正常显示？请复制以下链接至浏览器打开：\r\n                                      <br />\r\n                                      <a\r\n                                        href=\"\"\r\n                                        title=\"\"\r\n                                        style=\"\r\n                                          color: rgb(0, 164, 255);\r\n                                          text-decoration: none;\r\n                                          word-break: break-all;\r\n                                          overflow-wrap: normal;\r\n                                          font-size: 14px;\r\n                                        \"\r\n                                      >\r\n                                        ${url}\r\n                                      </a>\r\n                                    </span>\r\n                                  </p>\r\n                                </td>\r\n\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n                              </tr>\r\n                            </tbody>\r\n                          </table>\r\n                        </div>\r\n                      </td>\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                    </tr>\r\n                  </tbody>\r\n                </table>\r\n              </div>\r\n            </div>\r\n          </span>\r\n        </div>\r\n      </div>\r\n    </div>\r\n  </includetail>\r\n</div>\r\n', 'admin', '2022-07-07 19:54:34', '', '2023-07-05 10:56:54', '0', '变更单复核通过，合同负责人收到通知', NULL);
INSERT INTO `notify_template` VALUES (209, '变更单审批不通过', 'CONTRACT_CHANGE_APPROVE_NO_PASS_EMAIL', '2', '<div>\r\n  <includetail>\r\n    <div align=\"center\">\r\n      <div\r\n        class=\"open_email\"\r\n        style=\"\r\n          margin-left: 8px;\r\n          margin-top: 8px;\r\n          margin-bottom: 8px;\r\n          margin-right: 8px;\r\n        \"\r\n      >\r\n        <div>\r\n          <br />\r\n          <span class=\"genEmailContent\">\r\n            <div\r\n              id=\"cTMail-Wrap\"\r\n              style=\"\r\n                word-break: break-all;\r\n                box-sizing: border-box;\r\n                text-align: center;\r\n                min-width: 320px;\r\n                max-width: 660px;\r\n                border: 1px solid #f6f6f6;\r\n                background-color: #f7f8fa;\r\n                margin: auto;\r\n                padding: 20px 0 30px;\r\n                font-family: \'helvetica neue\', PingFangSC-Light, arial,\r\n                  \'hiragino sans gb\', \'microsoft yahei ui\', \'microsoft yahei\',\r\n                  simsun, sans-serif;\r\n              \"\r\n            >\r\n              <div class=\"main-content\" style=\"\">\r\n                <table\r\n                  style=\"\r\n                    width: 100%;\r\n                    font-weight: 300;\r\n                    margin-bottom: 10px;\r\n                    border-collapse: collapse;\r\n                  \"\r\n                >\r\n                  <tbody>\r\n                    <tr style=\"font-weight: 300\">\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                      <td style=\"max-width: 600px\">\r\n                        <p\r\n                          style=\"\r\n                            height: 2px;\r\n                            background-color: #00a4ff;\r\n                            border: 0;\r\n                            font-size: 0;\r\n                            padding: 0;\r\n                            width: 100%;\r\n                            margin-top: 20px;\r\n                          \"\r\n                        ></p>\r\n\r\n                        <div\r\n                          id=\"cTMail-inner\"\r\n                          style=\"\r\n                            background-color: #fff;\r\n                            padding: 23px 0 20px;\r\n                            box-shadow: 0px 1px 1px 0px rgba(122, 55, 55, 0.2);\r\n                            text-align: left;\r\n                          \"\r\n                        >\r\n                          <table\r\n                            style=\"\r\n                              width: 100%;\r\n                              font-weight: 300;\r\n                              margin-bottom: 10px;\r\n                              border-collapse: collapse;\r\n                              text-align: left;\r\n                            \"\r\n                          >\r\n                            <tbody>\r\n                              <tr style=\"font-weight: 300\">\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n\r\n                                <td style=\"max-width: 480px; text-align: left\">\r\n                                  <h1\r\n                                    id=\"cTMail-title\"\r\n                                    style=\"\r\n                                      font-size: 20px;\r\n                                      line-height: 36px;\r\n                                      margin: 0px 0px 22px;\r\n                                    \"\r\n                                  >\r\n                                    合同系统消息提醒\r\n                                  </h1>\r\n\r\n                                  【系统通知】合同【${contractName}】编号【${contractCode}】的变更流程已于【${date}】结束审批流程，审批结果为【审批不通过】。\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      font-size: 14px;\r\n                                      color: rgb(51, 51, 51);\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      word-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <a\r\n                                      id=\"cTMail-btn\"\r\n                                      href=\"${url}\"\r\n                                      title=\"\"\r\n                                      style=\"\r\n                                        font-size: 16px;\r\n                                        line-height: 45px;\r\n                                        display: block;\r\n                                        background-color: rgb(0, 164, 255);\r\n                                        color: rgb(255, 255, 255);\r\n                                        text-align: center;\r\n                                        text-decoration: none;\r\n                                        margin-top: 20px;\r\n                                        border-radius: 3px;\r\n                                      \"\r\n                                    >\r\n                                      点击此处访问系统\r\n                                    </a>\r\n                                  </p>\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      overflow-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <span\r\n                                      style=\"\r\n                                        color: rgb(51, 51, 51);\r\n                                        font-size: 14px;\r\n                                      \"\r\n                                    >\r\n                                      <br />\r\n                                      无法正常显示？请复制以下链接至浏览器打开：\r\n                                      <br />\r\n                                      <a\r\n                                        href=\"\"\r\n                                        title=\"\"\r\n                                        style=\"\r\n                                          color: rgb(0, 164, 255);\r\n                                          text-decoration: none;\r\n                                          word-break: break-all;\r\n                                          overflow-wrap: normal;\r\n                                          font-size: 14px;\r\n                                        \"\r\n                                      >\r\n                                        ${url}\r\n                                      </a>\r\n                                    </span>\r\n                                  </p>\r\n                                </td>\r\n\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n                              </tr>\r\n                            </tbody>\r\n                          </table>\r\n                        </div>\r\n                      </td>\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                    </tr>\r\n                  </tbody>\r\n                </table>\r\n              </div>\r\n            </div>\r\n          </span>\r\n        </div>\r\n      </div>\r\n    </div>\r\n  </includetail>\r\n</div>\r\n', 'admin', '2023-07-05 10:58:36', NULL, '2023-07-05 10:58:41', '0', '变更单复核不通过，申请人收到通知', NULL);
INSERT INTO `notify_template` VALUES (210, '合同借阅审批不通过', 'BORROW_NO_PASS_EMAIL', '2', '<div>\r\n  <includetail>\r\n    <div align=\"center\">\r\n      <div\r\n        class=\"open_email\"\r\n        style=\"\r\n          margin-left: 8px;\r\n          margin-top: 8px;\r\n          margin-bottom: 8px;\r\n          margin-right: 8px;\r\n        \"\r\n      >\r\n        <div>\r\n          <br />\r\n          <span class=\"genEmailContent\">\r\n            <div\r\n              id=\"cTMail-Wrap\"\r\n              style=\"\r\n                word-break: break-all;\r\n                box-sizing: border-box;\r\n                text-align: center;\r\n                min-width: 320px;\r\n                max-width: 660px;\r\n                border: 1px solid #f6f6f6;\r\n                background-color: #f7f8fa;\r\n                margin: auto;\r\n                padding: 20px 0 30px;\r\n                font-family: \'helvetica neue\', PingFangSC-Light, arial,\r\n                  \'hiragino sans gb\', \'microsoft yahei ui\', \'microsoft yahei\',\r\n                  simsun, sans-serif;\r\n              \"\r\n            >\r\n              <div class=\"main-content\" style=\"\">\r\n                <table\r\n                  style=\"\r\n                    width: 100%;\r\n                    font-weight: 300;\r\n                    margin-bottom: 10px;\r\n                    border-collapse: collapse;\r\n                  \"\r\n                >\r\n                  <tbody>\r\n                    <tr style=\"font-weight: 300\">\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                      <td style=\"max-width: 600px\">\r\n                        <p\r\n                          style=\"\r\n                            height: 2px;\r\n                            background-color: #00a4ff;\r\n                            border: 0;\r\n                            font-size: 0;\r\n                            padding: 0;\r\n                            width: 100%;\r\n                            margin-top: 20px;\r\n                          \"\r\n                        ></p>\r\n\r\n                        <div\r\n                          id=\"cTMail-inner\"\r\n                          style=\"\r\n                            background-color: #fff;\r\n                            padding: 23px 0 20px;\r\n                            box-shadow: 0px 1px 1px 0px rgba(122, 55, 55, 0.2);\r\n                            text-align: left;\r\n                          \"\r\n                        >\r\n                          <table\r\n                            style=\"\r\n                              width: 100%;\r\n                              font-weight: 300;\r\n                              margin-bottom: 10px;\r\n                              border-collapse: collapse;\r\n                              text-align: left;\r\n                            \"\r\n                          >\r\n                            <tbody>\r\n                              <tr style=\"font-weight: 300\">\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n\r\n                                <td style=\"max-width: 480px; text-align: left\">\r\n                                  <h1\r\n                                    id=\"cTMail-title\"\r\n                                    style=\"\r\n                                      font-size: 20px;\r\n                                      line-height: 36px;\r\n                                      margin: 0px 0px 22px;\r\n                                    \"\r\n                                  >\r\n                                    合同系统消息提醒\r\n                                  </h1>\r\n\r\n                                  【系统通知】您借阅合同【${contractName}】编号【${contractCode}】的申请，在【${date}】结束审批流程，审批结果为【审批不通过】。\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      font-size: 14px;\r\n                                      color: rgb(51, 51, 51);\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      word-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <a\r\n                                      id=\"cTMail-btn\"\r\n                                      href=\"${url}\"\r\n                                      title=\"\"\r\n                                      style=\"\r\n                                        font-size: 16px;\r\n                                        line-height: 45px;\r\n                                        display: block;\r\n                                        background-color: rgb(0, 164, 255);\r\n                                        color: rgb(255, 255, 255);\r\n                                        text-align: center;\r\n                                        text-decoration: none;\r\n                                        margin-top: 20px;\r\n                                        border-radius: 3px;\r\n                                      \"\r\n                                    >\r\n                                      点击此处访问系统\r\n                                    </a>\r\n                                  </p>\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      overflow-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <span\r\n                                      style=\"\r\n                                        color: rgb(51, 51, 51);\r\n                                        font-size: 14px;\r\n                                      \"\r\n                                    >\r\n                                      <br />\r\n                                      无法正常显示？请复制以下链接至浏览器打开：\r\n                                      <br />\r\n                                      <a\r\n                                        href=\"\"\r\n                                        title=\"\"\r\n                                        style=\"\r\n                                          color: rgb(0, 164, 255);\r\n                                          text-decoration: none;\r\n                                          word-break: break-all;\r\n                                          overflow-wrap: normal;\r\n                                          font-size: 14px;\r\n                                        \"\r\n                                      >\r\n                                        ${url}\r\n                                      </a>\r\n                                    </span>\r\n                                  </p>\r\n                                </td>\r\n\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n                              </tr>\r\n                            </tbody>\r\n                          </table>\r\n                        </div>\r\n                      </td>\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                    </tr>\r\n                  </tbody>\r\n                </table>\r\n              </div>\r\n            </div>\r\n          </span>\r\n        </div>\r\n      </div>\r\n    </div>\r\n  </includetail>\r\n</div>\r\n', 'admin', '2023-07-07 10:02:34', NULL, '2023-07-07 10:02:39', '0', '通知借阅人', NULL);
INSERT INTO `notify_template` VALUES (211, '账号注册成功', 'USER_ADD', '2', '<div>\r\n  <includetail>\r\n    <div align=\"center\">\r\n      <div\r\n        class=\"open_email\"\r\n        style=\"\r\n          margin-left: 8px;\r\n          margin-top: 8px;\r\n          margin-bottom: 8px;\r\n          margin-right: 8px;\r\n        \"\r\n      >\r\n        <div>\r\n          <br />\r\n          <span class=\"genEmailContent\">\r\n            <div\r\n              id=\"cTMail-Wrap\"\r\n              style=\"\r\n                word-break: break-all;\r\n                box-sizing: border-box;\r\n                text-align: center;\r\n                min-width: 320px;\r\n                max-width: 660px;\r\n                border: 1px solid #f6f6f6;\r\n                background-color: #f7f8fa;\r\n                margin: auto;\r\n                padding: 20px 0 30px;\r\n                font-family: \'helvetica neue\', PingFangSC-Light, arial,\r\n                  \'hiragino sans gb\', \'microsoft yahei ui\', \'microsoft yahei\',\r\n                  simsun, sans-serif;\r\n              \"\r\n            >\r\n              <div class=\"main-content\" style=\"\">\r\n                <table\r\n                  style=\"\r\n                    width: 100%;\r\n                    font-weight: 300;\r\n                    margin-bottom: 10px;\r\n                    border-collapse: collapse;\r\n                  \"\r\n                >\r\n                  <tbody>\r\n                    <tr style=\"font-weight: 300\">\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                      <td style=\"max-width: 600px\">\r\n                        <p\r\n                          style=\"\r\n                            height: 2px;\r\n                            background-color: #00a4ff;\r\n                            border: 0;\r\n                            font-size: 0;\r\n                            padding: 0;\r\n                            width: 100%;\r\n                            margin-top: 20px;\r\n                          \"\r\n                        ></p>\r\n\r\n                        <div\r\n                          id=\"cTMail-inner\"\r\n                          style=\"\r\n                            background-color: #fff;\r\n                            padding: 23px 0 20px;\r\n                            box-shadow: 0px 1px 1px 0px rgba(122, 55, 55, 0.2);\r\n                            text-align: left;\r\n                          \"\r\n                        >\r\n                          <table\r\n                            style=\"\r\n                              width: 100%;\r\n                              font-weight: 300;\r\n                              margin-bottom: 10px;\r\n                              border-collapse: collapse;\r\n                              text-align: left;\r\n                            \"\r\n                          >\r\n                            <tbody>\r\n                              <tr style=\"font-weight: 300\">\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n\r\n                                <td style=\"max-width: 480px; text-align: left\">\r\n                                  <h1\r\n                                    id=\"cTMail-title\"\r\n                                    style=\"\r\n                                      font-size: 20px;\r\n                                      line-height: 36px;\r\n                                      margin: 0px 0px 22px;\r\n                                    \"\r\n                                  >\r\n                                    欢迎注册【${systemName}】\r\n                                  </h1>\r\n\r\n                                  <p\r\n                                    id=\"cTMail-userName\"\r\n                                    style=\"\r\n                                      font-size: 14px;\r\n                                      color: #333;\r\n                                      line-height: 24px;\r\n                                      margin: 0;\r\n                                    \"\r\n                                  >\r\n                                    尊敬的用户，您好！\r\n                                  </p>\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      overflow-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <span\r\n                                      style=\"\r\n                                        color: rgb(51, 51, 51);\r\n                                        font-size: 14px;\r\n                                      \"\r\n                                    >\r\n                                      您在账号已经注册成功，系统已为您生成了随机密码。\r\n                                      请登录系统，在系统右上角操作【个人中心】->【修改密码】处修改您的密码。\r\n                                    </span>\r\n                                  </p>\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      overflow-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <span\r\n                                      style=\"\r\n                                        color: rgb(51, 51, 51);\r\n                                        font-size: 14px;\r\n                                      \"\r\n                                      >账号:\r\n                                      <span style=\"font-weight: bold\"\r\n                                        >${userName}</span\r\n                                      >\r\n                                    </span>\r\n                                  </p>\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      overflow-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <span\r\n                                      style=\"\r\n                                        color: rgb(51, 51, 51);\r\n                                        font-size: 14px;\r\n                                      \"\r\n                                      >密码:\r\n                                      <span style=\"font-weight: bold\"\r\n                                        >${password}</span\r\n                                      >\r\n                                    </span>\r\n                                  </p>\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      font-size: 14px;\r\n                                      color: rgb(51, 51, 51);\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      word-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <a\r\n                                      id=\"cTMail-btn\"\r\n                                      href=\"${url}\"\r\n                                      title=\"\"\r\n                                      style=\"\r\n                                        font-size: 16px;\r\n                                        line-height: 45px;\r\n                                        display: block;\r\n                                        background-color: rgb(0, 164, 255);\r\n                                        color: rgb(255, 255, 255);\r\n                                        text-align: center;\r\n                                        text-decoration: none;\r\n                                        margin-top: 20px;\r\n                                        border-radius: 3px;\r\n                                      \"\r\n                                    >\r\n                                      点击此处访问系统\r\n                                    </a>\r\n                                  </p>\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      overflow-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <span\r\n                                      style=\"\r\n                                        color: rgb(51, 51, 51);\r\n                                        font-size: 14px;\r\n                                      \"\r\n                                    >\r\n                                      <br />\r\n                                      无法正常显示？请复制以下链接至浏览器打开：\r\n                                      <br />\r\n                                      <a\r\n                                        href=\"\"\r\n                                        title=\"\"\r\n                                        style=\"\r\n                                          color: rgb(0, 164, 255);\r\n                                          text-decoration: none;\r\n                                          word-break: break-all;\r\n                                          overflow-wrap: normal;\r\n                                          font-size: 14px;\r\n                                        \"\r\n                                      >\r\n                                        ${url}\r\n                                      </a>\r\n                                    </span>\r\n                                  </p>\r\n                                </td>\r\n\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n                              </tr>\r\n                            </tbody>\r\n                          </table>\r\n                        </div>\r\n                      </td>\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                    </tr>\r\n                  </tbody>\r\n                </table>\r\n              </div>\r\n            </div>\r\n          </span>\r\n        </div>\r\n      </div>\r\n    </div>\r\n  </includetail>\r\n</div>\r\n', 'admin', '2023-07-10 18:35:02', NULL, '2023-07-10 18:35:05', '0', '用户导入邮件', NULL);
INSERT INTO `notify_template` VALUES (212, '合同收回提醒', 'BACK_CONTRACT_EMAIL', '2', '<div>\r\n  <includetail>\r\n    <div align=\"center\">\r\n      <div\r\n        class=\"open_email\"\r\n        style=\"\r\n          margin-left: 8px;\r\n          margin-top: 8px;\r\n          margin-bottom: 8px;\r\n          margin-right: 8px;\r\n        \"\r\n      >\r\n        <div>\r\n          <br />\r\n          <span class=\"genEmailContent\">\r\n            <div\r\n              id=\"cTMail-Wrap\"\r\n              style=\"\r\n                word-break: break-all;\r\n                box-sizing: border-box;\r\n                text-align: center;\r\n                min-width: 320px;\r\n                max-width: 660px;\r\n                border: 1px solid #f6f6f6;\r\n                background-color: #f7f8fa;\r\n                margin: auto;\r\n                padding: 20px 0 30px;\r\n                font-family: \'helvetica neue\', PingFangSC-Light, arial,\r\n                  \'hiragino sans gb\', \'microsoft yahei ui\', \'microsoft yahei\',\r\n                  simsun, sans-serif;\r\n              \"\r\n            >\r\n              <div class=\"main-content\" style=\"\">\r\n                <table\r\n                  style=\"\r\n                    width: 100%;\r\n                    font-weight: 300;\r\n                    margin-bottom: 10px;\r\n                    border-collapse: collapse;\r\n                  \"\r\n                >\r\n                  <tbody>\r\n                    <tr style=\"font-weight: 300\">\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                      <td style=\"max-width: 600px\">\r\n                        <p\r\n                          style=\"\r\n                            height: 2px;\r\n                            background-color: #00a4ff;\r\n                            border: 0;\r\n                            font-size: 0;\r\n                            padding: 0;\r\n                            width: 100%;\r\n                            margin-top: 20px;\r\n                          \"\r\n                        ></p>\r\n\r\n                        <div\r\n                          id=\"cTMail-inner\"\r\n                          style=\"\r\n                            background-color: #fff;\r\n                            padding: 23px 0 20px;\r\n                            box-shadow: 0px 1px 1px 0px rgba(122, 55, 55, 0.2);\r\n                            text-align: left;\r\n                          \"\r\n                        >\r\n                          <table\r\n                            style=\"\r\n                              width: 100%;\r\n                              font-weight: 300;\r\n                              margin-bottom: 10px;\r\n                              border-collapse: collapse;\r\n                              text-align: left;\r\n                            \"\r\n                          >\r\n                            <tbody>\r\n                              <tr style=\"font-weight: 300\">\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n\r\n                                <td style=\"max-width: 480px; text-align: left\">\r\n                                  <h1\r\n                                    id=\"cTMail-title\"\r\n                                    style=\"\r\n                                      font-size: 20px;\r\n                                      line-height: 36px;\r\n                                      margin: 0px 0px 22px;\r\n                                    \"\r\n                                  >\r\n                                    合同系统消息提醒\r\n                                  </h1>\r\n\r\n                                  【系统通知】合同【${contractName}】盖章后一直未上传双章合同，请尽快收回合同，并提交至法务。\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      font-size: 14px;\r\n                                      color: rgb(51, 51, 51);\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      word-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <a\r\n                                      id=\"cTMail-btn\"\r\n                                      href=\"${url}\"\r\n                                      title=\"\"\r\n                                      style=\"\r\n                                        font-size: 16px;\r\n                                        line-height: 45px;\r\n                                        display: block;\r\n                                        background-color: rgb(0, 164, 255);\r\n                                        color: rgb(255, 255, 255);\r\n                                        text-align: center;\r\n                                        text-decoration: none;\r\n                                        margin-top: 20px;\r\n                                        border-radius: 3px;\r\n                                      \"\r\n                                    >\r\n                                      点击此处访问系统\r\n                                    </a>\r\n                                  </p>\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      overflow-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <span\r\n                                      style=\"\r\n                                        color: rgb(51, 51, 51);\r\n                                        font-size: 14px;\r\n                                      \"\r\n                                    >\r\n                                      <br />\r\n                                      无法正常显示？请复制以下链接至浏览器打开：\r\n                                      <br />\r\n                                      <a\r\n                                        href=\"\"\r\n                                        title=\"\"\r\n                                        style=\"\r\n                                          color: rgb(0, 164, 255);\r\n                                          text-decoration: none;\r\n                                          word-break: break-all;\r\n                                          overflow-wrap: normal;\r\n                                          font-size: 14px;\r\n                                        \"\r\n                                      >\r\n                                        ${url}\r\n                                      </a>\r\n                                    </span>\r\n                                  </p>\r\n                                </td>\r\n\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n                              </tr>\r\n                            </tbody>\r\n                          </table>\r\n                        </div>\r\n                      </td>\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                    </tr>\r\n                  </tbody>\r\n                </table>\r\n              </div>\r\n            </div>\r\n          </span>\r\n        </div>\r\n      </div>\r\n    </div>\r\n  </includetail>\r\n</div>\r\n', 'admin', '2023-07-11 10:56:57', NULL, '2023-07-11 10:57:00', '0', '盖章之后一直未提交双章合同，提醒草拟人', NULL);
INSERT INTO `notify_template` VALUES (213, '合同审批通过', 'CONTRACT_APPROVE_PASS_SMS', '1', '合同【${contractName}】已于【${date}】结束审批流程，审批结果为【审批通过】。', 'admin', '2023-11-04 15:53:33', NULL, '2023-11-04 15:53:33', '0', '', NULL);
INSERT INTO `notify_template` VALUES (214, '合同审批不通过', 'CONTRACT_APPROVE_NO_PASS_SMS', '1', '合同【${contractName}】已于【${date}】结束审批流程，审批结果为【审批不通过】。', 'admin', '2023-11-04 15:54:20', NULL, '2023-11-04 15:54:20', '0', '', NULL);
INSERT INTO `notify_template` VALUES (215, '合同到期提醒', 'CONTRACT_END_PRE_SMS', '1', '合同【${contractName}】将于【${date}】到期，请及时处理。', 'admin', '2023-11-04 15:55:37', NULL, '2023-11-04 15:55:37', '0', '合同到期前45、30、15、1天提醒', NULL);
INSERT INTO `notify_template` VALUES (216, '任务到期提醒', 'CONTRACT_JOB_EXPIRE_SMS', '1', '合同【${contractName}】的任务【${taskName}】将于【${date}】结束，如果还未处理，请及时处理！', 'admin', '2023-11-04 15:56:56', NULL, '2023-11-04 15:56:56', '0', '任务到期前n（可设置）天，每天提醒', NULL);
INSERT INTO `notify_template` VALUES (217, '借阅审核通过', 'BORROW_PASS_SMS', '1', '您借阅合同【${contractName}】的申请，在【${date}】结束审批流程，审批结果为【审批通过】。', 'admin', '2023-11-04 15:57:27', NULL, '2023-11-04 15:57:27', '0', '', NULL);
INSERT INTO `notify_template` VALUES (218, '借阅审核不通过', 'BORROW_NO_PASS_SMS', '1', '您借阅合同【${contractName}】的申请，在【${date}】结束审批流程，审批结果为【审批不通过】。', 'admin', '2023-11-04 15:59:28', NULL, '2023-11-04 15:59:28', '0', '', NULL);
INSERT INTO `notify_template` VALUES (219, '合同变更审核通过', 'CONTRACT_CHANGE_APPROVE_PASS_SMS', '1', '合同【${contractName}】的变更流程已于【${date}】结束审批流程，审批结果为【审批通过】。', 'admin', '2023-11-04 16:00:24', NULL, '2023-11-04 16:00:24', '0', '', NULL);
INSERT INTO `notify_template` VALUES (220, '合同变更审核不通过', 'CONTRACT_CHANGE_APPROVE_NO_PASS_SMS', '1', '合同【${contractName}】的变更流程已于【${date}】结束审批流程，审批结果为【审批不通过】。', 'admin', '2023-11-04 16:31:38', NULL, '2023-11-04 16:31:38', '0', '', NULL);
INSERT INTO `notify_template` VALUES (221, '审批节点到达', 'CONTRACT_BEING_APPROVE_SMS', '1', '合同【${contractName}】当前审批人为您，您可通过“审批管理”菜单进入对合同进行审批。', 'admin', '2023-11-06 14:31:24', 'admin', '2023-11-06 14:31:24', '0', '审批到达审批人节点，审批人收到短信', NULL);
INSERT INTO `notify_template` VALUES (222, '变更单审批节点到达', 'CONTRACT_CHANGE_BEING_APPROVE_SMS', '1', '合同【${contractName}】的变更单当前审批人为您，您可以通过“变更单审批”菜单进入对合同进行审批。', 'admin', '2023-11-06 14:34:25', 'admin', '2023-11-06 14:34:25', '0', '变更单审批到达审批人节点，审批人收到短信', NULL);
INSERT INTO `notify_template` VALUES (223, '合同到达用印通知', 'CONTRACT_BEING_SEAL_SMS', '1', '合同【${contractName}】当前需要用印，您可通过“用印管理”菜单进入对合同进行处理。', 'admin', '2023-11-06 14:39:04', 'admin', '2023-11-06 14:39:04', '0', '合同到达用印节点，印章管理员收到短信', NULL);
INSERT INTO `notify_template` VALUES (224, '变更单到达用印通知', 'CONTRACT_CHANGE_BEING_SEAL_SMS', '1', '合同【${contractName}】的变更需要用印，您可以通过“用印管理”菜单进入对合同进行处理。', 'admin', '2023-11-06 14:40:42', 'admin', '2023-11-06 14:40:42', '0', '变更单到达用印节点，印章管理员收到短信', NULL);
INSERT INTO `notify_template` VALUES (225, '借阅申请节点到达通知', 'BORROW_APPLY_SMS', '1', '合同【${contractName}】当前需要借阅，您可通过“借阅管理”菜单进入对流程进行处理。', 'admin', '2023-11-06 16:11:15', 'admin', '2023-11-06 16:11:15', '0', '借阅人申请借阅，借阅管理员收到通知', NULL);
INSERT INTO `notify_template` VALUES (226, '合同借阅收回', 'BORROW_BACK', '4', '【系统通知】【${user}】已于【${date}】将您借阅的合同【${contractName}】进行了收回。', 'admin', '2023-11-06 19:48:52', 'admin', '2023-11-06 19:48:52', '0', '对已经借阅的合同进行收回后，通知借阅人', '/borrow/contractList');
INSERT INTO `notify_template` VALUES (227, '合同修订通知', 'CONTRACT_SELF_EDIT', '4', '【系统通知】您发起的合同【${contractName}】进入修订环节，您可通过“合同管理--合同修订”菜单对合同进行修订。', 'admin', '2023-12-13 19:47:14', NULL, '2023-12-13 19:47:14', '0', '合同流程回到发起人处理触发', '/contract/revise');
INSERT INTO `notify_template` VALUES (228, '合同修订通知', 'CONTRACT_SELF_EDIT_SMS', '1', '您发起的合同【${contractName}】进入修订环节，您可通过“合同管理--合同修订”菜单对合同进行修订。', 'admin', '2023-12-13 19:47:14', 'admin', '2023-12-13 19:47:14', '0', '合同流程回到发起人处理触发', NULL);
INSERT INTO `notify_template` VALUES (229, '合同用印到达通知', 'CONTRACT_STAMP_AUDIT', '4', '【系统通知】合同【${contractName}】当前需要用印，您可通过“合同审批”菜单进入对合同进行审批。', 'admin', '2023-12-14 10:56:35', NULL, '2023-12-14 10:56:35', '0', '合同用印到达提醒', '/auditFlow/seal');
INSERT INTO `notify_template` VALUES (230, '合同用印到达通知', 'CONTRACT_STAMP_AUDIT_SMS', '1', '合同【${contractName}】当前需要用印，您可通过“合同审批”菜单进入对合同进行审批。', 'admin', '2023-12-14 10:56:35', 'admin', '2023-12-14 10:56:35', '0', '合同流程回到发起人处理触发', NULL);
INSERT INTO `notify_template` VALUES (231, '合同用印结果短信通知', 'CONTRACT_USE_SEAL_FINISH_SMS', '1', '【合同管理】合同【${contractName}】已完成用印，请注意查看。', 'admin', '2023-12-14 11:43:54', NULL, NULL, '0', '合同用印流程结束，拟稿人收到通知', NULL);
INSERT INTO `notify_template` VALUES (232, '任务到期邮件提醒', 'CONTRACT_JOB_EXPIRE_EMAIL', '2', '<div>\r\n  <includetail>\r\n    <div align=\"center\">\r\n      <div\r\n        class=\"open_email\"\r\n        style=\"\r\n          margin-left: 8px;\r\n          margin-top: 8px;\r\n          margin-bottom: 8px;\r\n          margin-right: 8px;\r\n        \"\r\n      >\r\n        <div>\r\n          <br />\r\n          <span class=\"genEmailContent\">\r\n            <div\r\n              id=\"cTMail-Wrap\"\r\n              style=\"\r\n                word-break: break-all;\r\n                box-sizing: border-box;\r\n                text-align: center;\r\n                min-width: 320px;\r\n                max-width: 660px;\r\n                border: 1px solid #f6f6f6;\r\n                background-color: #f7f8fa;\r\n                margin: auto;\r\n                padding: 20px 0 30px;\r\n                font-family: \'helvetica neue\', PingFangSC-Light, arial,\r\n                  \'hiragino sans gb\', \'microsoft yahei ui\', \'microsoft yahei\',\r\n                  simsun, sans-serif;\r\n              \"\r\n            >\r\n              <div class=\"main-content\" style=\"\">\r\n                <table\r\n                  style=\"\r\n                    width: 100%;\r\n                    font-weight: 300;\r\n                    margin-bottom: 10px;\r\n                    border-collapse: collapse;\r\n                  \"\r\n                >\r\n                  <tbody>\r\n                    <tr style=\"font-weight: 300\">\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                      <td style=\"max-width: 600px\">\r\n                        <p\r\n                          style=\"\r\n                            height: 2px;\r\n                            background-color: #00a4ff;\r\n                            border: 0;\r\n                            font-size: 0;\r\n                            padding: 0;\r\n                            width: 100%;\r\n                            margin-top: 20px;\r\n                          \"\r\n                        ></p>\r\n\r\n                        <div\r\n                          id=\"cTMail-inner\"\r\n                          style=\"\r\n                            background-color: #fff;\r\n                            padding: 23px 0 20px;\r\n                            box-shadow: 0px 1px 1px 0px rgba(122, 55, 55, 0.2);\r\n                            text-align: left;\r\n                          \"\r\n                        >\r\n                          <table\r\n                            style=\"\r\n                              width: 100%;\r\n                              font-weight: 300;\r\n                              margin-bottom: 10px;\r\n                              border-collapse: collapse;\r\n                              text-align: left;\r\n                            \"\r\n                          >\r\n                            <tbody>\r\n                              <tr style=\"font-weight: 300\">\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n\r\n                                <td style=\"max-width: 480px; text-align: left\">\r\n                                  <h1\r\n                                    id=\"cTMail-title\"\r\n                                    style=\"\r\n                                      font-size: 20px;\r\n                                      line-height: 36px;\r\n                                      margin: 0px 0px 22px;\r\n                                    \"\r\n                                  >\r\n                                    合同系统消息提醒\r\n                                  </h1>\r\n\r\n                                  【系统通知】合同【${contractName}】的任务【${taskName}】将于【${date}】结束，如果还未处理，请及时处理！\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      font-size: 14px;\r\n                                      color: rgb(51, 51, 51);\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      word-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <a\r\n                                      id=\"cTMail-btn\"\r\n                                      href=\"${url}\"\r\n                                      title=\"\"\r\n                                      style=\"\r\n                                        font-size: 16px;\r\n                                        line-height: 45px;\r\n                                        display: block;\r\n                                        background-color: rgb(0, 164, 255);\r\n                                        color: rgb(255, 255, 255);\r\n                                        text-align: center;\r\n                                        text-decoration: none;\r\n                                        margin-top: 20px;\r\n                                        border-radius: 3px;\r\n                                      \"\r\n                                    >\r\n                                      点击此处访问系统\r\n                                    </a>\r\n                                  </p>\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      overflow-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <span\r\n                                      style=\"\r\n                                        color: rgb(51, 51, 51);\r\n                                        font-size: 14px;\r\n                                      \"\r\n                                    >\r\n                                      <br />\r\n                                      无法正常显示？请复制以下链接至浏览器打开：\r\n                                      <br />\r\n                                      <a\r\n                                        href=\"\"\r\n                                        title=\"\"\r\n                                        style=\"\r\n                                          color: rgb(0, 164, 255);\r\n                                          text-decoration: none;\r\n                                          word-break: break-all;\r\n                                          overflow-wrap: normal;\r\n                                          font-size: 14px;\r\n                                        \"\r\n                                      >\r\n                                        ${url}\r\n                                      </a>\r\n                                    </span>\r\n                                  </p>\r\n                                </td>\r\n\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n                              </tr>\r\n                            </tbody>\r\n                          </table>\r\n                        </div>\r\n                      </td>\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                    </tr>\r\n                  </tbody>\r\n                </table>\r\n              </div>\r\n            </div>\r\n          </span>\r\n        </div>\r\n      </div>\r\n    </div>\r\n  </includetail>\r\n</div>\r\n', 'admin', '2023-07-07 10:02:34', NULL, '2023-07-07 10:02:39', '0', '通知合同草拟人和任务负责人', NULL);
INSERT INTO `notify_template` VALUES (233, '任务超期提醒通知短信', 'CONTRACT_JOB_OVERDUE_SMS', '1', '【系统通知】合同【${contractName}】的任务【${taskName}】已于【${date}】达到超时提醒预警线。', 'admin', '2022-07-07 19:54:34', NULL, NULL, '0', '当任务达到预设的超期预警线时，任务负责人和合同负责人收到通知', NULL);
INSERT INTO `notify_template` VALUES (234, '任务超期邮件提醒', 'CONTRACT_JOB_OVERDUE_EMAIL', '2', '<div>\r\n  <includetail>\r\n    <div align=\"center\">\r\n      <div\r\n        class=\"open_email\"\r\n        style=\"\r\n          margin-left: 8px;\r\n          margin-top: 8px;\r\n          margin-bottom: 8px;\r\n          margin-right: 8px;\r\n        \"\r\n      >\r\n        <div>\r\n          <br />\r\n          <span class=\"genEmailContent\">\r\n            <div\r\n              id=\"cTMail-Wrap\"\r\n              style=\"\r\n                word-break: break-all;\r\n                box-sizing: border-box;\r\n                text-align: center;\r\n                min-width: 320px;\r\n                max-width: 660px;\r\n                border: 1px solid #f6f6f6;\r\n                background-color: #f7f8fa;\r\n                margin: auto;\r\n                padding: 20px 0 30px;\r\n                font-family: \'helvetica neue\', PingFangSC-Light, arial,\r\n                  \'hiragino sans gb\', \'microsoft yahei ui\', \'microsoft yahei\',\r\n                  simsun, sans-serif;\r\n              \"\r\n            >\r\n              <div class=\"main-content\" style=\"\">\r\n                <table\r\n                  style=\"\r\n                    width: 100%;\r\n                    font-weight: 300;\r\n                    margin-bottom: 10px;\r\n                    border-collapse: collapse;\r\n                  \"\r\n                >\r\n                  <tbody>\r\n                    <tr style=\"font-weight: 300\">\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                      <td style=\"max-width: 600px\">\r\n                        <p\r\n                          style=\"\r\n                            height: 2px;\r\n                            background-color: #00a4ff;\r\n                            border: 0;\r\n                            font-size: 0;\r\n                            padding: 0;\r\n                            width: 100%;\r\n                            margin-top: 20px;\r\n                          \"\r\n                        ></p>\r\n\r\n                        <div\r\n                          id=\"cTMail-inner\"\r\n                          style=\"\r\n                            background-color: #fff;\r\n                            padding: 23px 0 20px;\r\n                            box-shadow: 0px 1px 1px 0px rgba(122, 55, 55, 0.2);\r\n                            text-align: left;\r\n                          \"\r\n                        >\r\n                          <table\r\n                            style=\"\r\n                              width: 100%;\r\n                              font-weight: 300;\r\n                              margin-bottom: 10px;\r\n                              border-collapse: collapse;\r\n                              text-align: left;\r\n                            \"\r\n                          >\r\n                            <tbody>\r\n                              <tr style=\"font-weight: 300\">\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n\r\n                                <td style=\"max-width: 480px; text-align: left\">\r\n                                  <h1\r\n                                    id=\"cTMail-title\"\r\n                                    style=\"\r\n                                      font-size: 20px;\r\n                                      line-height: 36px;\r\n                                      margin: 0px 0px 22px;\r\n                                    \"\r\n                                  >\r\n                                    合同系统消息提醒\r\n                                  </h1>\r\n\r\n                                  【系统通知】合同【${contractName}】的任务【${taskName}】将于【${date}】结束，如果还未处理，请及时处理！\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      font-size: 14px;\r\n                                      color: rgb(51, 51, 51);\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      word-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <a\r\n                                      id=\"cTMail-btn\"\r\n                                      href=\"${url}\"\r\n                                      title=\"\"\r\n                                      style=\"\r\n                                        font-size: 16px;\r\n                                        line-height: 45px;\r\n                                        display: block;\r\n                                        background-color: rgb(0, 164, 255);\r\n                                        color: rgb(255, 255, 255);\r\n                                        text-align: center;\r\n                                        text-decoration: none;\r\n                                        margin-top: 20px;\r\n                                        border-radius: 3px;\r\n                                      \"\r\n                                    >\r\n                                      点击此处访问系统\r\n                                    </a>\r\n                                  </p>\r\n\r\n                                  <p\r\n                                    class=\"cTMail-content\"\r\n                                    style=\"\r\n                                      line-height: 24px;\r\n                                      margin: 6px 0px 0px;\r\n                                      overflow-wrap: break-word;\r\n                                      word-break: break-all;\r\n                                    \"\r\n                                  >\r\n                                    <span\r\n                                      style=\"\r\n                                        color: rgb(51, 51, 51);\r\n                                        font-size: 14px;\r\n                                      \"\r\n                                    >\r\n                                      <br />\r\n                                      无法正常显示？请复制以下链接至浏览器打开：\r\n                                      <br />\r\n                                      <a\r\n                                        href=\"\"\r\n                                        title=\"\"\r\n                                        style=\"\r\n                                          color: rgb(0, 164, 255);\r\n                                          text-decoration: none;\r\n                                          word-break: break-all;\r\n                                          overflow-wrap: normal;\r\n                                          font-size: 14px;\r\n                                        \"\r\n                                      >\r\n                                        ${url}\r\n                                      </a>\r\n                                    </span>\r\n                                  </p>\r\n                                </td>\r\n\r\n                                <td style=\"width: 3.2%; max-width: 30px\"></td>\r\n                              </tr>\r\n                            </tbody>\r\n                          </table>\r\n                        </div>\r\n                      </td>\r\n                      <td style=\"width: 3%; max-width: 30px\"></td>\r\n                    </tr>\r\n                  </tbody>\r\n                </table>\r\n              </div>\r\n            </div>\r\n          </span>\r\n        </div>\r\n      </div>\r\n    </div>\r\n  </includetail>\r\n</div>\r\n', 'admin', '2023-07-07 10:02:34', NULL, '2023-07-07 10:02:39', '0', '通知合同草拟人和任务负责人', NULL);
INSERT INTO `notify_template` VALUES (235, '借阅申请通知', 'BORROW_APPLY', '4', '合同【${contractName}】当前需要借阅，您可通过“合同档案-借阅管理”菜单进入对流程进行处理。', 'admin', '2024-06-16 16:31:40', NULL, '2024-06-16 16:31:47', '0', '借阅人申请借阅，借阅管理员收到通知', '/borrow/borrowManage');
INSERT INTO `notify_template` VALUES (236, '借阅审核通过', 'BORROW_PASS', '4', '您借阅合同【${contractName}】的申请，在【${date}】结束审批流程，审批结果为【审批通过】。', 'admin', '2023-11-04 15:57:27', NULL, '2023-11-04 15:57:27', '0', '', '/borrow/contractList');
INSERT INTO `notify_template` VALUES (237, '借阅审核不通过', 'BORROW_NO_PASS', '4', '您借阅合同【${contractName}】的申请，在【${date}】结束审批流程，审批结果为【审批不通过】。', 'admin', '2023-11-04 15:59:28', NULL, '2023-11-04 15:59:28', '0', '', '/borrow/contractList');
INSERT INTO `notify_template` VALUES (238, '合同到期提醒', 'CONTRACT_END_PRE', '4', '合同【${contractName}】将于【${date}】到期，请及时处理。', 'admin', '2023-11-04 15:55:37', NULL, '2023-11-04 15:55:37', '0', '合同到期前45、30、15、1天提醒', '/contract/contractRemind');

-- ----------------------------
-- Table structure for sync_account
-- ----------------------------
DROP TABLE IF EXISTS `sync_account`;
CREATE TABLE `sync_account`  (
  `id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户id',
  `third_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '第三方类型',
  `third_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '第三方账号id',
  `third_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '第三方账号名',
  `sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `del_flag` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `create_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '第三方账号' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sync_account
-- ----------------------------

-- ----------------------------
-- Table structure for sync_user
-- ----------------------------
DROP TABLE IF EXISTS `sync_user`;
CREATE TABLE `sync_user`  (
  `id` decimal(20, 0) NOT NULL COMMENT 'ID',
  `third_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '同步类型',
  `data_type` int NULL DEFAULT NULL COMMENT '数据类型(1:组织(公司与部门)，2:用户)',
  `sys_obj_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '系统对象ID',
  `third_obj_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '第三对象ID',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0:未同步，1:同步成功，2:同步失败)',
  `sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `del_flag` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `create_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `third_uuid` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '第三方unionId',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '微信、钉钉用户同步' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sync_user
-- ----------------------------

-- ----------------------------
-- Table structure for sys_business_module
-- ----------------------------
DROP TABLE IF EXISTS `sys_business_module`;
CREATE TABLE `sys_business_module`  (
  `ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '访问ID',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建日期',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新日期',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARK` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `MODULE_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模块名'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '模块表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_business_module
-- ----------------------------
INSERT INTO `sys_business_module` VALUES (1545614447077617665, 'admin', '2022-07-09 11:42:55', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '租户默认模块');

-- ----------------------------
-- Table structure for sys_business_module_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_business_module_menu`;
CREATE TABLE `sys_business_module_menu`  (
  `ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '访问ID',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建日期',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新日期',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARK` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `MENU_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '目录',
  `MODULE_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模块ID'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '租户模块关联' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_business_module_menu
-- ----------------------------
INSERT INTO `sys_business_module_menu` VALUES (1603597978290159621, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978290159622, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978290159623, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978290159624, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978290159625, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978290159626, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978290159627, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978290159628, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978357268481, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978357268482, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978357268483, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978357268484, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978357268485, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978357268486, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978357268493, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978357268494, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978357268495, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978424377345, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978424377346, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978424377347, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978491486221, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978491486223, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978491486224, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978558595076, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978558595081, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978558595082, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978558595083, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978558595084, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002524907745281, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002524970659841, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002524970659842, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '3', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525037768706, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '114', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525037768707, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '115', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525037768708, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1058', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525104877570, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1059', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525104877571, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1060', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525104877572, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1055', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525171986434, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1056', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525171986435, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1057', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525171986436, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '116', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525171986437, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '4', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525239095297, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525239095299, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525306204162, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525306204163, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1560241320348176384', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525364924417, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525364924418, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525364924419, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525436227586, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525436227587, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525499142146, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525499142147, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '2', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525499142148, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '111', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525499142149, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '109', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525566251009, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1048', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525566251010, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1046', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525566251011, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1047', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525624971265, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '113', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525624971266, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '117', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525624971267, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '120', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525692080133, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525754994691, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525822103555, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1551104710935912449', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525822103556, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1551908684077256706', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525822103557, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1551909066279014401', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525889212418, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1551463485666242561', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525889212419, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1551909239331803137', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525889212422, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1546075631018954753', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525956321281, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1546431493923250176', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525956321282, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1546075972334637056', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002525956321283, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526015041538, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '108', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526015041539, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '500', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526015041540, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1042', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526015041541, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1041', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526082150402, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526082150403, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '501', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526082150404, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1043', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526082150405, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1045', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526145064961, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1044', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526145064962, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526145064963, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526145064964, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526145064965, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526212173825, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526212173826, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526212173827, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526212173828, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526212173829, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '118', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526275088386, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1605', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526275088387, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1600', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526275088388, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1601', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526275088389, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1604', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526342197249, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1602', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526342197250, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1603', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526342197251, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '101', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526342197252, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1008', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526342197253, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1010', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526409306113, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1012', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526409306114, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1009', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526409306115, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1011', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526409306116, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '102', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526409306117, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1013', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526409306118, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1014', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526476414977, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1016', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526476414978, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1015', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526476414979, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '105', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526476414980, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1028', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526476414981, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1026', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526543523841, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1027', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526543523842, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1030', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526543523843, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1029', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526543523845, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526610632705, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526610632706, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1550367557167640576', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526610632707, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526610632708, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526610632709, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526610632710, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526610632711, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526673547266, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '104', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526673547267, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1024', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526673547268, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1023', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526673547269, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1025', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526673547270, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1021', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526740656130, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1022', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526740656131, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '106', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526740656132, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1031', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526740656133, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1034', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526740656134, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1033', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526807764993, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1035', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526807764994, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1032', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526807764995, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '107', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526807764996, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1038', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526807764997, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1039', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526807764998, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1037', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1567002526874873857, 'admin', '2022-09-06 12:11:30', 'admin', '2022-09-06 12:11:30', '2', NULL, '1036', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126410424322, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126410424323, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126410424324, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126410424326, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126410424327, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126410424328, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126410424329, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126410424330, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126410424331, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126410424332, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126473338882, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126473338883, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126473338884, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '101', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126473338885, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1008', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126473338886, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1010', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126473338887, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1012', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126473338888, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1009', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126473338889, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1011', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126473338890, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126473338891, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126473338892, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126473338893, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126473338894, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126473338896, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126473338900, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126540447748, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1551104710935912449', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126540447749, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1551908684077256706', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126540447750, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1551909066279014401', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126540447751, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1551463485666242561', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126540447752, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1551909239331803137', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126540447762, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126540447764, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1568765481769082880', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126540447765, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126603362306, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126603362307, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1560241320348176384', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126603362308, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126603362309, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126603362310, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126670471170, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1579278431320047617', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126670471172, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126670471173, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126670471174, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126670471176, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588009126670471177, 'admin', '2022-11-03 11:24:14', 'admin', '2022-11-03 11:24:14', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318577475585, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318577475586, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318577475587, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318577475589, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318577475590, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318577475591, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318577475592, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318577475593, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318644584449, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318644584450, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318644584451, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318644584452, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318644584453, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '101', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318644584454, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1008', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318644584455, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1010', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318644584456, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1012', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318644584457, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1009', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318644584458, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1011', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318644584459, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318644584460, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318644584461, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318644584462, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318644584463, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318644584466, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318711693314, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318711693318, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1551104710935912449', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318711693319, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1551908684077256706', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318711693320, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1551909066279014401', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318711693321, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1551463485666242561', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318711693322, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1551909239331803137', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318711693332, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318711693334, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1568765481769082880', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318711693335, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318778802177, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318778802178, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1560241320348176384', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318778802179, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318778802180, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318778802181, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598487357550764034, 'admin', '2022-12-02 09:20:59', 'admin', '2022-12-02 09:20:59', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598487357550764037, 'admin', '2022-12-02 09:20:59', 'admin', '2022-12-02 09:20:59', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598487357550764039, 'admin', '2022-12-02 09:20:59', 'admin', '2022-12-02 09:20:59', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598487357550764040, 'admin', '2022-12-02 09:20:59', 'admin', '2022-12-02 09:20:59', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598487357617872897, 'admin', '2022-12-02 09:20:59', 'admin', '2022-12-02 09:20:59', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043590664194, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043590664195, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318778802192, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1579278431320047617', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318778802194, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318778802195, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318841716738, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318841716740, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1588019318841716741, 'admin', '2022-11-03 12:04:44', 'admin', '2022-11-03 12:04:44', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569537687553, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569537687555, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569600602113, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1550367557167640576', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569600602114, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '118', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569600602115, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1600', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569600602116, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1601', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569600602117, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1602', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569600602118, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1603', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569600602119, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1604', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569600602120, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1605', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569600602121, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569600602122, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569600602123, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569600602124, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569600602125, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569600602126, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710978, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710979, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710980, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '101', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710981, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1008', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710982, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1009', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710983, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1010', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710984, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1011', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710985, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1012', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710986, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '102', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710987, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1013', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710988, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1014', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710989, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1015', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710990, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1016', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710991, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710992, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710993, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710994, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569667710995, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819842, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '104', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819843, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1021', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819844, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1022', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819845, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1023', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819846, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1024', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819847, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1025', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819848, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '105', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819849, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1026', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819850, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1027', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819851, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1028', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819852, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1029', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819853, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1030', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819854, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '106', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819855, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1031', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819856, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1032', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819857, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1033', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819858, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1034', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569734819859, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1035', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569797734402, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '107', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569797734403, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1036', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569797734404, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1037', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569797734405, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1038', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569797734406, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1039', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569797734407, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '108', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569797734408, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '500', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569797734409, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569797734410, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1041', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569797734411, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1042', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569797734412, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '501', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569797734413, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1043', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569797734414, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1044', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1566982569797734415, 'admin', '2022-09-06 10:52:12', 'admin', '2022-09-06 10:52:12', '2', NULL, '1045', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043590664196, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1551104710935912449', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043661967362, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1551909239331803137', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043661967363, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1551463485666242561', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043661967364, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1551908684077256706', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043661967365, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1551909066279014401', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043729076227, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043729076228, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043729076229, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043854905348, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043854905349, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043854905350, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043854905351, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043854905352, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043922014210, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043922014211, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043922014212, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043922014213, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043922014214, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043922014215, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043922014216, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043922014217, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043989123073, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043989123077, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043989123078, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043989123079, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043989123080, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043989123081, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499043989123082, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499044056231938, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499044056231943, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499044056231944, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499044056231945, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499044056231946, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499044324667396, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499044324667398, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1598499044324667399, 'admin', '2022-12-02 10:07:25', 'admin', '2022-12-02 10:07:25', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978160136194, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978223050753, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978290159617, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978290159618, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1603597978290159619, 'admin', '2022-12-16 11:48:46', 'admin', '2022-12-16 11:48:46', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237551689730, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237635575811, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237648158721, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237652353026, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237656547330, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237673324545, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237673324546, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237685907457, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237690101762, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237694296065, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237694296066, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237698490370, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237702684674, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237706878978, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237706878979, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237711073281, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237715267585, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237719461891, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237723656194, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237794959362, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237794959363, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237799153665, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237799153666, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237803347970, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237803347971, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237807542273, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237811736578, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237811736579, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237815930882, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237815930883, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237820125186, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237824319489, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237824319490, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237832708097, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237836902401, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237841096706, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1665906237845291010, 'zxcmAdmin', '2023-06-06 10:19:33', 'zxcmAdmin', '2023-06-06 10:19:33', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827185184769, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827403288578, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827403288581, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827403288583, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827403288584, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827445231620, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827445231621, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827445231622, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827445231623, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827445231624, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827445231625, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827445231626, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827445231627, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827512340482, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827512340483, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827512340484, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827512340485, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827512340488, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827512340489, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827646558216, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827646558217, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827713667073, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827713667074, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827713667075, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827713667076, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827713667077, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827713667078, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827713667079, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827713667080, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827713667081, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827713667082, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827780775938, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827789164545, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827805941761, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827814330370, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827822718977, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1684730827822718978, 'zxcmAdmin', '2023-07-28 09:01:45', 'zxcmAdmin', '2023-07-28 09:01:45', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263817723914, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263817723917, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263884832770, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263884832771, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263884832775, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263884832776, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263884832777, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263884832778, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263884832779, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263884832780, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263884832781, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263884832782, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263884832783, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263884832784, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263951941633, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263951941634, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263951941637, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263951941638, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263951941639, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1683382247467122690', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010263951941640, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264014856207, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264014856208, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264014856209, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264081965058, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264081965059, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264081965060, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264081965061, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264081965062, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264081965063, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264081965064, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264081965065, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264081965066, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264081965067, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264081965068, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264081965071, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264081965072, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264081965073, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264144879618, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686010264144879619, 'zxcmAdmin', '2023-07-31 21:45:46', 'zxcmAdmin', '2023-07-31 21:45:46', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649000988690, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649063903235, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649063903237, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649063903238, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649063903242, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649063903244, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649063903245, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649063903246, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649063903247, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649063903248, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649063903249, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649063903250, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649063903251, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649063903252, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649063903253, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649131012097, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649131012100, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649131012101, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649131012102, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1683382247467122690', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649131012103, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649193926665, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649193926666, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649193926667, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649193926668, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649193926669, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649193926670, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649193926671, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649193926672, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649193926673, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649193926674, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649256841218, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649256841219, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649256841220, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649256841221, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649256841224, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649256841225, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649256841226, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649256841227, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1686290649256841228, 'zxcmAdmin', '2023-08-01 16:19:55', 'zxcmAdmin', '2023-08-01 16:19:55', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624621035521, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624683950081, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624683950084, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624683950085, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624683950090, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624683950092, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624746864642, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624746864643, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624746864644, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624746864645, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624746864646, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624746864647, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624746864648, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624746864649, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624746864650, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624746864651, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624746864652, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624809779202, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624809779203, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624809779204, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1683382247467122690', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624809779205, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624939802631, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624939802632, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624939802633, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624939802634, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624939802635, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624939802636, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624939802637, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101624939802638, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101625006911489, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101625006911490, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101625006911491, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101625006911492, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101625006911493, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101625006911494, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101625069826052, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101625069826053, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101625069826054, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101625069826055, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1687101625069826056, 'zxcmAdmin', '2023-08-03 22:02:27', 'zxcmAdmin', '2023-08-03 22:02:27', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534402830337, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534432190466, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534432190469, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534432190470, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534499299332, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534499299334, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534499299335, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534499299336, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534562213889, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534562213890, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534562213891, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534562213892, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534562213893, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534562213894, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534562213895, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534562213896, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534625128449, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534625128452, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534625128453, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534625128454, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1683382247467122690', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534625128455, 'zxcmAdmin', '2023-08-08 21:30:32', 'zxcmAdmin', '2023-08-08 21:30:32', '2', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534826455044, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534826455045, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534826455046, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534826455047, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534826455048, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534826455049, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534826455050, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534826455051, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534826455052, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534893563905, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534893563906, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534893563907, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534893563908, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534893563909, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534893563914, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534956478465, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534956478466, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534956478467, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1688905534956478468, 'zxcmAdmin', '2023-08-08 21:30:33', 'zxcmAdmin', '2023-08-08 21:30:33', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671818764289, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671881678850, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671881678853, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671881678854, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671881678859, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671944593411, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671944593412, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671944593413, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671944593414, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671944593415, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671944593416, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671944593417, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671944593418, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671944593419, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671944593420, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671944593421, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671944593422, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671944593425, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213671944593426, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672011702273, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1683382247467122690', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672011702274, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672074616845, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672074616846, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672074616847, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672074616848, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672074616849, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672074616850, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672074616851, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672074616852, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672074616853, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672074616854, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672074616855, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672141725698, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672141725699, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672141725700, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672141725705, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672141725706, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672141725707, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672141725708, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1690213672141725709, 'zxcmAdmin', '2023-08-12 12:08:37', 'zxcmAdmin', '2023-08-12 12:08:37', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546340732929, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546407841794, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546407841797, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546407841798, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546407841803, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546407841805, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546407841806, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546407841807, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546474950657, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546474950658, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546474950659, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546474950660, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546474950661, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546474950662, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546474950663, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546474950664, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546474950665, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546474950668, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546474950669, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546474950670, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546474950671, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1691089428187189249', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546600779783, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546600779784, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546600779785, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546600779786, 'zxcmAdmin', '2023-08-14 22:09:01', 'zxcmAdmin', '2023-08-14 22:09:01', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546600779787, 'zxcmAdmin', '2023-08-14 22:09:02', 'zxcmAdmin', '2023-08-14 22:09:02', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546600779788, 'zxcmAdmin', '2023-08-14 22:09:02', 'zxcmAdmin', '2023-08-14 22:09:02', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546600779789, 'zxcmAdmin', '2023-08-14 22:09:02', 'zxcmAdmin', '2023-08-14 22:09:02', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546600779790, 'zxcmAdmin', '2023-08-14 22:09:02', 'zxcmAdmin', '2023-08-14 22:09:02', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546600779791, 'zxcmAdmin', '2023-08-14 22:09:02', 'zxcmAdmin', '2023-08-14 22:09:02', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546600779792, 'zxcmAdmin', '2023-08-14 22:09:02', 'zxcmAdmin', '2023-08-14 22:09:02', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546600779793, 'zxcmAdmin', '2023-08-14 22:09:02', 'zxcmAdmin', '2023-08-14 22:09:02', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546600779794, 'zxcmAdmin', '2023-08-14 22:09:02', 'zxcmAdmin', '2023-08-14 22:09:02', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546600779795, 'zxcmAdmin', '2023-08-14 22:09:02', 'zxcmAdmin', '2023-08-14 22:09:02', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546600779796, 'zxcmAdmin', '2023-08-14 22:09:02', 'zxcmAdmin', '2023-08-14 22:09:02', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546667888644, 'zxcmAdmin', '2023-08-14 22:09:02', 'zxcmAdmin', '2023-08-14 22:09:02', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546667888645, 'zxcmAdmin', '2023-08-14 22:09:02', 'zxcmAdmin', '2023-08-14 22:09:02', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546667888646, 'zxcmAdmin', '2023-08-14 22:09:02', 'zxcmAdmin', '2023-08-14 22:09:02', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546667888647, 'zxcmAdmin', '2023-08-14 22:09:02', 'zxcmAdmin', '2023-08-14 22:09:02', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691089546667888648, 'zxcmAdmin', '2023-08-14 22:09:02', 'zxcmAdmin', '2023-08-14 22:09:02', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900182806530, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900182806531, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900249915395, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900249915396, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900249915401, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900249915403, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900249915404, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900249915405, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900249915406, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900249915407, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900317024258, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900317024259, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900317024260, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900317024261, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900317024262, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900317024263, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900317024264, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900317024267, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900317024268, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900317024269, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900317024270, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1691089428187189249', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900447047683, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900447047684, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900447047685, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900447047686, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900447047687, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900447047688, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900447047689, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900447047690, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900447047691, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900447047692, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900447047693, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900447047694, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900447047695, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900447047696, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900514156546, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900514156547, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900514156548, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900514156549, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1691095900514156550, 'zxcmAdmin', '2023-08-14 22:34:16', 'zxcmAdmin', '2023-08-14 22:34:16', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388799516673, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388807905281, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388816293890, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388824682498, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388841459713, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388845654019, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388849848321, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388849848322, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388854042626, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388858236930, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388858236931, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388862431233, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388866625538, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388866625539, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388870819841, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388875014145, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388875014146, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388883402754, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388887597058, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388887597059, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388891791361, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1691089428187189249', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388895985665, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1691231577474072578', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388895985666, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1692077671380692993', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343388900179969, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1692077808324718594', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389009231874, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389013426177, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389013426178, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389017620481, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389021814785, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389026009090, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389026009091, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389034397698, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389034397699, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389038592001, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389042786305, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389042786306, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389046980610, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389046980611, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389059563523, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389063757825, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389063757826, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389067952130, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1692343389067952131, 'zxcmAdmin', '2023-08-18 09:11:21', 'zxcmAdmin', '2023-08-18 09:11:21', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715504177154, 'zxcmAdmin', '2023-09-04 20:17:51', 'zxcmAdmin', '2023-09-04 20:17:51', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715529342977, 'zxcmAdmin', '2023-09-04 20:17:51', 'zxcmAdmin', '2023-09-04 20:17:51', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715533537281, 'zxcmAdmin', '2023-09-04 20:17:51', 'zxcmAdmin', '2023-09-04 20:17:51', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715625811970, 'zxcmAdmin', '2023-09-04 20:17:51', 'zxcmAdmin', '2023-09-04 20:17:51', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715680337922, 'zxcmAdmin', '2023-09-04 20:17:51', 'zxcmAdmin', '2023-09-04 20:17:51', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715806167042, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715822944258, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715827138562, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715835527169, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715843915777, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715848110082, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715856498690, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715860692993, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715864887297, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715873275906, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715877470209, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715885858817, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715898441730, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715902636033, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715911024641, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715919413250, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1691089428187189249', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715927801857, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1691231577474072578', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715936190465, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1692077671380692993', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671715940384769, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1692077808324718594', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716150099969, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716162682881, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716183654402, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716204625921, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716217208833, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716221403138, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716225597441, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716229791745, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716233986049, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716238180353, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716242374658, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716246568962, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716250763266, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716254957570, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716309483522, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716313677825, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716317872129, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716322066433, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1698671716322066434, 'zxcmAdmin', '2023-09-04 20:17:52', 'zxcmAdmin', '2023-09-04 20:17:52', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134126809089, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134126809090, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134126809092, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134126809093, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134193917954, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134193917955, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134193917960, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134193917963, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134193917964, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134193917965, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134256832514, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134256832515, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134256832516, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134256832517, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134256832518, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134256832519, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134256832520, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134256832524, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134256832525, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134256832526, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134256832527, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1691089428187189249', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134256832528, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1691231577474072578', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134256832529, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1692077671380692993', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134256832530, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1692077808324718594', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134391050249, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134391050250, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134391050251, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134391050252, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134391050253, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134391050254, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134391050255, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134391050256, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134391050257, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134391050258, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134391050259, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134391050260, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134391050261, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134391050262, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134391050263, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '104', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134453964805, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134453964806, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134453964807, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134453964808, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286134453964809, 'zxcmAdmin', '2024-01-08 17:13:16', 'zxcmAdmin', '2024-01-08 17:13:16', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181920903170, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181920903171, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181920903172, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181920903173, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181920903178, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181988012034, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181988012039, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181988012042, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181988012043, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181988012044, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181988012045, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181988012046, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181988012047, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181988012048, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181988012049, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181988012050, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286181988012051, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182050926593, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182050926594, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182050926595, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182050926596, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1691089428187189249', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182050926597, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1691231577474072578', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182050926598, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1692077671380692993', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182050926599, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1692077808324718594', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182118035468, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182118035469, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182118035470, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182118035471, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182118035472, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182118035473, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182118035474, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182118035475, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182118035476, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182118035477, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182118035478, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182118035479, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182118035480, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182185144321, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182185144322, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '104', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182185144327, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182185144328, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182185144329, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182185144330, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744286182185144331, 'zxcmAdmin', '2024-01-08 17:13:28', 'zxcmAdmin', '2024-01-08 17:13:28', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810289221634, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810289221635, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810356330499, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810356330500, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810356330505, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810356330507, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810356330509, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810356330510, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810356330511, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810419245057, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810419245058, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810419245059, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1710685955274330114', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810419245060, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1716344795611545602', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810419245061, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1716345002961158145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810419245062, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810419245063, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810419245064, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810419245065, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810419245066, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810419245067, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810419245071, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810419245072, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810419245073, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810419245074, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1691089428187189249', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810419245075, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1691231577474072578', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810486353921, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1692077671380692993', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810486353922, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1692077808324718594', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810549268494, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810549268495, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810612183041, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810612183042, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810612183043, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810612183044, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810612183045, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810612183046, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810612183047, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810612183048, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810612183049, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810612183050, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810612183051, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810612183052, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810612183053, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '104', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810679291907, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810679291908, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810679291909, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810679291910, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1744290810679291911, 'zxcmAdmin', '2024-01-08 17:31:51', 'zxcmAdmin', '2024-01-08 17:31:51', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400980904325121, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981030154241, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981160177665, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981160177666, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981294395394, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981294395396, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981357309954, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981357309955, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981420224514, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981420224515, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981487333378, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981487333379, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1710685955274330114', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981487333380, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1716344795611545602', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981554442241, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1716345002961158145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981554442242, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981554442243, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981554442244, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981554442245, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981621551105, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981621551106, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981684465665, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981684465666, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981684465667, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981684465668, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1691089428187189249', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981684465669, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1691231577474072578', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981684465670, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1692077671380692993', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400981751574529, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1692077808324718594', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982091313153, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982091313154, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982091313155, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982091313156, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982091313157, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982091313158, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982154227713, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982154227714, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982154227715, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982154227716, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982154227717, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982154227718, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982217142274, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982217142275, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982217142276, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '104', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982280056835, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982280056836, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982280056837, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982280056838, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1749400982280056839, 'zxcmAdmin', '2024-01-22 19:57:51', 'zxcmAdmin', '2024-01-22 19:57:51', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966246944769, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966309859330, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966406328321, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966410522626, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966431494146, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966444077057, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966456659970, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966460854273, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966469242881, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966473437185, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966519574530, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966532157441, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1710685955274330114', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966536351745, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1716344795611545602', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966544740354, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1716345002961158145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966553128962, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966565711874, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966578294785, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966586683394, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966628626434, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966637015041, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966653792257, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966657986561, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966666375170, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966678958081, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1691089428187189249', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966687346689, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1691231577474072578', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966691540993, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1692077671380692993', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966695735298, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1692077808324718594', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966909644801, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966913839105, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966913839106, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966918033409, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966930616322, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966930616323, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966930616324, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966930616325, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966972559361, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966972559362, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966972559363, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966972559364, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966972559365, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966972559366, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151966972559367, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '104', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151967010308099, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151967010308100, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151967085805570, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151967085805571, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1751151967085805572, 'zxcmAdmin', '2024-01-27 15:55:38', 'zxcmAdmin', '2024-01-27 15:55:38', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376138460598273, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376138515124225, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376138578038786, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376138645147650, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376138712256516, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376138775171075, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376138838085634, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376138838085635, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376138838085636, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376138901000194, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376138901000195, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376138901000196, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1710685955274330114', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376138968109057, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1716344795611545602', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376138968109058, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1716345002961158145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376138968109059, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376138968109060, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139031023618, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139031023619, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139031023620, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139031023621, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139093938180, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139161047041, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139161047042, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139161047043, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1691089428187189249', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139161047044, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1691231577474072578', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139161047045, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1692077671380692993', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139228155905, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1692077808324718594', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139689529349, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139752443906, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139752443907, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139752443908, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139752443909, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139815358466, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139815358467, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139815358468, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139815358469, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139882467330, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139882467331, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139882467332, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139882467333, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139945381889, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376139945381890, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '104', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376140012490756, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376140012490757, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376140079599618, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376140079599619, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376140079599620, 'zxcmAdmin', '2024-03-20 17:05:38', 'zxcmAdmin', '2024-03-20 17:05:38', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1770376140603887621, 'zxcmAdmin', '2024-03-20 17:05:39', 'zxcmAdmin', '2024-03-20 17:05:39', '2', NULL, '1714562115328233474', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608334823425, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608334823426, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608401932291, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608401932292, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608401932297, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608464846850, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608464846852, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608464846853, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608464846854, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608464846855, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608464846856, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608464846857, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1710685955274330114', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608464846858, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1716344795611545602', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608464846859, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1716345002961158145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608531955714, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608531955715, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608531955716, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608531955717, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608531955718, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608531955719, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608599064577, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608599064578, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608599064579, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608599064580, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1691089428187189249', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608599064581, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1691231577474072578', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608599064582, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1692077671380692993', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608599064583, 'zxcmAdmin', '2024-04-22 08:59:32', 'zxcmAdmin', '2024-04-22 08:59:32', '2', NULL, '1692077808324718594', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608796196872, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608863305730, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608863305731, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608863305732, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608863305733, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608863305734, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608863305735, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608863305736, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608863305737, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608863305738, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608863305739, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608922025986, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608922025987, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608922025988, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608922025989, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '104', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608922025994, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608984940546, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608984940547, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608984940548, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212608984940549, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1782212609249181700, 'zxcmAdmin', '2024-04-22 08:59:33', 'zxcmAdmin', '2024-04-22 08:59:33', '2', NULL, '1714562115328233474', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588490760194, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588490760195, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588553674754, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588553674755, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588553674760, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588620783618, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588620783620, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588620783621, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588620783622, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588620783623, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588620783624, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588620783625, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1710685955274330114', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588620783626, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1716344795611545602', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588620783627, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1716345002961158145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588687892482, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588687892483, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588687892484, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588687892485, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588687892486, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588687892487, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588687892491, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588750807042, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588750807043, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588750807044, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1691089428187189249', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588750807045, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1691231577474072578', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588750807046, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1692077671380692993', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687588750807047, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1692077808324718594', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589015048197, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589015048198, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589015048199, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589015048200, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589015048201, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589077962754, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589077962755, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589077962756, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589077962757, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589077962758, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '101', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589077962759, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1008', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589077962760, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1009', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589077962761, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1010', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589077962762, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1011', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589077962763, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1012', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589077962764, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589077962765, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589077962766, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589145071617, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589145071618, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589145071619, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '104', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589145071624, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589145071625, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589145071626, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589145071627, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589216374786, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1803687589346398222, 'zxcmAdmin', '2024-06-20 15:13:27', 'zxcmAdmin', '2024-06-20 15:13:27', '2', NULL, '1714562115328233474', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582270690795522, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582270753710082, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582270753710084, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582270753710085, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582270825013252, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582270887927811, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582270887927813, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582270959230978, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582270959230979, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582270959230980, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582270959230981, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271017951233, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1710685955274330114', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271017951234, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1716344795611545602', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271017951235, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1716345002961158145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271017951236, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271085060097, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271085060098, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271085060099, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271085060100, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271085060101, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271147974660, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271147974661, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271147974662, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271210889218, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1691089428187189249', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271210889219, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1691231577474072578', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271210889220, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1692077671380692993', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271210889221, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1692077808324718594', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271542239236, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271542239237, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271542239238, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271542239239, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271542239240, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271609348097, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271609348098, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271609348099, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271609348100, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271609348101, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '101', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271609348102, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1008', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271672262657, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1009', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271672262658, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1010', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271672262659, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1011', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271672262660, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1012', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271672262661, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271672262662, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271672262663, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271739371522, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271739371523, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271739371524, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '104', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271739371529, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271806480386, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271806480387, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271806480388, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582271806480389, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1805582272133636101, 'zxcmAdmin', '2024-06-25 20:42:14', 'zxcmAdmin', '2024-06-25 20:42:14', '2', NULL, '1714562115328233474', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005416833025, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1559045044382101506', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005542662146, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1549293098901340162', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005542662147, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1547426806028247040', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005542662149, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1548498944630464512', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005542662150, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1549291824622186496', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005609771009, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1588479381096214529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005609771012, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1556614064245694465', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005609771014, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1558651251795521536', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005609771015, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1630147393760608257', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005609771016, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1562402170240598018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005676879874, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1562405545023741954', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005676879875, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1665905413274484737', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005676879876, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1710685955274330114', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005676879877, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1716344795611545602', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005676879878, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1716345002961158145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005676879879, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1562402325824110593', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005676879880, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1562405723596234754', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005676879881, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1665905895388758018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005676879882, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1665905993518694402', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005743988738, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1559793561455198208', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005743988741, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1565272183973126145', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1867000000000000101, 'zxcmAdmin', '2026-07-09 00:00:00', 'zxcmAdmin', '2026-07-09 00:00:00', '0', NULL, '1867000000000000001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005743988742, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1683382134053142529', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005743988743, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1687101544891510785', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005743988744, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1691089428187189249', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005743988745, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1691231577474072578', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005806903297, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1692077671380692993', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816005806903298, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1692077808324718594', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006062755841, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1578230801211191297', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006062755842, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '100', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006062755843, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1001', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006062755844, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1002', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006062755845, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1003', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006062755846, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1004', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006062755847, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1005', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006062755848, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1006', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006129864705, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1007', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006129864706, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '101', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006129864707, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1008', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006129864708, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1009', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006129864709, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1010', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006129864710, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1011', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006129864711, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1012', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006129864712, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '103', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006196973569, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1017', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006196973570, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1018', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006196973571, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1019', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006196973572, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1020', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006196973573, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '104', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006259888132, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1596456294225870849', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006259888133, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1564207973331632128', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006259888134, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1565660503320301570', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006259888135, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1567408815882313730', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006259888136, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1590618383089680385', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1822816006582849541, 'zxcmAdmin', '2024-08-12 10:02:57', 'zxcmAdmin', '2024-08-12 10:02:57', '0', NULL, '1714562115328233474', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1867000000000000201, 'zxcmAdmin', '2026-07-09 00:00:00', 'zxcmAdmin', '2026-07-09 00:00:00', '0', NULL, '1547493464285585408', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1867000000000000202, 'zxcmAdmin', '2026-07-09 00:00:00', 'zxcmAdmin', '2026-07-09 00:00:00', '0', NULL, '1547493464285585409', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1867000000000000203, 'zxcmAdmin', '2026-07-09 00:00:00', 'zxcmAdmin', '2026-07-09 00:00:00', '0', NULL, '1547493464285585410', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1867000000000000204, 'zxcmAdmin', '2026-07-09 00:00:00', 'zxcmAdmin', '2026-07-09 00:00:00', '0', NULL, '1547493464285585411', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1867000000000000205, 'zxcmAdmin', '2026-07-09 00:00:00', 'zxcmAdmin', '2026-07-09 00:00:00', '0', NULL, '1547493464285585412', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1867000000000000206, 'zxcmAdmin', '2026-07-09 00:00:00', 'zxcmAdmin', '2026-07-09 00:00:00', '0', NULL, '1547493464285585413', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1867000000000000207, 'zxcmAdmin', '2026-07-09 00:00:00', 'zxcmAdmin', '2026-07-09 00:00:00', '0', NULL, '1698251987881295874', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1867000000000000208, 'zxcmAdmin', '2026-07-09 00:00:00', 'zxcmAdmin', '2026-07-09 00:00:00', '0', NULL, '1749278632486187009', '1545614447077617665');
INSERT INTO `sys_business_module_menu` VALUES (1867000000000000209, 'zxcmAdmin', '2026-07-09 00:00:00', 'zxcmAdmin', '2026-07-09 00:00:00', '0', NULL, '1822813460883591169', '1545614447077617665');

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `CONFIG_ID` decimal(20, 0) NOT NULL COMMENT '参数主键',
  `CONFIG_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '参数名称',
  `CONFIG_KEY` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '参数键名',
  `CONFIG_VALUE` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '参数键值',
  `CONFIG_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '系统内置（Y是 N否）',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `REMARK` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  PRIMARY KEY (`CONFIG_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '参数配置表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 'admin', '2022-07-07 19:54:34', NULL, NULL, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `sys_config` VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', '123456', 'Y', 'admin', '2022-07-07 19:54:34', NULL, NULL, '初始化密码 123456');
INSERT INTO `sys_config` VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-dark', 'Y', 'admin', '2022-07-07 19:54:34', NULL, NULL, '深色主题theme-dark，浅色主题theme-light');
INSERT INTO `sys_config` VALUES (4, '账号自助-验证码开关', 'sys.account.captchaOnOff', 'true', 'Y', 'admin', '2022-07-07 19:54:34', NULL, NULL, '是否开启验证码功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (5, '账号自助-是否开启用户注册功能', 'sys.account.registerUser', 'false', 'Y', 'admin', '2022-07-07 19:54:34', NULL, NULL, '是否开启注册用户功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (11, 'OSS预览列表资源开关', 'sys.oss.previewListResource', 'true', 'Y', 'admin', '2022-07-07 19:54:34', NULL, NULL, 'true:开启, false:关闭');
INSERT INTO `sys_config` VALUES (1545591087903928321, '租户管理员默认密码', 'sys.tenant.password', '123456', 'Y', 'admin', '2022-07-09 10:10:06', 'zxcmAdmin', '2024-04-22 12:26:25', NULL);
INSERT INTO `sys_config` VALUES (1621082092136062977, '公司名', 'company.name', '肇新合同', 'Y', 'admin', '2023-02-02 17:44:24', 'zxcmAdmin', '2024-07-21 14:56:34', NULL);
INSERT INTO `sys_config` VALUES (1621082715971674113, '公司版权信息', 'company.copyright', '山西肇新科技有限公司版权所有', 'Y', 'admin', '2023-02-02 17:46:52', 'zxcmAdmin', '2023-08-07 16:38:54', NULL);
INSERT INTO `sys_config` VALUES (1621089158468755458, '系统名', 'company.systemName', '肇新合同管理系统', 'Y', 'admin', '2023-02-02 18:12:28', 'zxcmAdmin', '2024-01-22 20:07:19', NULL);
INSERT INTO `sys_config` VALUES (1673977582833639425, '是否启用邮件推送', 'sys.email.enable', 'true', 'Y', 'zxcmAdmin', '2023-06-28 16:52:11', 'zxcmAdmin', '2023-06-28 16:52:11', NULL);
INSERT INTO `sys_config` VALUES (1678579255359057921, '邮件中系统网址', 'sys.email.url', 'http://localhost/', 'Y', 'zxcmAdmin', '2023-07-11 09:37:36', 'zxcmAdmin', '2024-06-16 16:21:15', '邮件中快捷跳转到系统首页');
INSERT INTO `sys_config` VALUES (1684500072676753409, '设置隐私档案库', 'archive.important', 'AR-202308040009,jx01', 'Y', 'zxcmAdmin', '2023-07-27 17:44:48', 'zxcmAdmin', '2023-08-11 09:47:29', '输入档案库的编号，多个档案库以 ,隔开');
INSERT INTO `sys_config` VALUES (1690970508327481346, '是否自动发起盖章', 'sys.stampApply.auto', 'true', 'Y', 'zxcmAdmin', '2023-08-14 14:16:01', 'zxcmAdmin', '2023-08-14 15:53:56', '在审批通过之后是否自动发起盖章');
INSERT INTO `sys_config` VALUES (1690999762780020738, '是否自动关闭合同', 'sys.closeContract.auto', 'true', 'Y', 'zxcmAdmin', '2023-08-14 16:12:15', 'zxcmAdmin', '2023-08-14 16:12:15', '合同到期之后是否自动关闭合同');
INSERT INTO `sys_config` VALUES (1691324297840459778, '复核默认通过', 'sys.reviewSuccess.auto', 'false', 'Y', 'zxcmAdmin', '2023-08-15 13:41:51', 'zxcmAdmin', '2024-03-05 15:38:44', '用于设置是否上传双章合同之后无需复核？');
INSERT INTO `sys_config` VALUES (1713547798623838209, '预览模式是否能够打印', 'office.view.print', 'true', 'Y', 'zxcmAdmin', '2023-10-15 21:30:06', 'zxcmAdmin', '2023-10-15 21:30:06', '预览模式是否能打印，目前只支持onlyoffice,其他编辑器需要再开发');
INSERT INTO `sys_config` VALUES (1745329987873185794, '是否启用短信', 'sys.sms.enable', 'true', 'Y', 'zxcmAdmin', '2024-01-11 14:21:10', 'zxcmAdmin', '2024-01-11 14:21:10', NULL);
INSERT INTO `sys_config` VALUES (1745342520948543489, '腾讯短信设置', 'sys.sms.tencentSMS', '{\n    \"accessKeyId\": \"\",\n    \"signature\": \"\",\n    \"accessKeySecret\": \"\",\n    \"sdkAppId\": \"\",\n    \"templateConfig\": [\n        {\n            \"templateName\": \"合同审批通过\",\n            \"templateCode\": \"CONTRACT_APPROVE_PASS_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n        {\n            \"templateName\": \"合同审批不通过\",\n            \"templateCode\": \"CONTRACT_APPROVE_NO_PASS_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n        {\n            \"templateName\": \"合同到期提醒\",\n            \"templateCode\": \"CONTRACT_END_PRE_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n        {\n            \"templateName\": \"任务到期提醒\",\n            \"templateCode\": \"CONTRACT_JOB_EXPIRE_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n        {\n            \"templateName\": \"借阅审核通过\",\n            \"templateCode\": \"BORROW_PASS_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n        {\n            \"templateName\": \"借阅审核不通过\",\n            \"templateCode\": \"BORROW_NO_PASS_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n        {\n            \"templateName\": \"合同变更审核通过\",\n            \"templateCode\": \"CONTRACT_CHANGE_APPROVE_PASS_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n        {\n            \"templateName\": \"合同变更审核不通过\",\n            \"templateCode\": \"CONTRACT_CHANGE_APPROVE_NO_PASS_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n        {\n            \"templateName\": \"审核节点到达\",\n            \"templateCode\": \"CONTRACT_BEING_APPROVE_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n        {\n            \"templateName\": \"变更审核节点到达\",\n            \"templateCode\": \"CONTRACT_CHANGE_BEING_APPROVE_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n        {\n            \"templateName\": \"用印节点到达\",\n            \"templateCode\": \"CONTRACT_BEING_SEAL_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n        {\n            \"templateName\": \"变更用印节点到达\",\n            \"templateCode\": \"CONTRACT_CHANGE_BEING_SEAL_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n        {\n            \"templateName\": \"合同用印到达通知\",\n            \"templateCode\": \"CONTRACT_STAMP_AUDIT_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n        {\n            \"templateName\": \"合同用印结果短信通知\",\n            \"templateCode\": \"CONTRACT_USE_SEAL_FINISH_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n 	 {\n            \"templateName\": \"协同退出\",\n            \"templateCode\": \"CONTRACT_REVIEWER_QUIT_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n 	 {\n            \"templateName\": \"删除协同人\",\n            \"templateCode\": \"CONTRACT_DELETE_REVIEWER_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n 	 {\n            \"templateName\": \"协同人新增\",\n            \"templateCode\": \"CONTRACT_ADD_REVIEWER_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n 	 {\n            \"templateName\": \"协同催办\",\n            \"templateCode\": \"CONTRACT_COLLAB_INFO_SMS\",\n            \"tencentTemplateId\": \"\"\n        },\n 	 {\n            \"templateName\": \"协同成功\",\n            \"templateCode\": \"CONTRACT_REVIEWER_SUCCESS_SMS\",\n            \"tencentTemplateId\": \"\"\n        }\n    ]\n}\n', 'Y', 'zxcmAdmin', '2024-01-11 15:10:59', 'zxcmAdmin', '2024-03-15 14:53:34', NULL);
INSERT INTO `sys_config` VALUES (1749247786941181953, '是否启用天眼查', 'sys.tianyancha.enable', 'false', 'Y', 'zxcmAdmin', '2024-01-22 09:49:07', 'zxcmAdmin', '2024-07-26 14:36:56', NULL);
INSERT INTO `sys_config` VALUES (1749248397413740546, '天眼查token', 'sys.tianyancha.token', '', 'Y', 'zxcmAdmin', '2024-01-22 09:51:32', 'zxcmAdmin', '2024-07-19 20:01:11', NULL);
INSERT INTO `sys_config` VALUES (1749354907229859842, '审核中是否启用修订', 'sys.revise.enable', 'true', 'Y', 'zxcmAdmin', '2024-01-22 16:54:46', 'zxcmAdmin', '2024-01-22 19:41:49', NULL);
INSERT INTO `sys_config` VALUES (1749355139850153986, '是否启用模板合成', 'sys.templateMerge.enable', 'true', 'Y', 'zxcmAdmin', '2024-01-22 16:55:41', 'zxcmAdmin', '2024-01-22 16:55:41', NULL);
INSERT INTO `sys_config` VALUES (1751820466030665730, '合同修订节点名', 'sys.workflow.drafterTask', '合同修订', 'Y', 'zxcmAdmin', '2024-01-29 12:12:01', 'zxcmAdmin', '2024-04-22 12:07:23', '合同草拟人修订合同节点名');
INSERT INTO `sys_config` VALUES (1761213730735353857, '合同水印', 'sys.watermark.doc', '山西肇新科技有限公司', 'Y', 'zxcmAdmin', '2024-02-24 10:17:30', 'zxcmAdmin', '2024-02-24 10:17:30', NULL);
INSERT INTO `sys_config` VALUES (1771729476280209410, '天眼查是否显示虚拟数据', 'sys.tianyancha.demoMode', 'true', 'Y', 'zxcmAdmin', '2024-03-24 10:43:19', 'zxcmAdmin', '2024-03-24 10:43:19', NULL);
INSERT INTO `sys_config` VALUES (1802255855786520577, '系统中默认的档案管理员', 'sys.archiveManager', 'zxcmAdmin', 'Y', 'zxcmAdmin', '2024-06-16 16:24:15', 'zxcmAdmin', '2024-08-28 09:59:15', '档案管理员的登录账号名');
INSERT INTO `sys_config` VALUES (1814474604140589058, '启用天眼查验证相对方', 'sys.tianyancha.usccEnable', 'false', 'Y', 'zxcmAdmin', '2024-07-20 09:37:12', 'zxcmAdmin', '2024-08-09 11:33:46', '录入相对方是否验证名称和统一信息用代码');

-- ----------------------------
-- Table structure for sys_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_dept`;
CREATE TABLE `sys_dept`  (
  `DEPT_ID` decimal(20, 0) NOT NULL COMMENT '部门ID',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID',
  `PARENT_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '父部门ID',
  `ANCESTORS` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '祖级列表',
  `DEPT_NAME` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '部门名称',
  `ORDER_NUM` decimal(11, 0) NULL DEFAULT NULL COMMENT '显示顺序',
  `LEADER` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '负责人',
  `PHONE` varchar(11) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '联系电话',
  `EMAIL` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `STATUS` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '部门状态（0正常 1停用）',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `DEPT_CODE` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '部门编码',
  `DEPT_TYPE` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '部门类型',
  `LEADER_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '负责人名',
  `ASSISTANT` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '助理',
  `ASSISTANT_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '助理人名',
  PRIMARY KEY (`DEPT_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '部门表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO `sys_dept` VALUES (100, '00000000', 0, '0', '总公司', 0, '1', '', '', '0', '0', 'admin', '2022-07-07 19:54:31', 'zxcmAdmin', '2024-08-12 18:24:09', 'CODE_1', 'company', '超级管理员', NULL, NULL);

-- ----------------------------
-- Table structure for sys_dict_data
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_data`;
CREATE TABLE `sys_dict_data`  (
  `DICT_CODE` decimal(20, 0) NOT NULL COMMENT '字典编码',
  `DICT_SORT` decimal(11, 0) NULL DEFAULT NULL COMMENT '字典排序',
  `DICT_LABEL` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '字典标签',
  `DICT_VALUE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '字典键值',
  `DICT_TYPE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '字典类型',
  `CSS_CLASS` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '样式属性（其他样式扩展）',
  `LIST_CLASS` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '表格回显样式',
  `IS_DEFAULT` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否默认（Y是 N否）',
  `STATUS` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '状态（0正常 1停用）',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `REMARK` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  PRIMARY KEY (`DICT_CODE`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '字典数据表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO `sys_dict_data` VALUES (1, 1, '男', '0', 'sys_user_sex', NULL, NULL, 'Y', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '性别男');
INSERT INTO `sys_dict_data` VALUES (2, 2, '女', '1', 'sys_user_sex', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '性别女');
INSERT INTO `sys_dict_data` VALUES (3, 3, '未知', '2', 'sys_user_sex', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '性别未知');
INSERT INTO `sys_dict_data` VALUES (4, 1, '显示', '0', 'sys_show_hide', NULL, 'primary', 'Y', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '显示菜单');
INSERT INTO `sys_dict_data` VALUES (5, 2, '隐藏', '1', 'sys_show_hide', NULL, 'danger', 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '隐藏菜单');
INSERT INTO `sys_dict_data` VALUES (6, 1, '正常', '0', 'sys_normal_disable', NULL, 'primary', 'Y', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (7, 2, '停用', '1', 'sys_normal_disable', NULL, 'danger', 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (12, 1, '是', 'Y', 'sys_yes_no', NULL, 'primary', 'Y', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '系统默认是');
INSERT INTO `sys_dict_data` VALUES (13, 2, '否', 'N', 'sys_yes_no', NULL, 'danger', 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '系统默认否');
INSERT INTO `sys_dict_data` VALUES (14, 1, '通知', '1', 'sys_notice_type', NULL, 'warning', 'Y', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '通知');
INSERT INTO `sys_dict_data` VALUES (15, 2, '公告', '2', 'sys_notice_type', NULL, 'success', 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '公告');
INSERT INTO `sys_dict_data` VALUES (16, 1, '正常', '0', 'sys_notice_status', NULL, 'primary', 'Y', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (17, 2, '关闭', '1', 'sys_notice_status', NULL, 'danger', 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '关闭状态');
INSERT INTO `sys_dict_data` VALUES (18, 1, '新增', '1', 'sys_oper_type', NULL, 'info', 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '新增操作');
INSERT INTO `sys_dict_data` VALUES (19, 2, '修改', '2', 'sys_oper_type', NULL, 'info', 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '修改操作');
INSERT INTO `sys_dict_data` VALUES (20, 3, '删除', '3', 'sys_oper_type', NULL, 'danger', 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '删除操作');
INSERT INTO `sys_dict_data` VALUES (21, 4, '授权', '4', 'sys_oper_type', NULL, 'primary', 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '授权操作');
INSERT INTO `sys_dict_data` VALUES (22, 5, '导出', '5', 'sys_oper_type', NULL, 'warning', 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '导出操作');
INSERT INTO `sys_dict_data` VALUES (23, 6, '导入', '6', 'sys_oper_type', NULL, 'warning', 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '导入操作');
INSERT INTO `sys_dict_data` VALUES (24, 7, '强退', '7', 'sys_oper_type', NULL, 'danger', 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '强退操作');
INSERT INTO `sys_dict_data` VALUES (25, 8, '生成代码', '8', 'sys_oper_type', NULL, 'warning', 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '生成操作');
INSERT INTO `sys_dict_data` VALUES (26, 9, '清空数据', '9', 'sys_oper_type', NULL, 'danger', 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '清空操作');
INSERT INTO `sys_dict_data` VALUES (27, 1, '成功', '0', 'sys_common_status', NULL, 'primary', 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (28, 2, '失败', '1', 'sys_common_status', NULL, 'danger', 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (1600, 1, '复核中', '4', 'CONTRACT_REAUDIT_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (1601, 1, '复核不通过', '5', 'CONTRACT_REAUDIT_STATUS', NULL, 'danger', 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-10-12 00:19:33', NULL);
INSERT INTO `sys_dict_data` VALUES (1602, 1, '复核通过', '6', 'CONTRACT_REAUDIT_STATUS', NULL, 'success', 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-10-12 00:19:26', NULL);
INSERT INTO `sys_dict_data` VALUES (1800, 1, '文本', '1', 'APPROVE_ORDER_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (1801, 1, '创建时间', '2', 'APPROVE_ORDER_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (1802, 1, '流水号（按年重置）', '3', 'APPROVE_ORDER_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (1803, 1, '流水号（按月重置）', '4', 'APPROVE_ORDER_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (1804, 1, '流水号（按日重置）', '5', 'APPROVE_ORDER_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (1805, 1, '发起审批部门编号', '8', 'APPROVE_ORDER_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-09-28 20:17:22', NULL);
INSERT INTO `sys_dict_data` VALUES (2000, 1, '绝密', '1', 'SECRET_LEVEL', NULL, 'danger', 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-08-02 16:48:44', NULL);
INSERT INTO `sys_dict_data` VALUES (2001, 1, '机密', '2', 'SECRET_LEVEL', NULL, 'warning', 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-08-02 16:48:54', NULL);
INSERT INTO `sys_dict_data` VALUES (2002, 1, '秘密', '3', 'SECRET_LEVEL', NULL, 'primary', 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-08-03 11:47:03', NULL);
INSERT INTO `sys_dict_data` VALUES (2003, 1, '一般', '4', 'SECRET_LEVEL', NULL, 'success', 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-08-02 16:49:14', NULL);
INSERT INTO `sys_dict_data` VALUES (2900, 1, '拟定中', '0', 'CONTRACT_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (2901, 1, '已作废', '2', 'CONTRACT_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (2902, 1, '审批中', '3', 'CONTRACT_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (2903, 1, '待签署', '4', 'CONTRACT_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (2904, 1, '已签署', '5', 'CONTRACT_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (2905, 1, '履行中', '6', 'CONTRACT_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (2906, 1, '中止', '7', 'CONTRACT_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (2907, 1, '已结束', '8', 'CONTRACT_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (3000, 1, '租户级', '0', 'LEVEL_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (3001, 1, '用户级', '1', 'LEVEL_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (3300, 1, '合同变更', '1', 'CONTRACT_CHANGE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (3301, 1, '合同中止', '2', 'CONTRACT_CHANGE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (3302, 1, '合同终止', '3', 'CONTRACT_CHANGE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (3303, 1, '合同解除', '4', 'CONTRACT_CHANGE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (3400, 1, '无纠纷状态', '0', 'DISPUTE_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (3401, 1, '有纠纷状态', '1', 'DISPUTE_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (4200, 1, '公章', '0', 'SEAL_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (4201, 1, '财务专用章', '1', 'SEAL_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', 'zxcmAdmin', '2023-09-08 17:07:46', NULL);
INSERT INTO `sys_dict_data` VALUES (4202, 1, '法人章', '2', 'SEAL_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (4203, 1, '合同专用章', '3', 'SEAL_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (4204, 1, '发票专用章', '4', 'SEAL_TYPE', NULL, NULL, 'N', '1', 'admin', '2022-07-07 19:54:34', 'zxcmAdmin', '2023-09-08 17:08:40', NULL);
INSERT INTO `sys_dict_data` VALUES (4400, 1, '留言', '1', 'TASK_MESSAGE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (4401, 1, '上传附件', '2', 'TASK_MESSAGE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (4402, 1, '任务指派', '3', 'TASK_MESSAGE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (4500, 1, '未完成', '1', 'TASK_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-08-09 16:36:46', NULL);
INSERT INTO `sys_dict_data` VALUES (4501, 2, '已完成', '2', 'TASK_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-08-09 16:44:04', NULL);
INSERT INTO `sys_dict_data` VALUES (4502, 0, '预建', '0', 'TASK_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-08-09 16:43:50', NULL);
INSERT INTO `sys_dict_data` VALUES (4503, 3, '已关闭', '3', 'TASK_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-08-09 16:44:13', NULL);
INSERT INTO `sys_dict_data` VALUES (4504, 4, '挂起', '4', 'TASK_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-08-09 16:44:19', NULL);
INSERT INTO `sys_dict_data` VALUES (4600, 1, '-', '0', 'CONTRACT_REVIEW_STATUS', NULL, 'default', 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-08-19 17:28:54', NULL);
INSERT INTO `sys_dict_data` VALUES (4601, 1, '协同中', '1', 'CONTRACT_REVIEW_STATUS', 'el-icon-s-custom text-info', 'default', 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-08-19 17:27:24', NULL);
INSERT INTO `sys_dict_data` VALUES (4602, 1, '已协同', '2', 'CONTRACT_REVIEW_STATUS', 'el-icon-lock text-success', 'default', 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-08-19 17:29:10', NULL);
INSERT INTO `sys_dict_data` VALUES (6000, 1, '文本', '1', 'CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (6001, 1, '创建时间', '2', 'CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (6002, 1, '流水号（按年重置）', '3', 'CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (6003, 1, '流水号（按月重置）', '4', 'CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (6004, 1, '流水号（按日重置）', '5', 'CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (6005, 1, '合同类型编号', '6', 'CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (6006, 1, '起草部门编号', '8', 'CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (6600, 1, '未归档', '0', 'CONTRACT_FILING_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (6601, 1, '待归档', '1', 'CONTRACT_FILING_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (6602, 1, '已归档', '2', 'CONTRACT_FILING_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (6800, 1, '文本', '1', 'TEMPLATE_TERM_CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (6801, 1, '创建时间', '2', 'TEMPLATE_TERM_CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (6802, 1, '流水号（按年重置）', '3', 'TEMPLATE_TERM_CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (6803, 1, '流水号（按月重置）', '4', 'TEMPLATE_TERM_CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (6804, 1, '流水号（按日重置）', '5', 'TEMPLATE_TERM_CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (7000, 1, '文本', '1', 'ARCHIVE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (7001, 1, '创建时间', '2', 'ARCHIVE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (7002, 1, '流水号（按年重置）', '3', 'ARCHIVE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (7003, 1, '流水号（按月重置）', '4', 'ARCHIVE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (7004, 1, '流水号（按日重置）', '5', 'ARCHIVE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (7400, 1, '存续', '1', 'BUSINESS_STATUS', NULL, 'primary', 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-08-19 15:41:03', NULL);
INSERT INTO `sys_dict_data` VALUES (7401, 1, '在业', '2', 'BUSINESS_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (7402, 1, '吊销', '3', 'BUSINESS_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (7403, 1, '注销', '4', 'BUSINESS_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (7404, 1, '迁入', '5', 'BUSINESS_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (7405, 1, '迁出', '6', 'BUSINESS_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (7406, 1, '停业', '7', 'BUSINESS_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (7407, 1, '结算', '8', 'BUSINESS_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (7500, 1, '我方先盖章', '1', 'CONTRACT_STAMP_ORDER', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (7501, 1, '他方先盖章', '2', 'CONTRACT_STAMP_ORDER', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (8000, 1, '文本', '1', 'TEMPLATE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (8001, 1, '创建时间', '2', 'TEMPLATE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (8002, 1, '流水号（按年重置）', '3', 'TEMPLATE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (8003, 1, '流水号（按月重置）', '4', 'TEMPLATE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (8004, 1, '流水号（按日重置）', '5', 'TEMPLATE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (8700, 1, '付款凭证', '3', 'JOB_LEAVE_MESSAGE_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (8701, 1, '发票', '4', 'JOB_LEAVE_MESSAGE_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (8702, 1, '收款凭证', '6', 'JOB_LEAVE_MESSAGE_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (8703, 1, '其他', '8', 'JOB_LEAVE_MESSAGE_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (9800, 0, '申请中', '0', 'BORROW_APPLY_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', 'zxcmAdmin', '2023-06-27 16:06:07', NULL);
INSERT INTO `sys_dict_data` VALUES (9801, 1, '通过', '1', 'BORROW_APPLY_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (9802, 1, '拒绝', '2', 'BORROW_APPLY_STATUS', NULL, 'danger', 'N', '0', 'admin', '2022-07-07 19:54:34', 'zxcmAdmin', '2023-07-07 10:27:51', NULL);
INSERT INTO `sys_dict_data` VALUES (9803, 1, '已借出', '3', 'BORROW_APPLY_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', 'zxcmAdmin', '2023-06-27 16:05:28', NULL);
INSERT INTO `sys_dict_data` VALUES (9900, 1, '付款凭证', '3', 'CONTRACT_FILING_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (9901, 1, '发票', '4', 'CONTRACT_FILING_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (9902, 1, '其他附件', '5', 'CONTRACT_FILING_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (9903, 1, '其他', '8', 'CONTRACT_FILING_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (10200, 1, '合同正文', '1', 'CONTRACT_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (10201, 1, '合同附件', '2', 'CONTRACT_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (10202, 1, '付款凭证', '3', 'CONTRACT_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (10203, 1, '发票', '4', 'CONTRACT_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (10204, 1, '其他附件', '5', 'CONTRACT_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (10205, 1, '收款凭证', '6', 'CONTRACT_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (10206, 1, '其他', '8', 'CONTRACT_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (10400, 1, '文本', '1', 'CHANGE_ORDER_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (10401, 1, '创建时间', '2', 'CHANGE_ORDER_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (10402, 1, '流水号（按年重置）', '3', 'CHANGE_ORDER_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (10403, 1, '流水号（按月重置）', '4', 'CHANGE_ORDER_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (10404, 1, '流水号（按日重置）', '5', 'CHANGE_ORDER_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (11800, 1, '否', '0', 'BOOLEAN_STATUS', NULL, 'danger', 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-12-06 11:10:36', NULL);
INSERT INTO `sys_dict_data` VALUES (11801, 1, '是', '1', 'BOOLEAN_STATUS', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12100, 1, '文本', '1', 'CONTRACT_ARCHIVE_CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12101, 1, '创建时间', '2', 'CONTRACT_ARCHIVE_CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12102, 1, '流水号（按年重置）', '3', 'CONTRACT_ARCHIVE_CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12103, 1, '流水号（按月重置）', '4', 'CONTRACT_ARCHIVE_CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12104, 1, '流水号（按日重置）', '5', 'CONTRACT_ARCHIVE_CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12105, 1, '合同类型编号', '6', 'CONTRACT_ARCHIVE_CODE_RULE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12200, 1, '奥地利先令', 'ATS', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12201, 1, '澳大利亚元', 'AUD', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12202, 1, '比利时法郎', 'BEF', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12203, 1, '加拿大元', 'CAD', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12204, 1, '瑞士法郎', 'CHF', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12205, 0, '人民币', 'CNY', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-08-04 17:53:56', NULL);
INSERT INTO `sys_dict_data` VALUES (12206, 1, '德国马克', 'DEM', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12207, 1, '西班牙比塞塔', 'ESP', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12208, 1, '欧元', 'EUR', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12209, 1, '芬兰马克', 'FIM', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12210, 1, '法国法郎', 'FRF', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12211, 1, '英镑', 'GBP', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12212, 1, '港币', 'HKD', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12213, 1, '印尼盾', 'IDR', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12214, 1, '爱尔兰镑', 'IEP', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12215, 1, '意大利里拉', 'ITL', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12216, 1, '日元', 'JPY', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12217, 1, '韩国元', 'KRW', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12218, 1, '卢森堡法郎', 'LUF', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12219, 1, '马来西亚林吉特', 'MYR', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12220, 1, '荷兰盾', 'NLG', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12221, 1, '新西兰元', 'NZD', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12222, 1, '菲律宾比索', 'PHP', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12223, 1, '葡萄牙埃斯库多', 'PTE', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12224, 1, '新加坡元', 'SGD', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12225, 1, '俄罗斯卢布', 'SUR', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12226, 1, '泰铢', 'THB', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12227, 0, '美元', 'USD', 'CONTRACT_CURRENCY', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-08-04 17:54:06', NULL);
INSERT INTO `sys_dict_data` VALUES (12300, 1, '无支无收', '0', 'CONTRACT_IN_OUT_CASH', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12301, 1, '收入类', '1', 'CONTRACT_IN_OUT_CASH', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (12302, 1, '支出类', '2', 'CONTRACT_IN_OUT_CASH', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (13000, 1, '企业', '0', 'PARTNER_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (13001, 1, '个人', '1', 'PARTNER_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (13600, 1, '文本', '1', 'INPUT_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (13601, 1, '下拉框（单选）', '2', 'INPUT_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (13602, 1, '单选框', '3', 'INPUT_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (13603, 1, '多选框', '4', 'INPUT_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (13604, 1, '日期控件', '5', 'INPUT_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (13605, 1, '下拉框（多选）', '6', 'INPUT_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (13606, 1, '长文本', '7', 'INPUT_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (13607, 1, '列表控件', '8', 'INPUT_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (13608, 1, '整型', '9', 'INPUT_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (13609, 1, '浮点型', 'a', 'INPUT_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (18700, 1, '付款凭证', '3', 'TASK_MESSAGE_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (18701, 1, '发票', '4', 'TASK_MESSAGE_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (18702, 1, '收款凭证', '6', 'TASK_MESSAGE_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (18703, 1, '其他', '8', 'TASK_MESSAGE_FILE_TYPE', NULL, NULL, 'N', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (1545621616212701186, 0, '1年', '1', 'tenant_buy_time', NULL, 'default', 'N', '0', 'admin', '2022-07-09 12:11:24', 'admin', '2022-07-09 12:15:03', NULL);
INSERT INTO `sys_dict_data` VALUES (1545622822322565122, 0, '100年', '1200', 'tenant_buy_time', NULL, 'default', 'N', '0', 'admin', '2022-07-09 12:16:12', 'admin', '2022-07-09 12:16:12', NULL);
INSERT INTO `sys_dict_data` VALUES (1549694851979300865, 0, '实体印章', '1', 'SEAL_FORM', NULL, 'primary', NULL, '0', 'admin', '2022-07-20 17:56:59', 'admin', '2022-07-20 17:56:59', NULL);
INSERT INTO `sys_dict_data` VALUES (1550376118522245121, 0, '短信', '1', 'notify_type', NULL, 'default', NULL, '0', 'admin', '2022-07-22 15:04:05', 'admin', '2022-07-22 15:04:05', NULL);
INSERT INTO `sys_dict_data` VALUES (1550376172901396481, 0, '邮件', '2', 'notify_type', NULL, 'default', NULL, '0', 'admin', '2022-07-22 15:04:18', 'admin', '2022-07-23 10:00:30', NULL);
INSERT INTO `sys_dict_data` VALUES (1550376320104689666, 0, '微信', '3', 'notify_type', NULL, 'default', NULL, '0', 'admin', '2022-07-22 15:04:53', 'admin', '2022-07-22 15:04:53', NULL);
INSERT INTO `sys_dict_data` VALUES (1550662159753928705, 0, '系统消息', '4', 'notify_type', NULL, 'default', NULL, '0', 'admin', '2022-07-23 10:00:43', 'admin', '2022-07-23 10:00:43', NULL);
INSERT INTO `sys_dict_data` VALUES (1551106633449164802, 1, '收款任务', '1', 'CONF_TASK_TYPE', NULL, 'default', NULL, '0', 'admin', '2022-07-24 15:26:54', 'admin', '2022-07-24 15:26:54', NULL);
INSERT INTO `sys_dict_data` VALUES (1551106717519794178, 2, '付款任务', '2', 'CONF_TASK_TYPE', NULL, 'default', NULL, '0', 'admin', '2022-07-24 15:27:14', 'admin', '2022-07-24 15:27:14', NULL);
INSERT INTO `sys_dict_data` VALUES (1551106761199276033, 3, '其他任务', '3', 'CONF_TASK_TYPE', NULL, 'default', NULL, '0', 'admin', '2022-07-24 15:27:24', 'admin', '2022-07-24 15:27:24', NULL);
INSERT INTO `sys_dict_data` VALUES (1551106878337798145, 0, '前', '0', 'CONF_OVERDUE_REMIND_TYPE', NULL, 'default', NULL, '0', 'admin', '2022-07-24 15:27:52', 'admin', '2022-07-24 15:27:52', NULL);
INSERT INTO `sys_dict_data` VALUES (1551106922633842690, 1, '后', '1', 'CONF_OVERDUE_REMIND_TYPE', NULL, 'default', NULL, '0', 'admin', '2022-07-24 15:28:03', 'admin', '2022-07-24 15:28:03', NULL);
INSERT INTO `sys_dict_data` VALUES (1555181721584570370, 0, '可用', '0', 'USE_STATUS', NULL, 'default', NULL, '0', 'admin', '2022-08-04 21:19:50', 'admin', '2022-08-04 21:19:50', NULL);
INSERT INTO `sys_dict_data` VALUES (1555181771102523394, 1, '不可用', '1', 'USE_STATUS', NULL, 'default', NULL, '0', 'admin', '2022-08-04 21:20:02', 'admin', '2022-08-04 21:21:34', NULL);
INSERT INTO `sys_dict_data` VALUES (1561251012264427521, 1, '是', '1', 'TEMPLATE_LINKTEMPLATETYPE_ENUMS', NULL, 'default', NULL, '0', 'admin', '2022-08-21 15:17:02', 'admin', '2022-08-21 15:17:02', NULL);
INSERT INTO `sys_dict_data` VALUES (1561251051741216769, 0, '否', '0', 'TEMPLATE_LINKTEMPLATETYPE_ENUMS', NULL, 'default', NULL, '0', 'admin', '2022-08-21 15:17:12', 'admin', '2022-08-21 15:17:12', NULL);
INSERT INTO `sys_dict_data` VALUES (1574437791989489665, 0, '待签署', '1', 'CONTRACT_SEAL_STATUS', NULL, 'primary', NULL, '0', 'admin', '2022-09-27 00:36:35', 'admin', '2022-09-27 00:37:26', NULL);
INSERT INTO `sys_dict_data` VALUES (1574437870439751681, 0, '确认签署', '2', 'CONTRACT_SEAL_STATUS', NULL, 'success', NULL, '0', 'admin', '2022-09-27 00:36:54', 'admin', '2022-09-27 00:36:54', NULL);
INSERT INTO `sys_dict_data` VALUES (1574437945803005954, 0, '拒绝签署', '3', 'CONTRACT_SEAL_STATUS', NULL, 'danger', NULL, '0', 'admin', '2022-09-27 00:37:12', 'admin', '2022-09-27 00:37:18', NULL);
INSERT INTO `sys_dict_data` VALUES (1578698668741636098, 0, '合同用印', '0', 'APPLY_TYPE', NULL, 'primary', NULL, '0', 'admin', '2022-10-08 18:47:48', 'admin', '2022-10-08 18:54:39', NULL);
INSERT INTO `sys_dict_data` VALUES (1578698721875079170, 0, '变更用印', '1', 'APPLY_TYPE', NULL, 'warning', NULL, '0', 'admin', '2022-10-08 18:48:00', 'admin', '2022-10-08 18:54:52', NULL);
INSERT INTO `sys_dict_data` VALUES (1660564909259243521, 0, '胜诉', 'v', 'CASE_RESULT', NULL, 'default', NULL, '0', 'zxcmAdmin', '2023-05-22 16:35:01', 'zxcmAdmin', '2023-05-22 16:35:01', NULL);
INSERT INTO `sys_dict_data` VALUES (1660564976988864513, 1, '败诉', 'f', 'CASE_RESULT', NULL, 'default', NULL, '0', 'zxcmAdmin', '2023-05-22 16:35:17', 'zxcmAdmin', '2023-05-22 16:35:17', NULL);
INSERT INTO `sys_dict_data` VALUES (1673589502104637441, 0, '在线借阅', '1', 'BORROW_TYPE', NULL, 'default', NULL, '0', 'zxcmAdmin', '2023-06-27 15:10:06', 'zxcmAdmin', '2023-06-27 15:10:06', NULL);
INSERT INTO `sys_dict_data` VALUES (1673589571264516097, 0, '合同原件借阅', '2', 'BORROW_TYPE', NULL, 'default', NULL, '0', 'zxcmAdmin', '2023-06-27 15:10:22', 'zxcmAdmin', '2023-06-27 15:10:22', NULL);
INSERT INTO `sys_dict_data` VALUES (1673603707968954369, 4, '已归还', '4', 'BORROW_APPLY_STATUS', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2023-06-27 16:06:33', 'zxcmAdmin', '2023-06-27 16:06:44', NULL);
INSERT INTO `sys_dict_data` VALUES (1674249037848813569, 0, '增值税专用发票', 'special', 'INVOICE_TYPE', NULL, 'default', NULL, '0', 'zxcmAdmin', '2023-06-29 10:50:51', 'zxcmAdmin', '2023-06-29 10:50:51', NULL);
INSERT INTO `sys_dict_data` VALUES (1674265896253956098, 1, '增值税普通发票', 'normal', 'INVOICE_TYPE', NULL, 'default', NULL, '0', 'zxcmAdmin', '2023-06-29 11:57:51', 'zxcmAdmin', '2023-10-09 14:28:28', NULL);
INSERT INTO `sys_dict_data` VALUES (1681917342004817921, 0, '公司', 'company', 'dept_type', NULL, 'default', NULL, '0', 'zxcmAdmin', '2023-07-20 14:41:58', 'zxcmAdmin', '2023-07-20 14:41:58', NULL);
INSERT INTO `sys_dict_data` VALUES (1681917388616118273, 1, '部门', 'dept', 'dept_type', NULL, 'default', NULL, '0', 'zxcmAdmin', '2023-07-20 14:42:09', 'zxcmAdmin', '2023-07-20 14:42:20', NULL);
INSERT INTO `sys_dict_data` VALUES (1681918505257283586, 2, '子部门', 'childDept', 'dept_type', '', 'default', NULL, '0', 'zxcmAdmin', '2023-07-20 14:46:35', 'zxcmAdmin', '2023-07-20 14:46:35', NULL);
INSERT INTO `sys_dict_data` VALUES (1686567215018876930, 1, '第一个主体编号', 'subject', 'CODE_RULE_TYPE', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2023-08-02 10:38:54', 'zxcmAdmin', '2023-08-02 10:39:01', NULL);
INSERT INTO `sys_dict_data` VALUES (1686567524730478594, 1, '创建日期（年月）', 'time-yyMM', 'CODE_RULE_TYPE', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2023-08-02 10:40:07', 'zxcmAdmin', '2023-08-02 10:40:07', NULL);
INSERT INTO `sys_dict_data` VALUES (1689573804827070465, 0, '他人拒绝签署', '4', 'CONTRACT_SEAL_STATUS', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2023-08-10 17:46:00', 'zxcmAdmin', '2023-08-10 17:46:00', NULL);
INSERT INTO `sys_dict_data` VALUES (1694574534388109313, 0, '否', '0', 'FOREVER', NULL, 'default', NULL, '0', 'zxcmAdmin', '2023-08-24 12:57:07', 'zxcmAdmin', '2023-08-24 12:57:07', NULL);
INSERT INTO `sys_dict_data` VALUES (1694574571893575681, 0, '是', '1', 'FOREVER', NULL, 'default', NULL, '0', 'zxcmAdmin', '2023-08-24 12:57:16', 'zxcmAdmin', '2023-08-24 12:57:16', NULL);
INSERT INTO `sys_dict_data` VALUES (1711267415899262978, 2, '无', 'none', 'INVOICE_TYPE', NULL, 'default', NULL, '0', 'zxcmAdmin', '2023-10-09 14:28:40', 'zxcmAdmin', '2023-10-09 14:28:40', NULL);
INSERT INTO `sys_dict_data` VALUES (1805148196234899457, 0, '文本', '1', 'SUB_CODE_RULE_TYPE', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2024-06-24 15:57:23', 'zxcmAdmin', '2024-06-24 15:57:23', NULL);
INSERT INTO `sys_dict_data` VALUES (1805148590457532418, 1, '流水号（不重置）', 'number', 'SUB_CODE_RULE_TYPE', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2024-06-24 15:58:57', 'zxcmAdmin', '2024-06-24 16:03:59', NULL);
INSERT INTO `sys_dict_data` VALUES (1805152525540962306, 0, '主合同编号', 'relateCode', 'SUB_CODE_RULE_TYPE', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2024-06-24 16:14:35', 'zxcmAdmin', '2024-06-24 16:14:56', NULL);
INSERT INTO `sys_dict_data` VALUES (1805153124336578561, 0, '主合同编号', 'relateCode', 'SA_CODE_RULE_TYPE', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2024-06-24 16:16:58', 'zxcmAdmin', '2024-06-24 16:16:58', NULL);
INSERT INTO `sys_dict_data` VALUES (1805153162420858882, 0, '文本', '1', 'SA_CODE_RULE_TYPE', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2024-06-24 16:17:07', 'zxcmAdmin', '2024-06-24 16:17:07', NULL);
INSERT INTO `sys_dict_data` VALUES (1805153483465469953, 0, '流水号（不重置）', 'number', 'SA_CODE_RULE_TYPE', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2024-06-24 16:18:23', 'zxcmAdmin', '2024-06-24 16:18:23', NULL);
INSERT INTO `sys_dict_data` VALUES (1805484411245154306, 0, '主合同', 'main', 'relate_type', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2024-06-25 14:13:23', 'zxcmAdmin', '2024-06-25 14:14:14', NULL);
INSERT INTO `sys_dict_data` VALUES (1805484504690053121, 0, '子合同', 'sub', 'relate_type', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2024-06-25 14:13:45', 'zxcmAdmin', '2024-06-25 14:13:45', NULL);
INSERT INTO `sys_dict_data` VALUES (1805484997432692738, 0, '补充协议', 'sp', 'relate_type', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2024-06-25 14:15:42', 'zxcmAdmin', '2024-06-25 14:15:42', NULL);
INSERT INTO `sys_dict_data` VALUES (1810575506857541634, 0, '固定期限', 'fixed', 'end_time_type', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2024-07-09 15:23:34', 'zxcmAdmin', '2024-07-09 15:23:34', NULL);
INSERT INTO `sys_dict_data` VALUES (1810575604928757762, 0, '无固定期限', 'open', 'end_time_type', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2024-07-09 15:23:58', 'zxcmAdmin', '2024-07-09 15:23:58', NULL);
INSERT INTO `sys_dict_data` VALUES (1816688595004817410, 2, '正常', 'normal', 'BUSINESS_STATUS', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2024-07-26 12:14:48', 'zxcmAdmin', '2024-07-26 12:14:58', NULL);
INSERT INTO `sys_dict_data` VALUES (1818282821055823873, 0, '已续约', '2', 'renewed_status', NULL, 'default', NULL, '0', 'zxcmAdmin', '2024-07-30 21:49:41', 'zxcmAdmin', '2024-07-30 21:49:41', NULL);
INSERT INTO `sys_dict_data` VALUES (1818282927092023297, 1, '不续约', '3', 'renewed_status', NULL, 'default', NULL, '0', 'zxcmAdmin', '2024-07-30 21:50:07', 'zxcmAdmin', '2024-07-30 21:50:07', NULL);
INSERT INTO `sys_dict_data` VALUES (1822820285997666306, 0, '团体', '2', 'PARTNER_TYPE', NULL, 'primary', NULL, '0', 'zxcmAdmin', '2024-08-12 10:19:57', 'zxcmAdmin', '2024-08-12 10:19:57', NULL);

-- ----------------------------
-- Table structure for sys_dict_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_type`;
CREATE TABLE `sys_dict_type`  (
  `DICT_ID` decimal(20, 0) NOT NULL COMMENT '字典主键',
  `DICT_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '字典名称',
  `DICT_TYPE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '字典类型',
  `STATUS` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '状态（0正常 1停用）',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `REMARK` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  PRIMARY KEY (`DICT_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '字典类型表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO `sys_dict_type` VALUES (1, '用户性别', 'sys_user_sex', '0', 'admin', '2022-07-07 19:54:34', 'admin', '2022-10-07 09:25:03', '用户性别列表');
INSERT INTO `sys_dict_type` VALUES (2, '菜单状态', 'sys_show_hide', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '菜单状态列表');
INSERT INTO `sys_dict_type` VALUES (3, '系统开关', 'sys_normal_disable', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '系统开关列表');
INSERT INTO `sys_dict_type` VALUES (6, '系统是否', 'sys_yes_no', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '系统是否列表');
INSERT INTO `sys_dict_type` VALUES (7, '通知类型', 'sys_notice_type', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '通知类型列表');
INSERT INTO `sys_dict_type` VALUES (8, '通知状态', 'sys_notice_status', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '通知状态列表');
INSERT INTO `sys_dict_type` VALUES (9, '操作类型', 'sys_oper_type', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '操作类型列表');
INSERT INTO `sys_dict_type` VALUES (10, '系统状态', 'sys_common_status', '0', 'admin', '2022-07-07 19:54:34', NULL, NULL, '登录状态列表');
INSERT INTO `sys_dict_type` VALUES (115, '合同复核状态', 'CONTRACT_REAUDIT_STATUS', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (117, '流程单编码规则', 'APPROVE_ORDER_RULE_TYPE', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (119, '合同密级', 'SECRET_LEVEL', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-19 15:52:16', NULL);
INSERT INTO `sys_dict_type` VALUES (128, '合同状态', 'CONTRACT_STATUS', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (129, '纠纷状态', 'DISPUTE_STATUS', '0', 'admin', NULL, 'admin', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (132, '合同变更类型', 'CONTRACT_CHANGE_TYPE', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (141, '印章分类', 'SEAL_TYPE', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (143, '任务留言类型', 'TASK_MESSAGE_TYPE', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (144, '任务状态', 'TASK_STATUS', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (145, '合同协同状态', 'CONTRACT_REVIEW_STATUS', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (159, '合同编号规则', 'CODE_RULE_TYPE', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (167, '条款编号规则', 'TEMPLATE_TERM_CODE_RULE_TYPE', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (169, '档案编号生成规则', 'ARCHIVE_RULE_TYPE', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (173, '经营状态', 'BUSINESS_STATUS', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (174, '合同盖章顺序', 'CONTRACT_STAMP_ORDER', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (179, '模板编号规则', 'TEMPLATE_RULE_TYPE', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (186, '留言文件类型', 'TASK_MESSAGE_FILE_TYPE', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (197, 'BORROW_APPLY_STATUS', 'BORROW_APPLY_STATUS', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (203, '变更单编号规则', 'CHANGE_ORDER_RULE_TYPE', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (217, 'BOOLEAN_STATUS', 'BOOLEAN_STATUS', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (220, '合同归档编号规则', 'CONTRACT_ARCHIVE_CODE_RULE_TYPE', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (221, '币种', 'CONTRACT_CURRENCY', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-08-04 17:53:27', NULL);
INSERT INTO `sys_dict_type` VALUES (222, '收支类型', 'CONTRACT_IN_OUT_CASH', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (229, '合作方类型', 'PARTNER_TYPE', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (235, '元素类型', 'INPUT_TYPE', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (1545621472247410690, '租户购买时长', 'tenant_buy_time', '0', 'admin', '2022-07-09 12:10:50', 'admin', '2022-07-09 12:10:50', NULL);
INSERT INTO `sys_dict_type` VALUES (1549694558717759489, '印章形态', 'SEAL_FORM', '0', 'admin', '2022-07-20 17:55:49', 'admin', '2022-07-20 17:55:49', NULL);
INSERT INTO `sys_dict_type` VALUES (1550375374297526273, '消息通知类型', 'notify_type', '0', 'admin', '2022-07-22 15:01:08', 'admin', '2022-07-22 15:01:08', NULL);
INSERT INTO `sys_dict_type` VALUES (1551105888012292098, '任务类型', 'CONF_TASK_TYPE', '0', 'admin', '2022-07-24 15:23:56', 'admin', '2022-07-24 15:23:56', '任务类型');
INSERT INTO `sys_dict_type` VALUES (1551106283518382081, '超期提醒类型', 'CONF_OVERDUE_REMIND_TYPE', '0', 'admin', '2022-07-24 15:25:30', 'admin', '2022-07-24 15:25:30', '超期提醒类型');
INSERT INTO `sys_dict_type` VALUES (1555181637732044802, '可用状态', 'USE_STATUS', '0', 'admin', '2022-08-04 21:19:30', 'admin', '2022-08-04 21:19:30', '0可用\n1不可用');
INSERT INTO `sys_dict_type` VALUES (1561250819607461889, '是否为关联模板', 'TEMPLATE_LINKTEMPLATETYPE_ENUMS', '0', 'admin', '2022-08-21 15:16:16', 'admin', '2022-08-23 16:36:33', '是否为关联模板');
INSERT INTO `sys_dict_type` VALUES (1574437585243856897, '印章签署状态', 'CONTRACT_SEAL_STATUS', '0', 'admin', '2022-09-27 00:35:46', 'admin', '2022-09-27 00:35:46', NULL);
INSERT INTO `sys_dict_type` VALUES (1578698506648563714, '用印申请类型', 'APPLY_TYPE', '0', 'admin', '2022-10-08 18:47:09', 'admin', '2022-10-08 18:47:09', NULL);
INSERT INTO `sys_dict_type` VALUES (1660564446082252801, '判决结果', 'CASE_RESULT', '0', 'zxcmAdmin', '2023-05-22 16:33:10', 'zxcmAdmin', '2023-05-22 16:33:10', NULL);
INSERT INTO `sys_dict_type` VALUES (1673589305953816578, '借阅类型', 'BORROW_TYPE', '0', 'zxcmAdmin', '2023-06-27 15:09:19', 'zxcmAdmin', '2023-06-27 15:09:19', NULL);
INSERT INTO `sys_dict_type` VALUES (1674248514223513601, '开票类型', 'INVOICE_TYPE', '0', 'zxcmAdmin', '2023-06-29 10:48:46', 'zxcmAdmin', '2023-06-29 10:48:46', NULL);
INSERT INTO `sys_dict_type` VALUES (1681917280747008001, '部门类型', 'dept_type', '0', 'zxcmAdmin', '2023-07-20 14:41:43', 'zxcmAdmin', '2023-07-20 14:41:43', NULL);
INSERT INTO `sys_dict_type` VALUES (1694574207219814402, '是否永久', 'FOREVER', '0', 'zxcmAdmin', '2023-08-24 12:55:49', 'zxcmAdmin', '2023-08-24 12:55:49', NULL);
INSERT INTO `sys_dict_type` VALUES (1805145721830420482, '子合同编号规则', 'SUB_CODE_RULE_TYPE', '0', 'zxcmAdmin', '2024-06-24 15:47:33', 'zxcmAdmin', '2024-06-24 15:47:33', NULL);
INSERT INTO `sys_dict_type` VALUES (1805147145976983553, '补充协议编号规则', 'SA_CODE_RULE_TYPE', '0', 'zxcmAdmin', '2024-06-24 15:53:12', 'zxcmAdmin', '2024-06-24 15:53:12', NULL);
INSERT INTO `sys_dict_type` VALUES (1805484295545278465, '合同关联分类', 'relate_type', '0', 'zxcmAdmin', '2024-06-25 14:12:55', 'zxcmAdmin', '2024-06-25 14:12:55', NULL);
INSERT INTO `sys_dict_type` VALUES (1810574055880015873, '合同截止时间类型', 'end_time_type', '0', 'zxcmAdmin', '2024-07-09 15:17:48', 'zxcmAdmin', '2024-07-09 15:17:48', NULL);
INSERT INTO `sys_dict_type` VALUES (1818282700394086402, '续约状态', 'renewed_status', '0', 'zxcmAdmin', '2024-07-30 21:49:12', 'zxcmAdmin', '2024-07-30 21:49:12', NULL);

-- ----------------------------
-- Table structure for sys_err_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_err_log`;
CREATE TABLE `sys_err_log`  (
  `ID` decimal(65, 30) NOT NULL COMMENT '日志id',
  `CLASS_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '类名称',
  `METHOD_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '方法名称',
  `EXCEPTION_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '异常类型',
  `ERR_MSG` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '错误信息',
  `STACK_TRACE` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '异常堆栈信息',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `TENANT_ID` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '错误日志' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_err_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_logininfor
-- ----------------------------
DROP TABLE IF EXISTS `sys_logininfor`;
CREATE TABLE `sys_logininfor`  (
  `INFO_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '访问ID',
  `USER_NAME` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户账号',
  `IPADDR` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '登录IP地址',
  `LOGIN_LOCATION` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '登录地点',
  `BROWSER` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '浏览器类型',
  `OS` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '操作系统',
  `STATUS` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '登录状态（0成功 1失败）',
  `MSG` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '提示消息',
  `LOGIN_TIME` datetime(0) NULL DEFAULT NULL COMMENT '访问时间',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '系统访问记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `MENU_ID` decimal(20, 0) NOT NULL COMMENT '菜单ID',
  `MENU_NAME` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '菜单名称',
  `PARENT_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '父菜单ID',
  `ORDER_NUM` decimal(11, 0) NULL DEFAULT NULL COMMENT '显示顺序',
  `PATH` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '路由地址',
  `COMPONENT` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '组件路径',
  `QUERY_PARAM` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '路由参数',
  `IS_FRAME` decimal(11, 0) NULL DEFAULT NULL COMMENT '是否为外链（0是 1否）',
  `IS_CACHE` decimal(11, 0) NULL DEFAULT NULL COMMENT '是否缓存（0缓存 1不缓存）',
  `MENU_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '菜单类型（M目录 C菜单 F按钮）',
  `VISIBLE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '菜单状态（0显示 1隐藏）',
  `STATUS` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '菜单状态（0正常 1停用）',
  `PERMS` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '权限标识',
  `ICON` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '菜单图标',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `REMARK` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_FLAG` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户菜单（0租户 1管理 2：租户+管理）',
  PRIMARY KEY (`MENU_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '菜单权限表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, '开发管理', 0, 27, 'system', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'system', 'admin', '2022-07-07 19:54:31', 'admin', '2022-11-26 19:08:44', '系统管理目录', '1');
INSERT INTO `sys_menu` VALUES (2, '系统监控', 1, 28, 'monitor', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'monitor', 'admin', '2022-07-07 19:54:31', 'admin', '2022-10-20 11:12:59', '系统监控目录', '2');
INSERT INTO `sys_menu` VALUES (3, '系统工具', 1, 29, 'tool', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'tool', 'admin', '2022-07-07 19:54:31', 'zxcmAdmin', '2023-07-31 21:44:45', '系统工具目录', '2');
INSERT INTO `sys_menu` VALUES (100, '用户管理', 1578230801211191297, 1, 'user', 'system/user/index', NULL, 1, 0, 'C', '0', '0', 'system:user:list', '#', 'admin', '2022-07-07 19:54:31', 'admin', '2022-11-26 18:23:40', '用户管理菜单', '2');
INSERT INTO `sys_menu` VALUES (101, '角色管理', 1578230801211191297, 12, 'role', 'system/role/index', NULL, 1, 0, 'C', '0', '0', 'system:role:list', '#', 'admin', '2022-07-07 19:54:31', 'zxcmAdmin', '2024-04-22 12:27:37', '角色管理菜单', '2');
INSERT INTO `sys_menu` VALUES (102, '菜单管理', 1, 13, 'menu', 'system/menu/index', NULL, 1, 0, 'C', '0', '0', 'system:menu:list', 'tree-table', 'admin', '2022-07-07 19:54:31', 'admin', '2022-07-22 15:25:44', '菜单管理菜单', '2');
INSERT INTO `sys_menu` VALUES (103, '部门管理', 1578230801211191297, 2, 'dept', 'system/dept/index', NULL, 1, 0, 'C', '0', '0', 'system:dept:list', '#', 'admin', '2022-07-07 19:54:31', 'admin', '2022-11-26 18:23:48', '部门管理菜单', '2');
INSERT INTO `sys_menu` VALUES (104, '岗位管理', 1578230801211191297, 3, 'post', 'system/position/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2022-07-07 19:54:31', 'zxcmAdmin', '2023-12-25 17:27:10', '岗位管理菜单', '2');
INSERT INTO `sys_menu` VALUES (105, '字典管理', 1, 16, 'dict', 'system/dict/index', NULL, 1, 0, 'C', '0', '0', 'system:dict:list', 'dict', 'admin', '2022-07-07 19:54:31', 'admin', '2022-07-22 15:26:43', '字典管理菜单', '2');
INSERT INTO `sys_menu` VALUES (106, '参数设置', 1, 17, 'config', 'system/config/index', NULL, 1, 0, 'C', '0', '0', 'system:config:list', 'edit', 'admin', '2022-07-07 19:54:31', 'zxcmAdmin', '2024-01-08 17:11:47', '参数设置菜单', '2');
INSERT INTO `sys_menu` VALUES (107, '通知公告', 1, 18, 'notice', 'system/notice/index', NULL, 1, 0, 'C', '0', '1', 'system:notice:list', 'message', 'admin', '2022-07-07 19:54:31', 'zxcmAdmin', '2023-02-23 15:54:15', '通知公告菜单', '2');
INSERT INTO `sys_menu` VALUES (108, '日志管理', 1, 19, 'log', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'log', 'admin', '2022-07-07 19:54:31', 'admin', '2022-07-22 15:27:09', '日志管理菜单', '2');
INSERT INTO `sys_menu` VALUES (109, '在线用户', 2, 1, 'online', 'monitor/online/index', NULL, 1, 0, 'C', '0', '0', 'monitor:online:list', 'online', 'admin', '2022-07-07 19:54:31', NULL, NULL, '在线用户菜单', '2');
INSERT INTO `sys_menu` VALUES (111, '数据监控', 2, 3, 'druid', 'monitor/druid/index', NULL, 1, 0, 'C', '0', '0', 'monitor:druid:list', 'druid', 'admin', '2022-07-07 19:54:31', NULL, NULL, '数据监控菜单', '2');
INSERT INTO `sys_menu` VALUES (113, '缓存监控', 2, 5, 'cache', 'monitor/cache/index', NULL, 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis', 'admin', '2022-07-07 19:54:31', NULL, NULL, '缓存监控菜单', '2');
INSERT INTO `sys_menu` VALUES (114, '表单构建', 3, 1, 'build', 'tool/build/index', NULL, 1, 0, 'C', '0', '0', 'tool:build:list', 'build', 'admin', '2022-07-07 19:54:31', NULL, NULL, '表单构建菜单', '2');
INSERT INTO `sys_menu` VALUES (115, '代码生成', 3, 2, 'gen', 'tool/gen/index', NULL, 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 'admin', '2022-07-07 19:54:31', NULL, NULL, '代码生成菜单', '2');
INSERT INTO `sys_menu` VALUES (116, '系统接口', 3, 3, 'swagger', 'tool/swagger/index', NULL, 1, 0, 'C', '0', '0', 'tool:swagger:list', 'swagger', 'admin', '2022-07-07 19:54:31', NULL, NULL, '系统接口菜单', '2');
INSERT INTO `sys_menu` VALUES (117, 'Admin监控', 2, 5, 'Admin', 'monitor/admin/index', NULL, 1, 0, 'C', '0', '0', 'monitor:admin:list', 'dashboard', 'admin', '2022-07-07 19:54:31', NULL, NULL, 'Admin监控菜单', '2');
INSERT INTO `sys_menu` VALUES (120, '任务调度中心', 2, 5, 'XxlJob', 'monitor/xxljob/index', NULL, 1, 0, 'C', '0', '0', 'monitor:xxljob:list', 'job', 'admin', '2022-07-07 19:54:31', NULL, NULL, 'Xxl-Job控制台菜单', '2');
INSERT INTO `sys_menu` VALUES (500, '操作日志', 108, 1, 'operlog', 'monitor/operlog/index', NULL, 1, 0, 'C', '0', '0', 'monitor:operlog:list', 'form', 'admin', '2022-07-07 19:54:31', NULL, NULL, '操作日志菜单', '2');
INSERT INTO `sys_menu` VALUES (501, '登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', NULL, 1, 0, 'C', '0', '0', 'monitor:logininfor:list', 'logininfor', 'admin', '2022-07-07 19:54:31', NULL, NULL, '登录日志菜单', '2');
INSERT INTO `sys_menu` VALUES (1001, '用户查询', 100, 1, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:user:query', '#', 'admin', '2022-07-07 19:54:31', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1002, '用户新增', 100, 2, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:user:add', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1003, '用户修改', 100, 3, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:user:edit', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1004, '用户删除', 100, 4, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:user:remove', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1005, '用户导出', 100, 5, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:user:export', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1006, '用户导入', 100, 6, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:user:import', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1007, '重置密码', 100, 7, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:user:resetPwd', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1008, '角色查询', 101, 1, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:role:query', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1009, '角色新增', 101, 2, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:role:add', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1010, '角色修改', 101, 3, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:role:edit', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1011, '角色删除', 101, 4, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:role:remove', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1012, '角色导出', 101, 5, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:role:export', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1013, '菜单查询', 102, 1, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:menu:query', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1014, '菜单新增', 102, 2, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:menu:add', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1015, '菜单修改', 102, 3, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1016, '菜单删除', 102, 4, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1017, '部门查询', 103, 1, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:dept:query', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1018, '部门新增', 103, 2, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:dept:add', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1019, '部门修改', 103, 3, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1020, '部门删除', 103, 4, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1026, '字典查询', 105, 1, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:dict:query', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1027, '字典新增', 105, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:dict:add', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1028, '字典修改', 105, 3, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1029, '字典删除', 105, 4, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1030, '字典导出', 105, 5, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:dict:export', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1031, '参数查询', 106, 1, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:config:query', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1032, '参数新增', 106, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:config:add', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1033, '参数修改', 106, 3, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1034, '参数删除', 106, 4, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:config:remove', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1035, '参数导出', 106, 5, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:config:export', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1036, '公告查询', 107, 1, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:notice:query', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1037, '公告新增', 107, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:notice:add', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1038, '公告修改', 107, 3, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:notice:edit', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1039, '公告删除', 107, 4, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:notice:remove', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1040, '操作查询', 500, 1, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'monitor:operlog:query', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1041, '操作删除', 500, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'monitor:operlog:remove', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1042, '日志导出', 500, 4, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'monitor:operlog:export', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1043, '登录查询', 501, 1, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'monitor:logininfor:query', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1044, '登录删除', 501, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'monitor:logininfor:remove', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1045, '日志导出', 501, 3, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'monitor:logininfor:export', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1046, '在线查询', 109, 1, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1047, '批量强退', 109, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1048, '单条强退', 109, 3, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1055, '生成查询', 115, 1, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1056, '生成修改', 115, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1057, '生成删除', 115, 3, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1058, '导入代码', 115, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1059, '预览代码', 115, 4, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1060, '生成代码', 115, 5, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 'admin', '2022-07-07 19:54:32', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1545259778488791042, '租户管理', 1545701881312309250, 10, 'tenant', 'system/tenant/index', NULL, 1, 0, 'C', '0', '0', 'system:tenant:list', 'druid', 'admin', '2022-07-08 12:13:35', 'admin', '2022-07-09 17:30:39', NULL, '1');
INSERT INTO `sys_menu` VALUES (1545613751754289154, '模块管理', 1545701881312309250, 11, 'businessModule', 'system/businessModule/index', NULL, 1, 0, 'C', '0', '0', 'system:businessModule:list', 'example', 'admin', '2022-07-09 11:40:09', 'admin', '2022-07-09 17:31:04', NULL, '1');
INSERT INTO `sys_menu` VALUES (1545701881312309250, '租户模块管理', 1, 30, 'tenant', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'component', 'admin', '2022-07-09 17:30:21', 'zxcmAdmin', '2023-06-06 10:19:04', NULL, '1');
INSERT INTO `sys_menu` VALUES (1547426806028247040, '签约主体管理', 1549293098901340162, 1, 'signingSubject', 'conf/signingSubject/index', NULL, 1, 0, 'C', '0', '0', 'conf:signingSubject:list', '#', 'admin', '2022-07-14 11:46:49', 'admin', '2022-11-24 15:45:45', '签约主体菜单', '2');
INSERT INTO `sys_menu` VALUES (1547426806028247041, '签约主体查询', 1547426806028247040, 1, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:signingSubject:query', '#', 'admin', '2022-07-14 11:46:49', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1547426806028247042, '签约主体新增', 1547426806028247040, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:signingSubject:add', '#', 'admin', '2022-07-14 11:46:49', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1547426806028247043, '签约主体修改', 1547426806028247040, 3, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:signingSubject:edit', '#', 'admin', '2022-07-14 11:46:50', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1547426806028247044, '签约主体删除', 1547426806028247040, 4, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:signingSubject:remove', '#', 'admin', '2022-07-14 11:46:50', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1547426806028247045, '签约主体导出', 1547426806028247040, 5, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:signingSubject:export', '#', 'admin', '2022-07-14 11:46:50', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1547493464285585408, '合作方管理', 0, 16, '/partner', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'peoples', 'zxcmAdmin', '2026-07-09 00:00:00', 'zxcmAdmin', '2026-07-09 00:00:00', NULL, '2');
INSERT INTO `sys_menu` VALUES (1547493464285585409, '合作方管理', 1547493464285585408, 1, 'contractCounterpart', 'conf/contractCounterpart/index', NULL, 1, 0, 'C', '0', '0', 'conf:contractCounterpart:list', '#', 'zxcmAdmin', '2026-07-09 00:00:00', 'zxcmAdmin', '2026-07-09 00:00:00', '合作方管理菜单', '2');
INSERT INTO `sys_menu` VALUES (1547493464285585410, '合作方查询', 1547493464285585409, 1, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:contractCounterpart:query', '#', 'zxcmAdmin', '2026-07-09 00:00:00', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1547493464285585411, '合作方新增', 1547493464285585409, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:contractCounterpart:add', '#', 'zxcmAdmin', '2026-07-09 00:00:00', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1547493464285585412, '合作方修改', 1547493464285585409, 3, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:contractCounterpart:edit', '#', 'zxcmAdmin', '2026-07-09 00:00:00', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1547493464285585413, '合作方删除', 1547493464285585409, 4, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:contractCounterpart:remove', '#', 'zxcmAdmin', '2026-07-09 00:00:00', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1698251987881295874, '合作方导出', 1547493464285585409, 5, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:contractCounterpart:export', '#', 'zxcmAdmin', '2026-07-09 00:00:00', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1749278632486187009, '合作方导入', 1547493464285585409, 6, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:contractCounterpart:import', '#', 'zxcmAdmin', '2026-07-09 00:00:00', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1822813460883591169, '合作方全部编辑', 1547493464285585409, 7, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:contractCounterpart:allEdit', '#', 'zxcmAdmin', '2026-07-09 00:00:00', NULL, NULL, NULL, '2');
INSERT INTO `sys_menu` VALUES (1548498944630464512, '合同类型配置', 1549293098901340162, 3, 'form', 'system/form/index', NULL, 1, 0, 'C', '0', '0', 'system:form:list', '#', 'admin', '2022-07-17 16:03:15', 'admin', '2022-11-26 18:06:16', '合同类型配置菜单', '2');
INSERT INTO `sys_menu` VALUES (1548498944630464513, '合同类型配置查询', 1548498944630464512, 1, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:form:query', '#', 'admin', '2022-07-17 16:03:15', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1548498944630464514, '合同类型配置新增', 1548498944630464512, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:form:add', '#', 'admin', '2022-07-17 16:03:15', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1548498944630464515, '合同类型配置修改', 1548498944630464512, 3, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:form:edit', '#', 'admin', '2022-07-17 16:03:15', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1548498944630464516, '合同类型配置删除', 1548498944630464512, 4, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:form:remove', '#', 'admin', '2022-07-17 16:03:15', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1548498944630464517, '合同类型配置导出', 1548498944630464512, 5, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'system:form:export', '#', 'admin', '2022-07-17 16:03:16', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1549291824622186496, '编号规则设置', 1549293098901340162, 4, 'billRule', 'conf/billRule/index', NULL, 1, 0, 'C', '0', '0', 'conf:billRule:list', '#', 'admin', '2022-07-19 15:41:37', 'admin', '2022-11-26 18:19:44', '编号规则菜单', '2');
INSERT INTO `sys_menu` VALUES (1549291824622186497, '编号规则查询', 1549291824622186496, 1, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:billRule:query', '#', 'admin', '2022-07-19 15:41:37', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1549291824622186498, '编号规则新增', 1549291824622186496, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:billRule:add', '#', 'admin', '2022-07-19 15:41:38', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1549291824622186499, '编号规则修改', 1549291824622186496, 3, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:billRule:edit', '#', 'admin', '2022-07-19 15:41:38', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1549291824622186500, '编号规则删除', 1549291824622186496, 4, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:billRule:remove', '#', 'admin', '2022-07-19 15:41:38', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1549291824622186501, '编号规则导出', 1549291824622186496, 5, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'conf:billRule:export', '#', 'admin', '2022-07-19 15:41:38', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1549293098901340162, '合同基础配置', 0, 17, 'conf', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'dict', 'admin', '2022-07-19 15:20:33', 'admin', '2022-11-26 18:01:21', NULL, '2');
INSERT INTO `sys_menu` VALUES (1550367557167640576, '消息通知', 1, 3, 'template', 'notify/template/index', NULL, 1, 0, 'C', '0', '0', 'notify:template:list', 'notice', 'admin', '2022-07-22 14:36:15', 'admin', '2022-11-26 19:21:04', '消息通知菜单', '2');
INSERT INTO `sys_menu` VALUES (1550367557171834880, '消息通知查询', 1550367557167640576, 1, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'notify:template:query', '#', 'admin', '2022-07-22 14:36:16', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1550367557171834881, '消息通知新增', 1550367557167640576, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'notify:template:add', '#', 'admin', '2022-07-22 14:36:16', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1550367557171834882, '消息通知修改', 1550367557167640576, 3, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'notify:template:edit', '#', 'admin', '2022-07-22 14:36:16', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1550367557171834883, '消息通知删除', 1550367557167640576, 4, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'notify:template:remove', '#', 'admin', '2022-07-22 14:36:16', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1550367557171834884, '消息通知导出', 1550367557167640576, 5, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'notify:template:export', '#', 'admin', '2022-07-22 14:36:16', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1550368279875579904, '消息通知记录', 1, 4, 'notifyLog', 'notify/log/index', NULL, 1, 0, 'C', '0', '0', 'notify:log:list', 'notice', 'admin', '2022-07-22 14:38:08', 'admin', '2022-11-26 19:21:20', '消息通知记录菜单', '1');
INSERT INTO `sys_menu` VALUES (1550368279875579905, '消息通知记录查询', 1550368279875579904, 1, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'notify:log:query', '#', 'admin', '2022-07-22 14:38:08', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1550368279875579906, '消息通知记录新增', 1550368279875579904, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'notify:log:add', '#', 'admin', '2022-07-22 14:38:08', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1550368279875579907, '消息通知记录修改', 1550368279875579904, 3, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'notify:log:edit', '#', 'admin', '2022-07-22 14:38:08', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1550368279875579908, '消息通知记录删除', 1550368279875579904, 4, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'notify:log:remove', '#', 'admin', '2022-07-22 14:38:08', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1550368279875579909, '消息通知记录导出', 1550368279875579904, 5, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'notify:log:export', '#', 'admin', '2022-07-22 14:38:08', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1556614064245694465, '模板管理', 0, 1, 'template', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'documentation', 'admin', '2022-08-08 20:11:28', 'admin', '2022-08-27 09:34:18', NULL, '2');
INSERT INTO `sys_menu` VALUES (1558651251795521536, '草稿箱', 1556614064245694465, 1, 'templateDrafts', 'template/templateDrafts/index', NULL, 1, 0, 'C', '0', '0', 'template:templateDrafts:list', '#', 'admin', '2022-08-14 11:10:59', 'admin', '2022-08-14 11:17:02', '草稿箱菜单', '2');
INSERT INTO `sys_menu` VALUES (1558651251795521537, '草稿箱查询', 1558651251795521536, 1, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'template:templateDrafts:query', '#', 'admin', '2022-08-14 11:10:59', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1558651251795521538, '草稿箱新增', 1558651251795521536, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'template:templateDrafts:add', '#', 'admin', '2022-08-14 11:10:59', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1558651251795521539, '草稿箱修改', 1558651251795521536, 3, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'template:templateDrafts:edit', '#', 'admin', '2022-08-14 11:10:59', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1558651251795521540, '草稿箱删除', 1558651251795521536, 4, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'template:templateDrafts:remove', '#', 'admin', '2022-08-14 11:10:59', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1558651251795521541, '草稿箱导出', 1558651251795521536, 5, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'template:templateDrafts:export', '#', 'admin', '2022-08-14 11:11:00', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1559045044382101506, '合同管理', 0, 2, 'contract', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'edit', 'admin', '2022-08-15 13:11:18', 'zxcmAdmin', '2023-12-19 15:44:18', NULL, '2');
INSERT INTO `sys_menu` VALUES (1559793561455198208, '合同草拟', 1559045044382101506, 1, 'contractDraft', 'contract/contractDraft/index', NULL, 1, 0, 'C', '0', '0', 'contract:contractDraft:list', '#', 'admin', '2022-08-17 14:54:22', 'admin', '2022-08-17 14:54:34', '合同草拟菜单', '2');
INSERT INTO `sys_menu` VALUES (1559793561455198209, '合同草拟查询', 1559793561455198208, 1, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contractDraft:query', '#', 'admin', '2022-08-17 14:54:23', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1559793561455198210, '合同草拟新增', 1559793561455198208, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contractDraft:add', '#', 'admin', '2022-08-17 14:54:23', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1559793561455198211, '合同草拟修改', 1559793561455198208, 3, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contractDraft:edit', '#', 'admin', '2022-08-17 14:54:23', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1559793561455198212, '合同草拟删除', 1559793561455198208, 4, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contractDraft:remove', '#', 'admin', '2022-08-17 14:54:23', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1559793561455198213, '合同草拟导出', 1559793561455198208, 5, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contractDraft:export', '#', 'admin', '2022-08-17 14:54:23', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1562402170240598018, '已发布列表', 1556614064245694465, 3, 'templatePublish', 'template/templatePublish/index', NULL, 1, 0, 'C', '0', '0', 'template:templatePublish:list', '#', 'admin', '2022-08-24 19:31:20', 'admin', '2022-08-24 19:33:41', NULL, '2');
INSERT INTO `sys_menu` VALUES (1562402325824110593, '已停用列表', 1556614064245694465, 5, 'templateStop', 'template/templateStop/index', NULL, 1, 0, 'C', '0', '0', 'template:templateStop:list', '#', 'admin', '2022-08-24 19:31:57', 'admin', '2022-08-24 19:35:40', NULL, '2');
INSERT INTO `sys_menu` VALUES (1562405545023741954, '已发布列表查询', 1562402170240598018, 1, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'template:templatePublish:query', NULL, 'admin', '2022-08-24 19:44:44', 'admin', '2022-08-24 19:44:44', NULL, '0');
INSERT INTO `sys_menu` VALUES (1562405723596234754, '已停用列表查询', 1562402325824110593, 1, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'template:templateStop:query', NULL, 'admin', '2022-08-24 19:45:27', 'admin', '2022-08-24 19:45:27', NULL, '0');
INSERT INTO `sys_menu` VALUES (1564207973331632128, '审批管理', 1596456294225870849, 1, 'contractAuditForm', 'workflow/todoItem/index', NULL, 1, 0, 'C', '0', '0', 'contract:contractAuditForm:list', '#', 'admin', '2022-08-29 19:06:19', 'admin', '2022-11-26 18:50:42', '合同审批单菜单', '2');
INSERT INTO `sys_menu` VALUES (1564207973331632129, '合同审批单查询', 1564207973331632128, 1, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contractAuditForm:query', '#', 'admin', '2022-08-29 19:06:19', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1564207973331632130, '合同审批单新增', 1564207973331632128, 2, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contractAuditForm:add', '#', 'admin', '2022-08-29 19:06:19', 'admin', '2022-09-02 19:16:50', NULL, NULL);
INSERT INTO `sys_menu` VALUES (1564207973331632131, '合同审批单修改', 1564207973331632128, 3, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contractAuditForm:edit', '#', 'admin', '2022-08-29 19:06:19', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1564207973331632132, '合同审批单删除', 1564207973331632128, 4, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contractAuditForm:remove', '#', 'admin', '2022-08-29 19:06:19', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1564207973331632133, '合同审批单导出', 1564207973331632128, 5, '#', NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contractAuditForm:export', '#', 'admin', '2022-08-29 19:06:19', NULL, NULL, NULL, NULL);
INSERT INTO `sys_menu` VALUES (1565272183973126145, '审签跟踪', 1559045044382101506, 3, 'contractAudit', 'contract/contractAudit/index', NULL, 1, 0, 'C', '0', '0', NULL, '#', 'admin', '2022-09-01 17:35:44', 'zxcmAdmin', '2024-04-22 09:03:45', NULL, '2');
INSERT INTO `sys_menu` VALUES (1867000000000000001, '合同台账', 1559045044382101506, 4, 'book', 'contract/book/index', NULL, 1, 0, 'C', '0', '0', 'contract:report:list', 'list', 'zxcmAdmin', '2026-07-09 00:00:00', 'zxcmAdmin', '2026-07-09 00:00:00', '合同台账菜单', '2');
INSERT INTO `sys_menu` VALUES (1565660503320301570, '合同审批权限', 1564207973331632128, 6, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contract:audit', NULL, 'admin', '2022-09-02 19:18:47', 'admin', '2022-09-02 19:18:47', NULL, '2');
INSERT INTO `sys_menu` VALUES (1567408815882313730, '合同盖章权限', 1564207973331632128, 7, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contract:seal', NULL, 'admin', '2022-09-07 15:05:57', 'admin', '2022-09-07 15:05:57', NULL, '2');
INSERT INTO `sys_menu` VALUES (1578230801211191297, '人员组织管理', 0, 18, 'deptUser', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'peoples', 'admin', '2022-10-07 11:48:39', 'admin', '2022-10-07 11:57:40', NULL, '2');
INSERT INTO `sys_menu` VALUES (1588479381096214529, '审核流程管理', 1549293098901340162, 10, 'workflow/designer', 'workflow/designer', NULL, 1, 0, 'C', '0', '0', NULL, '#', 'admin', '2022-11-04 18:32:51', 'admin', '2022-11-28 19:50:19', NULL, '2');
INSERT INTO `sys_menu` VALUES (1590618383089680385, '查询工作流任务', 1564207973331632128, 0, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'contract:workflow:query', NULL, 'admin', '2022-11-10 16:12:29', 'admin', '2022-11-10 16:12:29', NULL, '2');
INSERT INTO `sys_menu` VALUES (1596456294225870849, '合同审签', 0, 4, 'auditFlow', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'audit', 'admin', '2022-11-26 18:50:15', 'zxcmAdmin', '2024-08-07 10:13:12', NULL, '2');
INSERT INTO `sys_menu` VALUES (1630147393760608257, '草稿发布', 1558651251795521536, 1, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'template:templateDrafts:publish', NULL, 'zxcmAdmin', '2023-02-27 18:06:40', 'zxcmAdmin', '2023-02-27 18:06:40', NULL, '2');
INSERT INTO `sys_menu` VALUES (1665905413274484737, '停用模板', 1562402170240598018, 2, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'template:templatePublish:stop', NULL, 'zxcmAdmin', '2023-06-06 10:16:16', 'zxcmAdmin', '2023-06-06 10:16:16', NULL, '2');
INSERT INTO `sys_menu` VALUES (1665905895388758018, '重新发布', 1562402325824110593, 1, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'template:templateStop:rePublish', NULL, 'zxcmAdmin', '2023-06-06 10:18:11', 'zxcmAdmin', '2023-06-06 10:18:11', NULL, '2');
INSERT INTO `sys_menu` VALUES (1665905993518694402, '编辑', 1562402325824110593, 3, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'template:templateStop:edit', NULL, 'zxcmAdmin', '2023-06-06 10:18:35', 'zxcmAdmin', '2023-06-06 10:18:35', NULL, '2');
INSERT INTO `sys_menu` VALUES (1683382134053142529, '合同跟踪', 1565272183973126145, 1, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contractDraft:trace', NULL, 'zxcmAdmin', '2023-07-24 15:42:31', 'zxcmAdmin', '2023-08-12 12:06:50', NULL, '2');
INSERT INTO `sys_menu` VALUES (1687101544891510785, '上传双章合同', 1565272183973126145, 1, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contractDraft:uploadStampedContract', NULL, 'zxcmAdmin', '2023-08-03 22:02:08', 'zxcmAdmin', '2023-08-03 22:13:17', NULL, '2');
INSERT INTO `sys_menu` VALUES (1691089428187189249, '盖章后的合同作废', 1565272183973126145, 3, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contractDraft:stampCancel', NULL, 'zxcmAdmin', '2023-08-14 22:08:33', 'zxcmAdmin', '2023-08-14 22:08:33', NULL, '2');
INSERT INTO `sys_menu` VALUES (1691231577474072578, '合同续签', 1565272183973126145, 4, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contractDraft:renewal', NULL, 'zxcmAdmin', '2023-08-15 07:33:24', 'zxcmAdmin', '2023-08-15 07:33:24', NULL, '2');
INSERT INTO `sys_menu` VALUES (1692077671380692993, '重新编辑', 1565272183973126145, 6, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contractDraft:backToDraft', NULL, 'zxcmAdmin', '2023-08-17 15:35:29', 'zxcmAdmin', '2023-08-17 15:35:29', NULL, '2');
INSERT INTO `sys_menu` VALUES (1692077808324718594, '审核权限', 1565272183973126145, 7, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'contract:contract:audit', NULL, 'zxcmAdmin', '2023-08-17 15:36:01', 'zxcmAdmin', '2023-08-17 15:36:01', NULL, '2');
INSERT INTO `sys_menu` VALUES (1710685955274330114, '查看模板明细', 1562402170240598018, 3, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'template:templateDrafts:query', NULL, 'zxcmAdmin', '2023-10-07 23:58:09', 'zxcmAdmin', '2023-10-07 23:58:09', NULL, '2');
INSERT INTO `sys_menu` VALUES (1714562115328233474, '日志预警', 0, 15, 'contractLog', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'log', 'zxcmAdmin', '2023-10-18 16:40:38', 'zxcmAdmin', '2023-10-24 09:15:04', NULL, '2');
INSERT INTO `sys_menu` VALUES (1716344795611545602, '版本管理', 1562402170240598018, 3, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'template:templatePublish:versionList', NULL, 'zxcmAdmin', '2023-10-23 14:44:22', 'zxcmAdmin', '2023-10-23 14:44:22', NULL, '2');
INSERT INTO `sys_menu` VALUES (1716345002961158145, '创建新版本', 1562402170240598018, 4, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'template:templatePublish:newVersion', NULL, 'zxcmAdmin', '2023-10-23 14:45:12', 'zxcmAdmin', '2023-10-23 14:45:12', NULL, '2');
INSERT INTO `sys_menu` VALUES (1816749289477779458, '签约主体全部查询权限', 1547426806028247040, 6, NULL, NULL, NULL, 1, 0, 'F', '0', '0', 'contract:subjectAll:search', NULL, 'zxcmAdmin', '2024-07-26 16:15:59', 'zxcmAdmin', '2024-08-13 15:44:29', NULL, '2');

-- ----------------------------
-- Table structure for sys_notice
-- ----------------------------
DROP TABLE IF EXISTS `sys_notice`;
CREATE TABLE `sys_notice`  (
  `NOTICE_ID` decimal(20, 0) NOT NULL COMMENT '公告主键',
  `NOTICE_TITLE` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '公告标题',
  `NOTICE_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '公告类型（1通知 2公告）',
  `NOTICE_CONTENT` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '公告内容',
  `STATUS` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '公告状态（0正常 1关闭）',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `REMARK` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID',
  PRIMARY KEY (`NOTICE_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '通知公告表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_notice
-- ----------------------------

-- ----------------------------
-- Table structure for sys_oper_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_oper_log`;
CREATE TABLE `sys_oper_log`  (
  `OPER_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '日志主键',
  `TITLE` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模块标题',
  `BUSINESS_TYPE` decimal(11, 0) NULL DEFAULT NULL COMMENT '业务类型（0其它 1新增 2修改 3删除）',
  `METHOD` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '方法名称',
  `REQUEST_METHOD` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '请求方式',
  `OPERATOR_TYPE` decimal(11, 0) NULL DEFAULT NULL COMMENT '操作类别（0其它 1后台用户 2手机端用户）',
  `OPER_NAME` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '操作人员',
  `DEPT_NAME` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '部门名称',
  `OPER_URL` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '请求URL',
  `OPER_IP` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '主机地址',
  `OPER_LOCATION` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '操作地点',
  `OPER_PARAM` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '请求参数',
  `JSON_RESULT` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '返回参数',
  `STATUS` decimal(11, 0) NULL DEFAULT NULL COMMENT '操作状态（0正常 1异常）',
  `ERROR_MSG` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '错误消息',
  `OPER_TIME` datetime(0) NULL DEFAULT NULL COMMENT '操作时间',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '操作日志记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_oss
-- ----------------------------
DROP TABLE IF EXISTS `sys_oss`;
CREATE TABLE `sys_oss`  (
  `OSS_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '对象存储主键',
  `FILE_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '文件名',
  `ORIGINAL_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '原名',
  `FILE_SUFFIX` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '文件后缀名',
  `URL` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT 'URL地址',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '上传人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `SERVICE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '服务商',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = 'OSS对象存储表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_oss
-- ----------------------------

-- ----------------------------
-- Table structure for sys_oss_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_oss_config`;
CREATE TABLE `sys_oss_config`  (
  `OSS_CONFIG_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '主建',
  `CONFIG_KEY` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '配置KEY',
  `ACCESS_KEY` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'ACCESSKEY',
  `SECRET_KEY` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '秘钥',
  `BUCKET_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '桶名称',
  `PREFIX` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '前缀',
  `ENDPOINT` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '访问站点',
  `DOMAIN` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '自定义域名',
  `IS_HTTPS` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否HTTPS（Y=是,N=否）',
  `REGION` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '域',
  `STATUS` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '状态（0=正常,1=停用）',
  `EXT1` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '扩展字段',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `REMARK` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '对象存储配置表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_oss_config
-- ----------------------------

-- ----------------------------
-- Table structure for sys_position
-- ----------------------------
DROP TABLE IF EXISTS `sys_position`;
CREATE TABLE `sys_position`  (
  `ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '岗位ID',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `REMARK` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID',
  `full_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '岗位名称',
  `en_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '岗位编号',
  `type` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '岗位类型',
  `property_json` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '扩展属性',
  `description` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '描述',
  `sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `enabledmark` int NULL DEFAULT NULL COMMENT '有效标志',
  `organize_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '机构主键',
  `flow_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '流程编号'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '岗位信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_position
-- ----------------------------

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `ROLE_ID` decimal(20, 0) NOT NULL COMMENT '角色ID',
  `ROLE_NAME` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '角色名称',
  `ROLE_KEY` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '角色权限字符串',
  `ROLE_SORT` decimal(11, 0) NULL DEFAULT NULL COMMENT '显示顺序',
  `DATA_SCOPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限 5仅本人的数据）',
  `DRAFT_PERMISSION` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '5' COMMENT '草拟数据权限',
  `CONTRACT_PERMISSION` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '5' COMMENT '合同数据权限',
  `DASHBOARD_PERMISSION` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '5' COMMENT '仪表盘权限',
  `COLLAB_PERMISSION` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '5' COMMENT '协同列表数据权限',
  `LEDGER_PERMISSION` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '5' COMMENT '台账数据权限',
  `STAMP_PERMISSION` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '5' COMMENT '盖章数据权限',
  `PLAN_PERMISSION` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '5' COMMENT '计划数据权限',
  `COMPARE_PERMISSION` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '5' COMMENT '合同比对权限',
  `PARTNER_PERMISSION` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '5' COMMENT '相对方管理数据权限',
  `WORK_PERMISSION` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '工作交接数据权限',
  `MENU_CHECK_STRICTLY` decimal(4, 0) NULL DEFAULT NULL COMMENT '菜单树选择项是否关联显示',
  `DEPT_CHECK_STRICTLY` decimal(4, 0) NULL DEFAULT NULL COMMENT '部门树选择项是否关联显示',
  `STATUS` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '角色状态（0正常 1停用）',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `REMARK` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID',
  PRIMARY KEY (`ROLE_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'admin', 1, '1', '5', '5', '5', '5', '1', '5', '5', '1', '5', NULL, 1, 1, '0', '0', 'admin', '2022-07-07 19:54:31', NULL, NULL, '超级管理员', NULL);
INSERT INTO `sys_role` VALUES (2, '普通角色', 'common', 2, '2', '5', '5', '5', '5', '5', '5', '5', '5', '5', NULL, 1, 1, '0', '0', 'admin', '2022-07-07 19:54:31', NULL, NULL, '普通角色', NULL);
INSERT INTO `sys_role` VALUES (1578234240876015618, '档案管理员', 'archive_manager', 0, NULL, '5', '5', '5', '5', '5', '5', '5', '5', '1', '5', 1, 1, '0', '0', 'admin', '2022-10-07 12:02:19', 'zxcmAdmin', '2024-08-11 22:18:18', NULL, '00000000');
INSERT INTO `sys_role` VALUES (1578280440983580673, '法务负责人', 'legal_affairs', 0, '1', '1', '1', '1', '5', '1', '5', '7', '1', '1', '1', 1, 1, '0', '0', 'admin', '2022-10-07 15:05:54', 'zxcmAdmin', '2024-08-11 22:19:19', NULL, '00000000');
INSERT INTO `sys_role` VALUES (1578576519985754114, '财务负责人', 'finace', 0, '1', '5', '5', '5', '5', '1', '5', '7', '1', '1', '1', 0, 1, '0', '0', 'admin', '2022-10-08 10:42:25', 'zxcmAdmin', '2024-08-11 22:18:29', NULL, '00000000');
INSERT INTO `sys_role` VALUES (1578577052393926658, '业务人员', 'business_user', 0, '1', '5', '5', '5', '5', '5', '5', '5', '5', '1', '7', 1, 1, '0', '0', 'admin', '2022-10-08 10:44:32', 'zxcmAdmin', '2024-08-11 22:05:27', NULL, '00000000');
INSERT INTO `sys_role` VALUES (1587990785801162753, '系统管理员', 'it_manager', 0, '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', 1, 1, '0', '0', 'admin', '2022-11-03 10:11:21', 'zxcmAdmin', '2024-08-11 22:19:11', NULL, '00000000');
INSERT INTO `sys_role` VALUES (1682322279604002818, '部门负责人', 'dept_manager', 0, NULL, '7', '7', '7', '5', '7', '5', '7', '5', '1', '7', 1, 1, '0', '0', 'zxcmAdmin', '2023-07-21 17:31:02', 'zxcmAdmin', '2024-08-11 22:14:19', NULL, '00000000');
INSERT INTO `sys_role` VALUES (1686286605528354817, '合同审核人', 'ht_audit', 0, NULL, '5', '5', '5', '5', '1', '5', '5', '5', '1', NULL, 0, 1, '0', '0', 'zxcmAdmin', '2023-08-01 16:03:51', 'zxcmAdmin', '2024-04-22 09:07:16', NULL, '00000000');
INSERT INTO `sys_role` VALUES (1719168032890241026, '部门助理（本部门）', 'dept_assistant2', 0, NULL, '4', '4', '4', '5', '4', '5', '7', '5', '1', '4', 1, 1, '0', '0', 'zxcmAdmin', '2023-10-31 09:42:54', 'zxcmAdmin', '2024-08-11 22:18:51', NULL, '00000000');

-- ----------------------------
-- Table structure for sys_role_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_dept`;
CREATE TABLE `sys_role_dept`  (
  `ROLE_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '角色ID',
  `DEPT_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '部门ID',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色和部门关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role_dept
-- ----------------------------

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `ROLE_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '角色ID',
  `MENU_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '菜单ID',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色和菜单关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (2, 1, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 2, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 3, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 4, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 100, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 101, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 102, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 103, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 104, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 105, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 106, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 107, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 108, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 109, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 110, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 111, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 112, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 113, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 114, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 115, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 116, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 500, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 501, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1000, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1001, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1002, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1003, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1004, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1005, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1006, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1007, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1008, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1009, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1010, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1011, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1012, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1013, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1014, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1015, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1016, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1017, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1018, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1019, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1020, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1021, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1022, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1023, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1024, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1025, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1026, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1027, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1028, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1029, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1030, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1031, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1032, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1033, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1034, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1035, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1036, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1037, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1038, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1039, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1040, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1041, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1042, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1043, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1044, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1045, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1046, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1047, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1048, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1055, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1056, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1057, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1058, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1059, '00000000');
INSERT INTO `sys_role_menu` VALUES (2, 1060, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1562402170240598018, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1562405545023741954, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1710685955274330114, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1559045044382101506, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1559793561455198208, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1559793561455198209, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1559793561455198210, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1559793561455198211, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1559793561455198212, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1559793561455198213, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1565272183973126145, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1691231577474072578, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1692077671380692993, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1692077808324718594, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1596456294225870849, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1564207973331632128, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1590618383089680385, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1564207973331632129, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1564207973331632130, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1564207973331632131, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1564207973331632132, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1564207973331632133, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1565660503320301570, '00000000');
INSERT INTO `sys_role_menu` VALUES (1686286605528354817, 1567408815882313730, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1562402170240598018, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1562405545023741954, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1710685955274330114, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1559045044382101506, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1559793561455198208, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1559793561455198209, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1559793561455198210, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1559793561455198211, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1559793561455198212, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1559793561455198213, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1565272183973126145, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1691231577474072578, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1692077671380692993, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1692077808324718594, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1596456294225870849, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1564207973331632128, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1590618383089680385, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1564207973331632129, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1564207973331632130, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1564207973331632131, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1564207973331632132, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1564207973331632133, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1565660503320301570, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578576519985754114, 1567408815882313730, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1556614064245694465, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1558651251795521536, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1558651251795521537, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1630147393760608257, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1558651251795521538, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1558651251795521539, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1558651251795521540, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1558651251795521541, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1562402170240598018, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1562405545023741954, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1665905413274484737, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1710685955274330114, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1716344795611545602, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1716345002961158145, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1562402325824110593, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1562405723596234754, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1665905895388758018, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1665905993518694402, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1559045044382101506, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1559793561455198208, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1559793561455198209, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1559793561455198210, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1559793561455198211, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1559793561455198212, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1559793561455198213, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1565272183973126145, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1683382134053142529, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1687101544891510785, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1691089428187189249, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1691231577474072578, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1692077671380692993, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1692077808324718594, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1596456294225870849, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1564207973331632128, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1590618383089680385, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1564207973331632129, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1564207973331632130, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1564207973331632131, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1564207973331632132, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1564207973331632133, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1565660503320301570, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1567408815882313730, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1714562115328233474, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1549293098901340162, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1547426806028247040, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1547426806028247041, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1547426806028247042, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1547426806028247043, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1547426806028247044, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1547426806028247045, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1547493464285585408, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1547493464285585409, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1547493464285585410, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1547493464285585411, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1547493464285585412, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1547493464285585413, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1698251987881295874, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1749278632486187009, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1822813460883591169, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1548498944630464512, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1548498944630464513, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1548498944630464514, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1548498944630464515, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1548498944630464516, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1548498944630464517, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1549291824622186496, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1549291824622186497, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1549291824622186498, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1549291824622186499, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1549291824622186500, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1549291824622186501, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1588479381096214529, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1578230801211191297, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 100, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1001, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1002, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1003, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1004, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1005, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1006, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1007, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 103, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1017, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1018, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1019, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1020, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 104, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 101, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1008, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1009, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1010, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1011, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1012, '00000000');
INSERT INTO `sys_role_menu` VALUES (1587990785801162753, 1, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578234240876015618, 1559045044382101506, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578234240876015618, 1559793561455198208, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578234240876015618, 1559793561455198209, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578234240876015618, 1559793561455198210, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578234240876015618, 1559793561455198211, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578234240876015618, 1559793561455198212, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578234240876015618, 1559793561455198213, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578234240876015618, 1565272183973126145, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578234240876015618, 1691231577474072578, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578234240876015618, 1692077671380692993, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578234240876015618, 1692077808324718594, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1578230801211191297, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1556614064245694465, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1558651251795521536, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1558651251795521537, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1630147393760608257, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1558651251795521538, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1558651251795521539, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1558651251795521540, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1558651251795521541, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1562402170240598018, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1562405545023741954, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1665905413274484737, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1710685955274330114, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1716344795611545602, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1716345002961158145, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1562402325824110593, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1562405723596234754, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1665905895388758018, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1665905993518694402, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1559045044382101506, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1559793561455198208, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1559793561455198209, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1559793561455198210, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1559793561455198211, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1559793561455198212, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1559793561455198213, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1565272183973126145, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1683382134053142529, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1687101544891510785, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1691089428187189249, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1691231577474072578, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1692077671380692993, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1692077808324718594, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1596456294225870849, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1564207973331632128, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1590618383089680385, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1564207973331632129, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1564207973331632130, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1564207973331632131, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1564207973331632132, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1564207973331632133, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1565660503320301570, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1567408815882313730, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1714562115328233474, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1549293098901340162, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1547426806028247040, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1547426806028247041, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1547426806028247042, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1547426806028247043, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1547426806028247044, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1547426806028247045, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1547493464285585408, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1547493464285585409, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1547493464285585410, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1547493464285585411, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1547493464285585412, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1547493464285585413, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1698251987881295874, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1749278632486187009, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1822813460883591169, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1548498944630464512, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1548498944630464513, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1548498944630464514, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1548498944630464515, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1548498944630464516, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1548498944630464517, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1549291824622186496, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1549291824622186497, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1549291824622186498, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1549291824622186499, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1549291824622186500, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1549291824622186501, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1588479381096214529, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 100, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1001, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1002, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1003, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1004, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1005, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1006, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1007, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 103, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1017, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1018, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1019, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 1020, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578280440983580673, 104, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1556614064245694465, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1562402170240598018, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1559045044382101506, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1565272183973126145, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1596456294225870849, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1562405545023741954, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1710685955274330114, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1559793561455198208, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1559793561455198209, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1559793561455198210, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1559793561455198211, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1559793561455198212, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1559793561455198213, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1683382134053142529, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1687101544891510785, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1691231577474072578, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1692077671380692993, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1692077808324718594, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1564207973331632128, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1590618383089680385, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1564207973331632129, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1564207973331632130, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1564207973331632131, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1564207973331632132, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1564207973331632133, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1565660503320301570, '00000000');
INSERT INTO `sys_role_menu` VALUES (1578577052393926658, 1567408815882313730, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1556614064245694465, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1562402170240598018, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1559045044382101506, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1559793561455198208, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1565272183973126145, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1596456294225870849, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1578230801211191297, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1562405545023741954, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1710685955274330114, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1559793561455198209, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1559793561455198210, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1559793561455198211, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1559793561455198212, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1559793561455198213, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1683382134053142529, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1687101544891510785, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1691231577474072578, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1692077671380692993, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1692077808324718594, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1564207973331632128, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1590618383089680385, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1564207973331632129, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1564207973331632130, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1564207973331632131, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1564207973331632132, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1564207973331632133, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1565660503320301570, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1567408815882313730, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 100, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1001, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1002, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1003, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1004, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1005, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1006, '00000000');
INSERT INTO `sys_role_menu` VALUES (1719168032890241026, 1007, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1556614064245694465, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1562402170240598018, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1559045044382101506, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1559793561455198208, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1565272183973126145, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1596456294225870849, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1578230801211191297, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1562405545023741954, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1710685955274330114, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1559793561455198209, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1559793561455198210, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1559793561455198211, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1559793561455198212, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1559793561455198213, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1683382134053142529, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1687101544891510785, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1691231577474072578, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1692077671380692993, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1692077808324718594, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1564207973331632128, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1590618383089680385, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1564207973331632129, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1564207973331632130, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1564207973331632131, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1564207973331632132, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1564207973331632133, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1565660503320301570, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1567408815882313730, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 100, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1001, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1002, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1003, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1004, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1005, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1006, '00000000');
INSERT INTO `sys_role_menu` VALUES (1682322279604002818, 1007, '00000000');
INSERT INTO `sys_role_menu` (`ROLE_ID`, `MENU_ID`, `TENANT_ID`)
SELECT DISTINCT rm.`ROLE_ID`, 1867000000000000001, rm.`TENANT_ID`
FROM `sys_role_menu` rm
LEFT JOIN `sys_role_menu` existing_book
  ON existing_book.`ROLE_ID` = rm.`ROLE_ID`
  AND existing_book.`TENANT_ID` = rm.`TENANT_ID`
  AND existing_book.`MENU_ID` = 1867000000000000001
WHERE rm.`MENU_ID` IN (1559045044382101506, 1559793561455198208, 1565272183973126145)
  AND existing_book.`MENU_ID` IS NULL;

-- ----------------------------
-- Table structure for sys_tenant
-- ----------------------------
DROP TABLE IF EXISTS `sys_tenant`;
CREATE TABLE `sys_tenant`  (
  `ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '访问ID',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建日期',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新日期',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARK` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户标识',
  `CONTACT` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '联系人',
  `MANAGER_NAME` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户管理员账号',
  `NAME` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户名称',
  `USER_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '租户管理' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_tenant
-- ----------------------------
INSERT INTO `sys_tenant` VALUES (1, NULL, NULL, NULL, NULL, '0', NULL, '00000000', '联系人', 'zxcmAdmin', '系统默认租户', '1');

-- ----------------------------
-- Table structure for sys_tenant_module
-- ----------------------------
DROP TABLE IF EXISTS `sys_tenant_module`;
CREATE TABLE `sys_tenant_module`  (
  `ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '访问ID',
  `MODULE_ID` decimal(20, 0) NULL DEFAULT NULL,
  `BEGIN_TIME` datetime(0) NULL DEFAULT NULL,
  `END_TIME` datetime(0) NULL DEFAULT NULL,
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建日期',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新日期',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARK` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户标识'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '租户管理' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_tenant_module
-- ----------------------------
INSERT INTO `sys_tenant_module` VALUES (1, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', NULL, '00000000');
INSERT INTO `sys_tenant_module` VALUES (1566977614235947009, 1545614447077617665, '2022-09-06 00:00:00', '2122-09-06 00:00:00', 'admin', '2022-09-06 10:32:30', 'admin', '2022-09-06 10:32:30', '0', NULL, '00000000');

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `USER_ID` decimal(20, 0) NOT NULL COMMENT '用户ID',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID',
  `TENANT_ADMIN` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否租户管理员',
  `SYSTEM_ADMIN` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否系统管理员',
  `DEPT_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '默认部门',
  `USER_NAME` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户账号',
  `NICK_NAME` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户昵称',
  `USER_TYPE` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户类型（SYS_USER系统用户）',
  `EMAIL` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户邮箱',
  `PHONENUMBER` varchar(11) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '手机号码',
  `SEX` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户性别（0男 1女 2未知）',
  `AVATAR` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '头像地址',
  `PASSWORD` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '密码',
  `STATUS` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '帐号状态（0正常 1停用）',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `LOGIN_IP` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '最后登录IP',
  `LOGIN_DATE` datetime(0) NULL DEFAULT NULL COMMENT '最后登录时间',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `REMARK` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `SECRET_LEVEL` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '4' COMMENT '密级（1：绝密 2：机密 3秘密 4一般）',
  `CONFIG` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '用户自定义配置',
  `JOB_NO` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '工号',
  `PASSWORD_CHANGE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '0不需要修改密码，1需要修改密码',
  `RESET_PASSWORD_TIME` datetime(0) NULL DEFAULT NULL COMMENT '上次重置密码的时间',
  PRIMARY KEY (`USER_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, '00000000', '1', '1', NULL, 'zxcmAdmin', '超级管理员', 'sys_user', 'admin@zhaoxinms.com', '', '1', NULL, '$2a$10$9fZXimzrwKGi60Scd06rS.8PBn9iE9ZoXxr286.wDdFiWHwbAaOnu', '0', '0', '127.0.0.1', '2024-09-03 10:31:44', 'admin', '2022-07-07 19:54:31', 'zxcmAdmin', '2024-09-03 10:31:44', '管理员', '1', '{\"functionList\":[{\"key\":\"draft\",\"title\":\"合同草拟\",\"to\":\"/contract/contractDraft\",\"permission\":\"contract:contractDraft:list\"},{\"key\":\"audit\",\"title\":\"合同审签跟踪\",\"to\":\"/contract/contractAudit\",\"permission\":\"contract:contractDraft:list\"},{\"key\":\"book\",\"title\":\"合同台账\",\"to\":\"/contract/book\",\"permission\":\"contract:report:list\"},{\"key\":\"partner\",\"title\":\"合作方管理\",\"to\":\"/partner/contractCounterpart\",\"permission\":\"conf:contractCounterpart:list\"},{\"key\":\"remind\",\"title\":\"合同到期预警\",\"to\":\"/contract/contractRemind\",\"permission\":\"contract:myContractTask:list\"},{\"key\":\"fulfil\",\"title\":\"合同履约跟踪\",\"to\":\"/contract/contractTask\",\"permission\":\"contract:myContractTask:list\"}]}', NULL, '0', NULL);

-- ----------------------------
-- Table structure for sys_user_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_dept`;
CREATE TABLE `sys_user_dept`  (
  `USER_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '用户ID',
  `DEPT_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '部门ID',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户与部门关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_dept
-- ----------------------------
INSERT INTO `sys_user_dept` VALUES (1, 100, '00000000');

-- ----------------------------
-- Table structure for sys_user_manage
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_manage`;
CREATE TABLE `sys_user_manage`  (
  `id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `manager_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '管理用户',
  `managed_users` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '被管理用户',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID',
  `title` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '说明',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建者',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新者',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `REMARK` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户数据管辖功能' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_manage
-- ----------------------------

-- ----------------------------
-- Table structure for sys_user_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_post`;
CREATE TABLE `sys_user_post`  (
  `USER_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '用户ID',
  `POST_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '岗位ID',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户与岗位关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_post
-- ----------------------------

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `USER_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '用户ID',
  `ROLE_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '角色ID',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户和角色关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1587990785801162753, '00000000');
INSERT INTO `sys_user_role` VALUES (1, 1578234240876015618, '00000000');

-- ----------------------------
-- Table structure for template_attachment
-- ----------------------------
DROP TABLE IF EXISTS `template_attachment`;
CREATE TABLE `template_attachment`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `FILE_ID` decimal(65, 30) NULL DEFAULT NULL COMMENT '文件id',
  `TEMPLATE_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '模板id',
  `ATTACHMENT_FILE_FORMAT` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '正文格式 0 格式合同 1 非格式合同',
  `ATTACHMENT_FILE_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '附件名称',
  `ATTACHMENT_FILE_PATH` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '附件路径',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '模板附件' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of template_attachment
-- ----------------------------

-- ----------------------------
-- Table structure for template_clause
-- ----------------------------
DROP TABLE IF EXISTS `template_clause`;
CREATE TABLE `template_clause`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `CLAUSE_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '条款名称',
  `CLAUSE_CODE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '条款编号',
  `CONTRACT_TYPE` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '合同类型',
  `CLAUST_TYPE_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '条款类型',
  `CLAUSE_CONTENT` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '条款内容',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `SOURCE_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '0 自建 1 模板',
  `SOURCE_TEMPLATE_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '来源模板id',
  `SOURCE_FILE_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '来源文档id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '模板条款库' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of template_clause
-- ----------------------------

-- ----------------------------
-- Table structure for template_clause_type
-- ----------------------------
DROP TABLE IF EXISTS `template_clause_type`;
CREATE TABLE `template_clause_type`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `CLAUSE_TYPE_NAME` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '条款类型名称',
  `CLAUSE_TYPE_CODE` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '条款类型编号',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `SORTING` decimal(11, 0) NULL DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '模板条款类型' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of template_clause_type
-- ----------------------------

-- ----------------------------
-- Table structure for template_contract
-- ----------------------------
DROP TABLE IF EXISTS `template_contract`;
CREATE TABLE `template_contract`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '1.0' COMMENT '主键',
  `TEMPLATE_NAME` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '模板名称',
  `TEMPLATE_CODE` varchar(40) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模板编号',
  `CONTRACT_TYPE` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '适用合同类型',
  `LINK_TEMPLATE_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否为关联模板',
  `STATUS` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同状态 0 未发布 1 已发布 2 已停用',
  `PUBLISHED` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否已发布 0 未发布 1 已发布',
  `MAIN_FILE_ID` decimal(65, 0) NULL DEFAULT NULL COMMENT '主文件ID',
  `MAIN_FILE_FORMAT` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '合同格式 0 格式合同 1 非格式合同',
  `MAIN_FILE_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模板正文名称',
  `MAIN_FILE_PATH` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模板正文路径',
  `CREATE_DEPT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人部门id',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  `JSON` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL,
  `FILE_GROUP` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL,
  `VERSION` varchar(6) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '1.0' COMMENT '版本号',
  `VERSION_SHOW` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '是否是当前生效的版本,0否，1是',
  `DRAFT_STATUS` char(2) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '草稿状态',
  `INSTANCE_DEF_KEY` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '流程编号',
  `INSTANCE_ID` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '流程实例id',
  `PUBLISH_TIME` datetime(0) NULL DEFAULT NULL COMMENT '发布时间',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同模板' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of template_contract
-- ----------------------------

-- ----------------------------
-- Table structure for template_element
-- ----------------------------
DROP TABLE IF EXISTS `template_element`;
CREATE TABLE `template_element`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `ELEMENT_NAME` varchar(40) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '合同要素名称',
  `ELEMENT_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '合同要素类型 0 手动输入 1 选择条款',
  `OBJECT_CODE` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联字段',
  `OBJECT_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `OBJECT_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `TEMPLATE_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '模板id',
  `DOC_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '文档中contentControl的id',
  `CONTENT` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '默认内容',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '模板合同要素' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of template_element
-- ----------------------------

-- ----------------------------
-- Table structure for template_link_relation
-- ----------------------------
DROP TABLE IF EXISTS `template_link_relation`;
CREATE TABLE `template_link_relation`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `PARENT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主模板id',
  `CHILD_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '子模板id',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '模板关联关系' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of template_link_relation
-- ----------------------------

-- ----------------------------
-- Table structure for template_scope
-- ----------------------------
DROP TABLE IF EXISTS `template_scope`;
CREATE TABLE `template_scope`  (
  `ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `TEMPLATE_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '模板id',
  `DEPT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '适用部门',
  `USER_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'user_id',
  `SCOPE_TYPE` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '适用类型 0 部门 1人员',
  `CREATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `UPDATE_BY` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  `DEL_FLAG` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '0 未删除 2 已删除',
  `REMARKS` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '合同模板使用范围' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of template_scope
-- ----------------------------

-- ----------------------------
-- Table structure for work_handover
-- ----------------------------
DROP TABLE IF EXISTS `work_handover`;
CREATE TABLE `work_handover`  (
  `ID` decimal(20, 0) NOT NULL COMMENT '主键',
  `CONTRACT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联的合同',
  `FROM_USER_ID` decimal(20, 0) NOT NULL COMMENT '交接发起人',
  `TO_USER_ID` decimal(20, 0) NOT NULL COMMENT '接收人',
  `FROM_USER_NAME` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '发起人姓名',
  `FROM_USER_DEPART` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '发起人部门-冗余字段',
  `TO_USER_NAME` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '接收人姓名',
  `TO_USER_DEPART` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '接收人部门',
  `TASK_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '关联的任务ID',
  `TASK_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联的名称-冗余',
  `REASON` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '原因',
  `CREATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '交接时间',
  `HANDOVER_ROLE` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '移交身份：合同拟稿人，合同负责人',
  `TENANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `TYPE` varchar(40) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '类型',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '工作交接' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of work_handover
-- ----------------------------

-- ----------------------------
-- Table structure for xxl_job_group
-- ----------------------------
DROP TABLE IF EXISTS `xxl_job_group`;
CREATE TABLE `xxl_job_group`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `app_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '执行器AppName',
  `title` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '执行器名称',
  `address_type` tinyint NOT NULL DEFAULT 0 COMMENT '执行器地址类型：0=自动注册、1=手动录入',
  `address_list` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '执行器地址列表，多地址逗号分隔',
  `update_time` datetime(0) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xxl_job_group
-- ----------------------------
INSERT INTO `xxl_job_group` VALUES (1, 'xxl-job-executor', '合同系统执行器', 0, NULL, '2024-07-11 00:29:45');

-- ----------------------------
-- Table structure for xxl_job_info
-- ----------------------------
DROP TABLE IF EXISTS `xxl_job_info`;
CREATE TABLE `xxl_job_info`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `job_group` int NOT NULL COMMENT '执行器主键ID',
  `job_desc` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `add_time` datetime(0) NULL DEFAULT NULL,
  `update_time` datetime(0) NULL DEFAULT NULL,
  `author` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '作者',
  `alarm_email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '报警邮件',
  `schedule_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'NONE' COMMENT '调度类型',
  `schedule_conf` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '调度配置，值含义取决于调度类型',
  `misfire_strategy` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'DO_NOTHING' COMMENT '调度过期策略',
  `executor_route_strategy` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '执行器路由策略',
  `executor_handler` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '执行器任务handler',
  `executor_param` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '执行器任务参数',
  `executor_block_strategy` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '阻塞处理策略',
  `executor_timeout` int NOT NULL DEFAULT 0 COMMENT '任务执行超时时间，单位秒',
  `executor_fail_retry_count` int NOT NULL DEFAULT 0 COMMENT '失败重试次数',
  `glue_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'GLUE类型',
  `glue_source` mediumtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'GLUE源代码',
  `glue_remark` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'GLUE备注',
  `glue_updatetime` datetime(0) NULL DEFAULT NULL COMMENT 'GLUE更新时间',
  `child_jobid` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '子任务ID，多个逗号分隔',
  `trigger_status` tinyint NOT NULL DEFAULT 0 COMMENT '调度状态：0-停止，1-运行',
  `trigger_last_time` bigint NOT NULL DEFAULT 0 COMMENT '上次调度时间',
  `trigger_next_time` bigint NOT NULL DEFAULT 0 COMMENT '下次调度时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xxl_job_info
-- 仅保留有实际代码支撑的计划任务处理器（handler 名称对应后端 @XxlJob 注解）
-- archiveReturnHandler     -> ContractJobService.archiveReturnHandler（档案到期归还）
-- errorMsgScheduleHandler  -> SysErrorServiceJob.delBeforeData（系统错误日志清理）
-- 默认 trigger_status=0（停止），首次部署后请在 XXL-JOB 控制台按需启用。
-- ----------------------------
INSERT INTO `xxl_job_info` VALUES (1, 1, '档案到期归还', '2022-08-27 11:59:14', '2022-08-27 11:59:14', 'zhaoxinms', '', 'CRON', '2 0 0 * * ?', 'DO_NOTHING', 'FIRST', 'archiveReturnHandler', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-08-27 11:59:14', '', 0, 0, 0);
INSERT INTO `xxl_job_info` VALUES (2, 1, '系统日志清理', '2023-07-31 19:42:31', '2023-07-31 19:42:31', 'zhaoxinms', '', 'CRON', '0 0 10 * * ?', 'DO_NOTHING', 'FIRST', 'errorMsgScheduleHandler', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-07-31 19:42:31', '', 0, 0, 0);

-- ----------------------------
-- Table structure for xxl_job_lock
-- ----------------------------
DROP TABLE IF EXISTS `xxl_job_lock`;
CREATE TABLE `xxl_job_lock`  (
  `lock_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '锁名称',
  PRIMARY KEY (`lock_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xxl_job_lock
-- ----------------------------
INSERT INTO `xxl_job_lock` VALUES ('schedule_lock');

-- ----------------------------
-- Table structure for xxl_job_log
-- ----------------------------
DROP TABLE IF EXISTS `xxl_job_log`;
CREATE TABLE `xxl_job_log`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `job_group` int NOT NULL COMMENT '执行器主键ID',
  `job_id` int NOT NULL COMMENT '任务，主键ID',
  `executor_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '执行器地址，本次执行的地址',
  `executor_handler` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '执行器任务handler',
  `executor_param` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '执行器任务参数',
  `executor_sharding_param` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '执行器任务分片参数，格式如 1/2',
  `executor_fail_retry_count` int NOT NULL DEFAULT 0 COMMENT '失败重试次数',
  `trigger_time` datetime(0) NULL DEFAULT NULL COMMENT '调度-时间',
  `trigger_code` int NOT NULL COMMENT '调度-结果',
  `trigger_msg` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '调度-日志',
  `handle_time` datetime(0) NULL DEFAULT NULL COMMENT '执行-时间',
  `handle_code` int NOT NULL COMMENT '执行-状态',
  `handle_msg` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '执行-日志',
  `alarm_status` tinyint NOT NULL DEFAULT 0 COMMENT '告警状态：0-默认、1-无需告警、2-告警成功、3-告警失败',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `I_trigger_time`(`trigger_time`) USING BTREE,
  INDEX `I_handle_code`(`handle_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 657 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xxl_job_log
-- ----------------------------

-- ----------------------------
-- Table structure for xxl_job_log_report
-- ----------------------------
DROP TABLE IF EXISTS `xxl_job_log_report`;
CREATE TABLE `xxl_job_log_report`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `trigger_day` datetime(0) NULL DEFAULT NULL COMMENT '调度-时间',
  `running_count` int NOT NULL DEFAULT 0 COMMENT '运行中-日志数量',
  `suc_count` int NOT NULL DEFAULT 0 COMMENT '执行成功-日志数量',
  `fail_count` int NOT NULL DEFAULT 0 COMMENT '执行失败-日志数量',
  `update_time` datetime(0) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `i_trigger_day`(`trigger_day`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 294 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xxl_job_log_report
-- ----------------------------
INSERT INTO `xxl_job_log_report` VALUES (1, '2022-07-08 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (2, '2022-07-07 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (3, '2022-07-06 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (4, '2022-07-09 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (5, '2022-07-10 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (6, '2022-07-11 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (7, '2022-07-12 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (8, '2022-07-13 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (9, '2022-07-14 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (10, '2022-07-15 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (11, '2022-07-16 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (12, '2022-07-17 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (13, '2022-07-18 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (14, '2022-07-19 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (15, '2022-07-20 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (16, '2022-07-21 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (17, '2022-07-22 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (18, '2022-07-23 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (19, '2022-07-24 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (20, '2022-07-25 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (21, '2022-07-26 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (22, '2022-07-27 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (23, '2022-07-28 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (24, '2022-07-29 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (25, '2022-07-30 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (26, '2022-07-31 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (27, '2022-08-01 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (28, '2022-08-02 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (29, '2022-08-03 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (30, '2022-08-04 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (31, '2022-08-05 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (32, '2022-08-06 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (33, '2022-08-08 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (34, '2022-08-07 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (35, '2022-08-09 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (36, '2022-08-10 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (37, '2022-08-11 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (38, '2022-08-12 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (39, '2022-08-13 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (40, '2022-08-14 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (41, '2022-08-15 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (42, '2022-08-17 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (43, '2022-08-16 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (44, '2022-08-18 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (45, '2022-08-19 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (46, '2022-08-22 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (47, '2022-08-21 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (48, '2022-08-20 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (49, '2022-08-23 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (50, '2022-08-24 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (51, '2022-08-25 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (52, '2022-08-26 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (53, '2022-08-27 00:00:00', 0, 4, 1, NULL);
INSERT INTO `xxl_job_log_report` VALUES (54, '2022-08-28 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (55, '2022-08-29 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (56, '2022-08-30 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (57, '2022-08-31 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (58, '2022-09-01 00:00:00', 0, 1, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (59, '2022-09-05 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (60, '2022-09-04 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (61, '2022-09-03 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (62, '2022-09-06 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (63, '2022-09-07 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (64, '2022-09-08 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (65, '2022-09-09 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (66, '2022-09-12 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (67, '2022-09-11 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (68, '2022-09-10 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (69, '2022-09-13 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (70, '2022-09-14 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (71, '2022-09-15 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (72, '2022-09-16 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (73, '2022-09-18 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (74, '2022-09-17 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (75, '2022-09-19 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (76, '2022-09-26 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (77, '2022-09-25 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (78, '2022-09-24 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (79, '2022-09-27 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (80, '2022-09-28 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (81, '2022-09-29 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (82, '2022-09-30 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (83, '2022-10-01 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (84, '2022-10-05 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (85, '2022-10-04 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (86, '2022-10-03 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (87, '2022-10-06 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (88, '2022-10-07 00:00:00', 0, 3, 1, NULL);
INSERT INTO `xxl_job_log_report` VALUES (89, '2022-10-08 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (90, '2022-10-09 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (91, '2022-10-10 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (92, '2022-10-11 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (93, '2022-10-12 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (94, '2022-10-13 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (95, '2022-10-14 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (96, '2022-10-18 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (97, '2022-10-17 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (98, '2022-10-16 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (99, '2022-10-19 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (100, '2022-10-20 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (101, '2022-10-22 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (102, '2022-10-21 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (103, '2022-10-24 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (104, '2022-10-23 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (105, '2022-10-25 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (106, '2022-11-02 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (107, '2022-11-01 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (108, '2022-10-31 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (109, '2022-12-08 00:00:00', 0, 4, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (110, '2022-12-07 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (111, '2022-12-06 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (112, '2022-12-09 00:00:00', 0, 4, 13, NULL);
INSERT INTO `xxl_job_log_report` VALUES (113, '2022-12-10 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (114, '2022-12-11 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (115, '2023-06-28 00:00:00', 0, 19, 3, NULL);
INSERT INTO `xxl_job_log_report` VALUES (116, '2023-06-27 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (117, '2023-06-26 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (118, '2023-06-29 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (119, '2023-06-30 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (120, '2023-07-01 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (121, '2023-07-02 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (122, '2023-07-03 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (123, '2023-07-04 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (124, '2023-07-07 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (125, '2023-07-06 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (126, '2023-07-05 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (127, '2023-07-08 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (128, '2023-07-09 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (129, '2023-07-10 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (130, '2023-07-12 00:00:00', 0, 14, 3, NULL);
INSERT INTO `xxl_job_log_report` VALUES (131, '2023-07-11 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (132, '2023-07-31 00:00:00', 0, 5, 9, NULL);
INSERT INTO `xxl_job_log_report` VALUES (133, '2023-07-30 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (134, '2023-07-29 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (135, '2023-08-01 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (136, '2023-08-04 00:00:00', 0, 1, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (137, '2023-08-03 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (138, '2023-08-02 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (139, '2023-08-05 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (140, '2023-08-07 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (141, '2023-08-06 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (142, '2023-08-08 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (143, '2023-08-09 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (144, '2023-08-10 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (145, '2023-08-11 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (146, '2023-08-12 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (147, '2023-08-13 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (148, '2023-08-14 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (149, '2023-08-15 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (150, '2023-08-16 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (151, '2023-08-17 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (152, '2023-08-18 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (153, '2023-08-19 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (154, '2023-08-20 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (155, '2023-08-21 00:00:00', 0, 4, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (156, '2023-08-22 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (157, '2023-08-23 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (158, '2023-08-24 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (159, '2023-08-25 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (160, '2023-08-26 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (161, '2023-08-27 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (162, '2023-08-28 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (163, '2023-08-29 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (164, '2023-08-30 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (165, '2023-08-31 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (166, '2023-09-01 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (167, '2023-09-02 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (168, '2023-09-03 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (169, '2023-09-04 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (170, '2023-09-05 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (171, '2023-09-06 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (172, '2023-09-07 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (173, '2023-09-08 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (174, '2023-09-09 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (175, '2023-09-10 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (176, '2023-09-11 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (177, '2023-09-12 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (178, '2023-09-13 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (179, '2023-09-14 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (180, '2023-09-15 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (181, '2023-09-16 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (182, '2023-09-17 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (183, '2023-09-18 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (184, '2023-09-19 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (185, '2023-09-20 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (186, '2023-09-21 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (187, '2023-09-22 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (188, '2023-09-23 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (189, '2023-09-24 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (190, '2023-09-25 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (191, '2023-09-26 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (192, '2023-09-27 00:00:00', 0, 2, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (196, '2023-09-28 00:00:00', 0, 1, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (197, '2023-09-29 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (198, '2023-09-30 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (199, '2023-10-01 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (200, '2023-10-02 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (201, '2023-10-03 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (202, '2023-10-04 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (203, '2023-10-05 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (204, '2023-10-06 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (205, '2023-10-07 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (206, '2023-10-08 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (207, '2023-10-09 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (208, '2023-10-10 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (209, '2023-10-11 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (210, '2023-10-12 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (211, '2023-10-13 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (212, '2023-10-14 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (213, '2023-10-15 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (214, '2023-10-16 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (215, '2023-10-17 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (216, '2023-10-18 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (217, '2023-10-19 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (218, '2023-10-20 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (219, '2023-10-21 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (220, '2023-10-22 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (221, '2023-10-23 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (222, '2023-10-24 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (223, '2023-10-25 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (224, '2023-10-26 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (225, '2023-10-27 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (226, '2023-10-28 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (227, '2023-10-29 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (228, '2023-10-30 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (229, '2023-10-31 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (230, '2023-11-01 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (231, '2023-11-02 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (232, '2023-11-03 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (233, '2023-11-04 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (234, '2023-11-05 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (235, '2023-11-06 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (236, '2023-11-07 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (237, '2023-11-08 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (238, '2023-11-09 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (239, '2023-11-10 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (240, '2023-11-11 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (241, '2023-11-13 00:00:00', 0, 1, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (242, '2023-11-12 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (243, '2023-11-25 00:00:00', 0, 2, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (244, '2023-11-24 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (245, '2023-11-23 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (246, '2023-11-26 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (247, '2023-11-27 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (248, '2023-11-28 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (249, '2023-11-29 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (250, '2023-11-30 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (251, '2023-12-01 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (252, '2023-12-02 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (253, '2023-12-03 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (254, '2023-12-04 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (255, '2023-12-05 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (256, '2023-12-06 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (257, '2024-01-24 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (258, '2024-01-23 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (259, '2024-01-22 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (260, '2024-01-25 00:00:00', 0, 1, 2, NULL);
INSERT INTO `xxl_job_log_report` VALUES (261, '2024-01-27 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (262, '2024-01-26 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (263, '2024-01-28 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (264, '2024-03-19 00:00:00', 1, 6, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (265, '2024-03-18 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (266, '2024-03-17 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (267, '2024-03-25 00:00:00', 0, 5, 5, NULL);
INSERT INTO `xxl_job_log_report` VALUES (268, '2024-03-24 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (269, '2024-03-23 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (270, '2024-03-26 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (271, '2024-04-02 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (272, '2024-04-01 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (273, '2024-03-31 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (274, '2024-05-10 00:00:00', 0, 3, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (275, '2024-05-09 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (276, '2024-05-08 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (277, '2024-06-16 00:00:00', 0, 7, 1, NULL);
INSERT INTO `xxl_job_log_report` VALUES (278, '2024-06-15 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (279, '2024-06-14 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (280, '2024-06-17 00:00:00', 0, 8, 14, NULL);
INSERT INTO `xxl_job_log_report` VALUES (281, '2024-06-18 00:00:00', 0, 15, 11, NULL);
INSERT INTO `xxl_job_log_report` VALUES (282, '2024-06-19 00:00:00', 0, 17, 6, NULL);
INSERT INTO `xxl_job_log_report` VALUES (283, '2024-06-20 00:00:00', 0, 0, 2, NULL);
INSERT INTO `xxl_job_log_report` VALUES (284, '2024-07-04 00:00:00', 0, 8, 1, NULL);
INSERT INTO `xxl_job_log_report` VALUES (285, '2024-07-03 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (286, '2024-07-02 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (287, '2024-07-05 00:00:00', 0, 19, 2, NULL);
INSERT INTO `xxl_job_log_report` VALUES (288, '2024-07-08 00:00:00', 0, 22, 1, NULL);
INSERT INTO `xxl_job_log_report` VALUES (289, '2024-07-07 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (290, '2024-07-06 00:00:00', 0, 0, 0, NULL);
INSERT INTO `xxl_job_log_report` VALUES (291, '2024-07-09 00:00:00', 0, 14, 4, NULL);
INSERT INTO `xxl_job_log_report` VALUES (292, '2024-07-10 00:00:00', 0, 23, 14, NULL);
INSERT INTO `xxl_job_log_report` VALUES (293, '2024-07-11 00:00:00', 0, 0, 0, NULL);

-- ----------------------------
-- Table structure for xxl_job_logglue
-- ----------------------------
DROP TABLE IF EXISTS `xxl_job_logglue`;
CREATE TABLE `xxl_job_logglue`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `job_id` int NOT NULL COMMENT '任务，主键ID',
  `glue_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'GLUE类型',
  `glue_source` mediumtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'GLUE源代码',
  `glue_remark` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'GLUE备注',
  `add_time` datetime(0) NULL DEFAULT NULL,
  `update_time` datetime(0) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xxl_job_logglue
-- ----------------------------

-- ----------------------------
-- Table structure for xxl_job_registry
-- ----------------------------
DROP TABLE IF EXISTS `xxl_job_registry`;
CREATE TABLE `xxl_job_registry`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `registry_group` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `registry_key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `registry_value` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `update_time` datetime(0) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `i_g_k_v`(`registry_group`, `registry_key`, `registry_value`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11822 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xxl_job_registry
-- 执行器启动后由 XXL-JOB 自动注册，无需预置数据。
-- ----------------------------

-- ----------------------------
-- Table structure for xxl_job_user
-- ----------------------------
DROP TABLE IF EXISTS `xxl_job_user`;
CREATE TABLE `xxl_job_user`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '账号',
  `password` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
  `role` tinyint NOT NULL COMMENT '角色：0-普通用户、1-管理员',
  `permission` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '权限：执行器ID列表，多个逗号分割',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `i_username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xxl_job_user
-- ----------------------------
INSERT INTO `xxl_job_user` VALUES (1, 'admin', 'e10adc3949ba59abbe56e057f20f883e', 1, NULL);

-- ----------------------------
-- View structure for act_id_group
-- ----------------------------
DROP VIEW IF EXISTS `act_id_group`;
CREATE ALGORITHM = UNDEFINED SQL SECURITY DEFINER VIEW `act_id_group` AS select `r`.`ROLE_KEY` AS `ID_`,NULL AS `REV_`,`r`.`ROLE_NAME` AS `NAME_`,'assignment' AS `TYPE_` from `sys_role` `r`;

-- ----------------------------
-- View structure for act_id_membership
-- ----------------------------
DROP VIEW IF EXISTS `act_id_membership`;
CREATE ALGORITHM = UNDEFINED SQL SECURITY DEFINER VIEW `act_id_membership` AS select (select `u`.`USER_NAME` from `sys_user` `u` where (`u`.`USER_ID` = `ur`.`USER_ID`)) AS `USER_ID_`,(select `r`.`ROLE_KEY` from `sys_role` `r` where (`r`.`ROLE_ID` = `ur`.`ROLE_ID`)) AS `GROUP_ID_` from `sys_user_role` `ur`;

-- ----------------------------
-- View structure for act_id_user
-- ----------------------------
DROP VIEW IF EXISTS `act_id_user`;
CREATE ALGORITHM = UNDEFINED SQL SECURITY DEFINER VIEW `act_id_user` AS select `u`.`USER_NAME` AS `ID_`,0 AS `REV_`,`u`.`NICK_NAME` AS `FIRST_`,'' AS `LAST_`,`u`.`EMAIL` AS `EMAIL_`,`u`.`PASSWORD` AS `PWD_`,'' AS `PICTURE_ID_` from `sys_user` `u`;

SET FOREIGN_KEY_CHECKS = 1;

-- =============================================================================
-- 字段注释修复 / 补全 (Column Comment Fixes)
--
--   Navicat 导出的建表语句中部分业务字段缺少注释，或个别注释含义不清/有误。
--   以下 ALTER TABLE ... MODIFY COLUMN 在建表与数据导入之后统一补全/修正这些
--   字段注释。每条均严格保留字段原有的类型、字符集、是否为空与默认值，仅新增/
--   修改 COMMENT。本段幂等，可重复执行。
--   (Adds/fixes column comments. Type/charset/null/default are kept identical to
--    the table definitions above; only COMMENT is changed. Idempotent.)
-- =============================================================================

-- ------------------------------------------------------------------
-- 修正：含义不清 / 有误的注释 (contract_draft / contract_his)
--   原注释如 "bi变更单"、"复核文件ID"（与字段名 SEAL_FILES_ID 不符）等
-- ------------------------------------------------------------------
ALTER TABLE `contract_draft`
  MODIFY COLUMN `CHANGE_ID`                 decimal(20, 0) NULL DEFAULT NULL COMMENT '当前关联的变更单ID',
  MODIFY COLUMN `AUDIT_ID`                  decimal(20, 0) NULL DEFAULT NULL COMMENT '当前关联的审批单ID',
  MODIFY COLUMN `SEAL_FILES_ID`             decimal(20, 0) NULL DEFAULT NULL COMMENT '用印/盖章文件ID',
  MODIFY COLUMN `CONTRACT_ARCHIVES_USER_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '归档操作人ID';

ALTER TABLE `contract_his`
  MODIFY COLUMN `CONTRACT_ARCHIVES_USER_ID` decimal(20, 0) NULL DEFAULT NULL COMMENT '归档操作人ID';

-- ------------------------------------------------------------------
-- 补全：相对方往来单位 (conf_contract_counterpart)
-- ------------------------------------------------------------------
ALTER TABLE `conf_contract_counterpart`
  MODIFY COLUMN `COMPANY_TYPE` varchar(10)  CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '单位类型',
  MODIFY COLUMN `hide`         char(1)      CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否隐藏 0否 1是',
  MODIFY COLUMN `TEL`          varchar(32)  CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '联系电话',
  MODIFY COLUMN `FAX`          varchar(32)  CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '传真',
  MODIFY COLUMN `AREA_NAME`    varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '所属地区名称',
  MODIFY COLUMN `AREA_CODE`    varchar(32)  CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '所属地区编码',
  MODIFY COLUMN `ADDRESS`      varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '详细地址',
  MODIFY COLUMN `STATUS`       char(255)    CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '状态 0正常 1停用';

-- ------------------------------------------------------------------
-- 补全：签约主体 (conf_signing_subject)
-- ------------------------------------------------------------------
ALTER TABLE `conf_signing_subject`
  MODIFY COLUMN `TEL`       varchar(64)   CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '联系电话',
  MODIFY COLUMN `FAX`       varchar(64)   CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '传真',
  MODIFY COLUMN `AREA_CODE` varchar(32)   CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '所属地区编码',
  MODIFY COLUMN `AREA_NAME` varchar(200)  CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '所属地区名称',
  MODIFY COLUMN `CONTACTS`  varchar(4000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '联系人',
  MODIFY COLUMN `ADDRESS`   varchar(200)  CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '详细地址';

-- ------------------------------------------------------------------
-- 补全：合同模板 / 要素 (template_*)
-- ------------------------------------------------------------------
ALTER TABLE `template_contract`
  MODIFY COLUMN `JSON`       longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '模板内容(JSON)',
  MODIFY COLUMN `FILE_GROUP` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '模板文件组(JSON)';

ALTER TABLE `template_element`
  MODIFY COLUMN `OBJECT_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '要素对象名称',
  MODIFY COLUMN `OBJECT_TYPE` char(1)      CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '要素对象类型';

ALTER TABLE `template_clause_type`
  MODIFY COLUMN `SORTING` decimal(11, 0) NULL DEFAULT NULL COMMENT '排序号';

-- ------------------------------------------------------------------
-- 补全：用印 (contract_seal / contract_seal_notes)
-- ------------------------------------------------------------------
ALTER TABLE `contract_seal`
  MODIFY COLUMN `CONTRACT_DRAFT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联合同(草拟)ID',
  MODIFY COLUMN `REMARKS`           text        CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注';

ALTER TABLE `contract_seal_notes`
  MODIFY COLUMN `SEAL_APPLICANT_ID` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用印申请人ID';

-- ------------------------------------------------------------------
-- 说明：其余少量缺注释字段多为通用审计字段
-- （CREATE_BY / CREATE_TIME / UPDATE_BY / UPDATE_TIME / DEL_FLAG / TENANT_ID 等），
-- 含义与系统其它表一致，参见 docs/数据库设计.md 的"通用字段说明"。
-- ------------------------------------------------------------------
