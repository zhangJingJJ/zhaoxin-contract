-- =============================================================================
-- 无源码引用历史表清理脚本
-- 执行前请先备份数据库；这些表在当前前后端源码中无实体、Mapper、XML 或接口引用。
-- =============================================================================

DROP TABLE IF EXISTS conf_counterpart_evaluate;
DROP TABLE IF EXISTS conf_document;
DROP TABLE IF EXISTS conf_overdue_remind;
DROP TABLE IF EXISTS conf_seal;
DROP TABLE IF EXISTS contract_change_form;
DROP TABLE IF EXISTS contract_collab;
DROP TABLE IF EXISTS contract_collab_checker;
DROP TABLE IF EXISTS contract_collab_record;
DROP TABLE IF EXISTS contract_collab_users;
DROP TABLE IF EXISTS contract_dispute_node;
DROP TABLE IF EXISTS contract_fulfil_task_message;
DROP TABLE IF EXISTS form_field;
DROP TABLE IF EXISTS form_table_field;
DROP TABLE IF EXISTS notify_schedule;
