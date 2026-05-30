-- =============================================================================
-- 肇新合同管理系统（开源版） - 字段注释修复 / 补全脚本
-- Zhaoxin Contract Management System (Open Source) - Column Comment Patch
--
-- Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
-- 官网 / Website: http://zhaoxinms.com
--
-- 用途 / Purpose:
--   初始化脚本（zxcm_init.sql，由 Navicat 导出）中部分业务字段缺少注释，
--   或个别注释含义不清/有误。本脚本通过 ALTER TABLE ... MODIFY COLUMN 补全与
--   修正这些字段注释。This patch adds/fixes column comments on business tables.
--
-- 使用 / Usage:
--   在导入 zxcm_init.sql 之后、在目标库上执行本脚本即可（幂等，可重复执行）。
--   Run AFTER importing zxcm_init.sql. Safe to re-run (idempotent).
--
-- ⚠️ 重要 / IMPORTANT:
--   每条 MODIFY COLUMN 均严格保留了字段原有的类型、字符集、是否为空与默认值，
--   仅新增/修改 COMMENT。请勿擅自改动类型部分，以免变更列结构、影响数据。
--   Column type/charset/null/default are kept identical to the init dump; only
--   the COMMENT is changed. Do NOT alter the type part.
-- =============================================================================

SET NAMES utf8mb4;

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
-- 补全：项目配置 (conf_project)
-- ------------------------------------------------------------------
ALTER TABLE `conf_project`
  MODIFY COLUMN `PROJECT_NAME`       varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '项目名称',
  MODIFY COLUMN `PROJECT_NUMBER`     varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '项目编号',
  MODIFY COLUMN `PROJECT_STATUS`     char(1)     CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '0' COMMENT '项目状态',
  MODIFY COLUMN `PROJECT_MONEY_TYPE` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '项目金额币种';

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
-- 含义与系统其它表一致，参见 docs/数据库设计.md 的“通用字段说明”。
-- ------------------------------------------------------------------
