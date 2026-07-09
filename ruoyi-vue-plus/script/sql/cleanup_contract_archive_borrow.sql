-- =============================================================================
-- 合同借阅/归档菜单功能清理脚本
-- 执行前请先备份数据库；用于已有环境移除历史合同借阅、合同归档、档案分类配置菜单、
-- 权限关系和首页快捷入口。资质借阅菜单不在本脚本清理范围内。
-- =============================================================================

DROP TEMPORARY TABLE IF EXISTS tmp_contract_archive_borrow_menu_ids;
DROP TEMPORARY TABLE IF EXISTS tmp_contract_archive_borrow_menu_roots;

CREATE TEMPORARY TABLE tmp_contract_archive_borrow_menu_ids (
  MENU_ID DECIMAL(20, 0) PRIMARY KEY
);

CREATE TEMPORARY TABLE tmp_contract_archive_borrow_menu_roots (
  MENU_ID DECIMAL(20, 0) PRIMARY KEY
);

INSERT IGNORE INTO tmp_contract_archive_borrow_menu_ids (MENU_ID) VALUES
  (1549295693380354048),
  (1549295693380354049),
  (1549295693380354050),
  (1549295693380354051),
  (1549295693380354052),
  (1549295693380354053),
  (1562090637525630978),
  (1562092787483918337),
  (1562093565669916673),
  (1562093855924142082),
  (1562982454072762369),
  (1567659883433349122),
  (1567660175126220801),
  (1567660336116191234),
  (1567660509173174274),
  (1567660674089013250),
  (1567660819715248130),
  (1567660948258082818),
  (1567666419828314114),
  (1567766715019579393),
  (1567767347080220673),
  (1567767547660226562),
  (1567767687888392194),
  (1567768288575639554),
  (1567768444859600898),
  (1567768607552458753),
  (1567768727228534786),
  (1567778204187181057),
  (1818281966990671873);

INSERT IGNORE INTO tmp_contract_archive_borrow_menu_roots (MENU_ID) VALUES
  (1549295693380354048),
  (1562090637525630978),
  (1562092787483918337),
  (1562093565669916673),
  (1562093855924142082),
  (1562982454072762369);

INSERT IGNORE INTO tmp_contract_archive_borrow_menu_roots (MENU_ID)
SELECT MENU_ID
FROM sys_menu
WHERE MENU_NAME IN ('借阅归档', '借阅申请', '查阅合同', '借阅管理', '合同归档', '档案分类配置')
   OR PATH IN ('borrow', 'contractList', 'borrowManage', 'archives', 'archivesConf')
   OR COMPONENT IN (
     'contract/borrow/index',
     'contract/borrow/myList',
     'contract/borrow/manage',
     'contract/archiveFile/index',
     'conf/archives/index'
   )
   OR PERMS = 'contract/borrow/myList'
   OR PERMS LIKE 'contract:borrow:%'
   OR PERMS LIKE 'contract:archiveFile:%'
   OR PERMS LIKE 'contract:archivesFile:%'
   OR PERMS LIKE 'contract:activeFile:%'
   OR PERMS LIKE 'conf:archives:%';

INSERT IGNORE INTO tmp_contract_archive_borrow_menu_ids (MENU_ID)
SELECT MENU_ID
FROM tmp_contract_archive_borrow_menu_roots;

INSERT IGNORE INTO tmp_contract_archive_borrow_menu_ids (MENU_ID)
SELECT m.MENU_ID
FROM sys_menu m
JOIN tmp_contract_archive_borrow_menu_roots roots ON m.PARENT_ID = roots.MENU_ID;

INSERT IGNORE INTO tmp_contract_archive_borrow_menu_ids (MENU_ID)
SELECT child.MENU_ID
FROM sys_menu child
JOIN sys_menu parent ON child.PARENT_ID = parent.MENU_ID
JOIN tmp_contract_archive_borrow_menu_roots roots ON parent.PARENT_ID = roots.MENU_ID;

DELETE bmm
FROM sys_business_module_menu bmm
JOIN tmp_contract_archive_borrow_menu_ids ids ON bmm.MENU_ID = CAST(ids.MENU_ID AS CHAR);

DELETE rm
FROM sys_role_menu rm
JOIN tmp_contract_archive_borrow_menu_ids ids ON rm.MENU_ID = ids.MENU_ID;

DELETE m
FROM sys_menu m
JOIN tmp_contract_archive_borrow_menu_ids ids ON m.MENU_ID = ids.MENU_ID;

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  ',{"key":"borrow","title":"合同借阅","to":"/borrow/borrow","permission":"contract:borrow:index"}',
  ''
)
WHERE CONFIG LIKE '%"key":"borrow"%';

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  '{"key":"borrow","title":"合同借阅","to":"/borrow/borrow","permission":"contract:borrow:index"},',
  ''
)
WHERE CONFIG LIKE '%"key":"borrow"%';

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  '{"key":"borrow","title":"合同借阅","to":"/borrow/borrow","permission":"contract:borrow:index"}',
  ''
)
WHERE CONFIG LIKE '%"key":"borrow"%';

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  ',{"key":"borrowManage","title":"合同借阅管理","to":"/borrow/borrowManage","permission":"contract:borrow:manage"}',
  ''
)
WHERE CONFIG LIKE '%"key":"borrowManage"%';

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  '{"key":"borrowManage","title":"合同借阅管理","to":"/borrow/borrowManage","permission":"contract:borrow:manage"},',
  ''
)
WHERE CONFIG LIKE '%"key":"borrowManage"%';

UPDATE sys_user
SET CONFIG = REPLACE(
  CONFIG,
  '{"key":"borrowManage","title":"合同借阅管理","to":"/borrow/borrowManage","permission":"contract:borrow:manage"}',
  ''
)
WHERE CONFIG LIKE '%"key":"borrowManage"%';

DROP TEMPORARY TABLE IF EXISTS tmp_contract_archive_borrow_menu_ids;
DROP TEMPORARY TABLE IF EXISTS tmp_contract_archive_borrow_menu_roots;
