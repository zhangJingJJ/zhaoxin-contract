-- =============================================================================
-- 合作方菜单功能清理脚本
-- 执行前请先备份数据库；用于已有环境移除历史合作方管理菜单、权限和首页快捷入口。
-- =============================================================================

DROP TEMPORARY TABLE IF EXISTS tmp_partner_menu_ids;
DROP TEMPORARY TABLE IF EXISTS tmp_partner_menu_roots;

CREATE TEMPORARY TABLE tmp_partner_menu_ids (
  MENU_ID DECIMAL(20, 0) PRIMARY KEY
);

CREATE TEMPORARY TABLE tmp_partner_menu_roots (
  MENU_ID DECIMAL(20, 0) PRIMARY KEY
);

INSERT IGNORE INTO tmp_partner_menu_ids (MENU_ID) VALUES
  (1061),
  (1062),
  (1063),
  (1064),
  (1065),
  (1547493464285585408),
  (1547493464285585409),
  (1547493464285585410),
  (1547493464285585411),
  (1547493464285585412),
  (1547493464285585413),
  (1698251987881295874),
  (1749278632486187009),
  (1822813460883591169);

INSERT IGNORE INTO tmp_partner_menu_roots (MENU_ID) VALUES
  (1547493464285585408),
  (1749278632486187009),
  (1822813460883591169);

INSERT IGNORE INTO tmp_partner_menu_roots (MENU_ID)
SELECT MENU_ID
FROM sys_menu
WHERE MENU_NAME IN ('合作方管理', '合作方类型')
   OR PATH IN ('/partner', 'contractCounterpart', 'companyType')
   OR COMPONENT = 'conf/contractCounterpart/index'
   OR PERMS LIKE 'conf:contractCounterpart:%';

INSERT IGNORE INTO tmp_partner_menu_ids (MENU_ID)
SELECT MENU_ID
FROM tmp_partner_menu_roots;

INSERT IGNORE INTO tmp_partner_menu_ids (MENU_ID)
SELECT m.MENU_ID
FROM sys_menu m
JOIN tmp_partner_menu_roots roots ON m.PARENT_ID = roots.MENU_ID;

INSERT IGNORE INTO tmp_partner_menu_ids (MENU_ID)
SELECT child.MENU_ID
FROM sys_menu child
JOIN sys_menu parent ON child.PARENT_ID = parent.MENU_ID
JOIN tmp_partner_menu_roots roots ON parent.PARENT_ID = roots.MENU_ID;

DELETE bmm
FROM sys_business_module_menu bmm
JOIN tmp_partner_menu_ids ids ON bmm.MENU_ID = CAST(ids.MENU_ID AS CHAR);

DELETE rm
FROM sys_role_menu rm
JOIN tmp_partner_menu_ids ids ON rm.MENU_ID = ids.MENU_ID;

DELETE m
FROM sys_menu m
JOIN tmp_partner_menu_ids ids ON m.MENU_ID = ids.MENU_ID;

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  ',{"key":"partner","title":"合作方管理","to":"/partner/contractCounterpart","permission":"conf:contractCounterpart:list"}',
  ''
)
WHERE CONFIG LIKE '%"key":"partner"%';

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  '{"key":"partner","title":"合作方管理","to":"/partner/contractCounterpart","permission":"conf:contractCounterpart:list"},',
  ''
)
WHERE CONFIG LIKE '%"key":"partner"%';

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  '{"key":"partner","title":"合作方管理","to":"/partner/contractCounterpart","permission":"conf:contractCounterpart:list"}',
  ''
)
WHERE CONFIG LIKE '%"key":"partner"%';

DROP TEMPORARY TABLE IF EXISTS tmp_partner_menu_ids;
DROP TEMPORARY TABLE IF EXISTS tmp_partner_menu_roots;
