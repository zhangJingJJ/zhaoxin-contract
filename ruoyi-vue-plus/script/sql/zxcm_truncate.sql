-- =============================================================================
-- 肇新合同管理系统（开源版） - 业务数据清空脚本
-- Zhaoxin Contract Management System (Open Source) - Business Data Truncate Script
--
-- Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
-- 官网 / Website: http://zhaoxinms.com
--
-- 用途 / Purpose:
--   清空合同/配置/通知/同步等业务表的演示数据，仅保留必要的初始数据
--   （如默认部门 sys_dept）。适用于在初始化脚本之后，得到一个“干净可用”的
--   空业务库。Clears demo business data while keeping required seed rows.
--
-- ⚠️ 警告 / WARNING:
--   TRUNCATE 不可回滚，会清空对应表的全部数据。执行前请务必备份数据库！
--   TRUNCATE is irreversible. BACK UP your database before running this script.
--
-- 注意 / Note:
--   本脚本不清空流程引擎设计表 act_designer 以及 sys_* 系统配置表（除 sys_dept）。
-- =============================================================================

-- 业务数据表（合同、配置、表单、通知、同步等）
truncate table conf_archives;
truncate table conf_bill_rule_ext;
truncate table conf_contract_counterpart;
truncate table conf_counterpart_evaluate;
truncate table conf_document;
truncate table conf_file;
truncate table conf_fulfil_template;
truncate table conf_project;
truncate table conf_qualification;
truncate table conf_seal;
truncate table conf_signing_subject;
truncate table contract_archives_file;
truncate table contract_borrow;
truncate table contract_change_form;
truncate table contract_collab;
truncate table contract_collab_record;
truncate table contract_collab_users;
truncate table contract_dispute_node;
truncate table contract_draft;
truncate table contract_draft_files;
truncate table contract_draft_partnerids;
truncate table contract_fulfil_task;
truncate table contract_fulfil_task_message;
truncate table contract_his;
truncate table contract_his_files;
truncate table contract_point_log;
truncate table contract_qualification_apply;
truncate table contract_qualification_apply_notes;
truncate table contract_remarks;
truncate table contract_review;
truncate table contract_seal;
truncate table contract_seal_notes;
truncate table form_field;
truncate table form_table_field;
truncate table notify_announcement;
truncate table notify_announcement_send;
truncate table notify_log;
truncate table sync_account;
truncate table sync_user;

#初始一条数据的表
truncate table sys_dept;
INSERT INTO `sys_dept`(`DEPT_ID`, `TENANT_ID`, `PARENT_ID`, `ANCESTORS`, `DEPT_NAME`, `ORDER_NUM`, `LEADER`, `PHONE`, `EMAIL`, `STATUS`, `DEL_FLAG`, `CREATE_BY`, `CREATE_TIME`, `UPDATE_BY`, `UPDATE_TIME`, `DEPT_CODE`, `DEPT_TYPE`, `LEADER_NAME`, `ASSISTANT`, `ASSISTANT_NAME`) VALUES (100, '00000000', 0, '0', '总公司', 0, '1', '', '', '0', '0', 'admin', '2022-07-07 19:54:31', 'zxcmAdmin', '2024-08-12 18:24:09', 'CODE_1', 'company', '超级管理员', NULL, NULL);