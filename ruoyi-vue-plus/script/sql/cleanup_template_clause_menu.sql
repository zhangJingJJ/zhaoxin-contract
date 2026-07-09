-- =============================================================================
-- 条款库菜单功能清理脚本
-- 执行前请先备份数据库；用于已有环境移除历史条款库管理菜单、按钮权限、
-- 角色菜单关系和业务模块菜单关系。
-- =============================================================================

DROP TEMPORARY TABLE IF EXISTS tmp_template_clause_menu_ids;
DROP TEMPORARY TABLE IF EXISTS tmp_template_clause_menu_roots;

CREATE TEMPORARY TABLE tmp_template_clause_menu_ids (
  MENU_ID DECIMAL(20, 0) PRIMARY KEY
);

CREATE TEMPORARY TABLE tmp_template_clause_menu_roots (
  MENU_ID DECIMAL(20, 0) PRIMARY KEY
);

INSERT IGNORE INTO tmp_template_clause_menu_ids (MENU_ID) VALUES
  (1556611201180213248),
  (1556611201180213249),
  (1556611201180213250),
  (1556611201180213251),
  (1556611201180213252),
  (1556611201180213253),
  (1557346743895293953);

INSERT IGNORE INTO tmp_template_clause_menu_roots (MENU_ID) VALUES
  (1556611201180213248);

INSERT IGNORE INTO tmp_template_clause_menu_roots (MENU_ID)
SELECT MENU_ID
FROM sys_menu
WHERE MENU_NAME IN ('条款库管理')
   OR PATH IN ('templateClause', 'templateClauseType')
   OR COMPONENT IN ('template/templateClause/index', 'template/templateClauseType/index')
   OR PERMS LIKE 'template:templateClause:%'
   OR PERMS LIKE 'template:templateClauseType:%';

INSERT IGNORE INTO tmp_template_clause_menu_ids (MENU_ID)
SELECT MENU_ID
FROM tmp_template_clause_menu_roots;

INSERT IGNORE INTO tmp_template_clause_menu_ids (MENU_ID)
SELECT m.MENU_ID
FROM sys_menu m
JOIN tmp_template_clause_menu_roots roots ON m.PARENT_ID = roots.MENU_ID;

INSERT IGNORE INTO tmp_template_clause_menu_ids (MENU_ID)
SELECT child.MENU_ID
FROM sys_menu child
JOIN sys_menu parent ON child.PARENT_ID = parent.MENU_ID
JOIN tmp_template_clause_menu_roots roots ON parent.PARENT_ID = roots.MENU_ID;

DELETE bmm
FROM sys_business_module_menu bmm
JOIN tmp_template_clause_menu_ids ids ON bmm.MENU_ID = CAST(ids.MENU_ID AS CHAR);

DELETE rm
FROM sys_role_menu rm
JOIN tmp_template_clause_menu_ids ids ON rm.MENU_ID = ids.MENU_ID;

DELETE m
FROM sys_menu m
JOIN tmp_template_clause_menu_ids ids ON m.MENU_ID = ids.MENU_ID;

DROP TEMPORARY TABLE IF EXISTS tmp_template_clause_menu_ids;
DROP TEMPORARY TABLE IF EXISTS tmp_template_clause_menu_roots;
