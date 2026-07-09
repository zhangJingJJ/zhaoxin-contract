-- =============================================================================
-- 项目管理功能清理脚本
-- 执行前请先备份数据库；用于已有环境移除历史项目管理菜单、权限、字典和项目主数据表。
-- =============================================================================

SET @project_menu_ids = (
  SELECT GROUP_CONCAT(menu_id)
  FROM sys_menu
  WHERE menu_name = '项目管理'
     OR path IN ('project', 'confProject', 'conf/project')
     OR component IN ('conf/project/index', 'conf/confProject/index')
     OR perms LIKE 'conf:project:%'
     OR perms LIKE 'conf:confProject:%'
);

DELETE rm
FROM sys_role_menu rm
JOIN sys_menu m ON rm.menu_id = m.menu_id
WHERE m.menu_name = '项目管理'
   OR m.path IN ('project', 'confProject', 'conf/project')
   OR m.component IN ('conf/project/index', 'conf/confProject/index')
   OR m.perms LIKE 'conf:project:%'
   OR m.perms LIKE 'conf:confProject:%'
   OR (FIND_IN_SET(m.parent_id, @project_menu_ids) > 0);

DELETE FROM sys_menu
WHERE menu_name = '项目管理'
   OR path IN ('project', 'confProject', 'conf/project')
   OR component IN ('conf/project/index', 'conf/confProject/index')
   OR perms LIKE 'conf:project:%'
   OR perms LIKE 'conf:confProject:%'
   OR (FIND_IN_SET(parent_id, @project_menu_ids) > 0);

DELETE FROM sys_dict_data
WHERE dict_type IN (
  'CONF_PROJECT_TYPE',
  'CONF_PROJECT_STATUS',
  'PROJECT_YWGK',
  'PROJECT_YWLX',
  'PROJECT_HYLX',
  'MONEY_TYPE'
);

DELETE FROM sys_dict_type
WHERE dict_type IN (
  'CONF_PROJECT_TYPE',
  'CONF_PROJECT_STATUS',
  'PROJECT_YWGK',
  'PROJECT_YWLX',
  'PROJECT_HYLX',
  'MONEY_TYPE'
);

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  ',{"key":"project","title":"项目管理","to":"/conf/project","permission":"conf:project:list"}',
  ''
)
WHERE CONFIG LIKE '%"key":"project"%';

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  '{"key":"project","title":"项目管理","to":"/conf/project","permission":"conf:project:list"},',
  ''
)
WHERE CONFIG LIKE '%"key":"project"%';

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  '{"key":"project","title":"项目管理","to":"/conf/project","permission":"conf:project:list"}',
  ''
)
WHERE CONFIG LIKE '%"key":"project"%';

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  ',{"key":"confProject","title":"项目管理","to":"/confProject","permission":"conf:confProject:list"}',
  ''
)
WHERE CONFIG LIKE '%"key":"confProject"%';

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  '{"key":"confProject","title":"项目管理","to":"/confProject","permission":"conf:confProject:list"},',
  ''
)
WHERE CONFIG LIKE '%"key":"confProject"%';

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  '{"key":"confProject","title":"项目管理","to":"/confProject","permission":"conf:confProject:list"}',
  ''
)
WHERE CONFIG LIKE '%"key":"confProject"%';

DROP TABLE IF EXISTS conf_project;
