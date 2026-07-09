-- =============================================================================
-- 历史合同管理功能清理脚本
-- 执行前请先备份数据库；用于已有环境移除历史/存量合同菜单、权限和首页快捷入口。
-- =============================================================================

DROP TEMPORARY TABLE IF EXISTS tmp_historical_contract_menu_ids;
DROP TEMPORARY TABLE IF EXISTS tmp_historical_contract_menu_roots;

CREATE TEMPORARY TABLE tmp_historical_contract_menu_ids (
  MENU_ID DECIMAL(20, 0) PRIMARY KEY
);

CREATE TEMPORARY TABLE tmp_historical_contract_menu_roots (
  MENU_ID DECIMAL(20, 0) PRIMARY KEY
);

INSERT IGNORE INTO tmp_historical_contract_menu_ids (MENU_ID) VALUES
  (1781884293535301633),
  (1683773754573488130),
  (1780522511885426689),
  (1769929078787604482),
  (1769929447089438722),
  (1786292431537659905),
  (1786292979653500929),
  (1786293112793292801),
  (1786293399213924354),
  (1786572106549780481);

INSERT IGNORE INTO tmp_historical_contract_menu_roots (MENU_ID) VALUES
  (1781884293535301633),
  (1683773754573488130),
  (1780522511885426689);

INSERT IGNORE INTO tmp_historical_contract_menu_roots (MENU_ID)
SELECT MENU_ID
FROM sys_menu
WHERE MENU_NAME IN ('历史合同管理', '存量合同管理', '文件管理')
   OR PATH IN ('/stock', 'contractStock', '/contractStock/document')
   OR COMPONENT IN ('contract/contractStock/index', 'conf/document/index')
   OR PERMS LIKE 'contract:contractStock:%'
   OR PERMS = 'conf:document:manage';

INSERT IGNORE INTO tmp_historical_contract_menu_ids (MENU_ID)
SELECT MENU_ID
FROM tmp_historical_contract_menu_roots;

INSERT IGNORE INTO tmp_historical_contract_menu_ids (MENU_ID)
SELECT m.MENU_ID
FROM sys_menu m
JOIN tmp_historical_contract_menu_roots roots ON m.PARENT_ID = roots.MENU_ID;

INSERT IGNORE INTO tmp_historical_contract_menu_ids (MENU_ID)
SELECT child.MENU_ID
FROM sys_menu child
JOIN sys_menu parent ON child.PARENT_ID = parent.MENU_ID
JOIN tmp_historical_contract_menu_roots roots ON parent.PARENT_ID = roots.MENU_ID;

DELETE bmm
FROM sys_business_module_menu bmm
JOIN tmp_historical_contract_menu_ids ids ON bmm.MENU_ID = CAST(ids.MENU_ID AS CHAR);

DELETE rm
FROM sys_role_menu rm
JOIN tmp_historical_contract_menu_ids ids ON rm.MENU_ID = ids.MENU_ID;

DELETE sm
FROM sys_menu sm
JOIN tmp_historical_contract_menu_ids ids ON sm.MENU_ID = ids.MENU_ID;

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  ',{"key":"stock","title":"历史合同管理","to":"/stock/contractStock","permission":"contract:contractDraft:list"}',
  ''
)
WHERE CONFIG LIKE '%"key":"stock"%';

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  '{"key":"stock","title":"历史合同管理","to":"/stock/contractStock","permission":"contract:contractDraft:list"},',
  ''
)
WHERE CONFIG LIKE '%"key":"stock"%';

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  '{"key":"stock","title":"历史合同管理","to":"/stock/contractStock","permission":"contract:contractDraft:list"}',
  ''
)
WHERE CONFIG LIKE '%"key":"stock"%';

DROP TEMPORARY TABLE IF EXISTS tmp_historical_contract_menu_ids;
DROP TEMPORARY TABLE IF EXISTS tmp_historical_contract_menu_roots;
