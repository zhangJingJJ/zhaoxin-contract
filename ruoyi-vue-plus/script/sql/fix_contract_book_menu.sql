-- 合同台账菜单修复：
-- 1. 将旧“合同统计”改名为“合同台账”
-- 2. 将入口从 /report/book 移到 /contract/book
-- 3. 隐藏旧“统计报表”父级菜单
-- 4. 补齐已有角色和租户模块的菜单关系

SET @contract_menu_id := 1559045044382101506;
SET @book_menu_id := (
  SELECT menu_id
  FROM (
    SELECT menu_id
    FROM sys_menu
    WHERE perms = 'contract:report:list'
       OR component IN ('contract/book/index', 'report/book/index')
       OR menu_name IN ('合同统计', '合同台账')
    ORDER BY CASE WHEN menu_name = '合同台账' THEN 0 ELSE 1 END, menu_id
    LIMIT 1
  ) book_menu
);
SET @book_menu_id := IFNULL(@book_menu_id, 1867000000000000001);

INSERT INTO sys_menu (
  menu_id, menu_name, parent_id, order_num, path, component, query_param,
  is_frame, is_cache, menu_type, visible, status, perms, icon,
  create_by, create_time, update_by, update_time, remark, tenant_flag
)
SELECT
  @book_menu_id, '合同台账', @contract_menu_id, 4, 'book', 'contract/book/index', NULL,
  1, 0, 'C', '0', '0', 'contract:report:list', 'list',
  'zxcmAdmin', NOW(), 'zxcmAdmin', NOW(), '合同台账菜单', '2'
WHERE NOT EXISTS (
  SELECT 1 FROM sys_menu WHERE menu_id = @book_menu_id
);

UPDATE sys_menu
SET menu_name = '合同台账',
    parent_id = @contract_menu_id,
    order_num = 4,
    path = 'book',
    component = 'contract/book/index',
    query_param = NULL,
    is_frame = 1,
    is_cache = 0,
    menu_type = 'C',
    visible = '0',
    status = '0',
    perms = 'contract:report:list',
    icon = 'list',
    update_by = 'zxcmAdmin',
    update_time = NOW(),
    remark = '合同台账菜单',
    tenant_flag = '2'
WHERE menu_id = @book_menu_id;

UPDATE sys_menu
SET visible = '1',
    status = '1',
    update_by = 'zxcmAdmin',
    update_time = NOW()
WHERE menu_name = '统计报表'
  AND menu_type = 'M';

UPDATE notify_template
SET url = '/contract/book'
WHERE url = '/report/book';

UPDATE sys_user
SET config = REPLACE(config, '/report/book', '/contract/book')
WHERE config LIKE '%/report/book%';

INSERT INTO sys_business_module_menu (
  id, create_by, create_time, update_by, update_time, del_flag, remark, menu_id, module_id
)
SELECT
  1867000000000000000 + (CAST(module_list.module_id AS UNSIGNED) % 1000000000000000),
  'zxcmAdmin', NOW(), 'zxcmAdmin', NOW(), '0', NULL, CAST(@book_menu_id AS CHAR), module_list.module_id
FROM (
  SELECT DISTINCT module_id
  FROM sys_business_module_menu
  WHERE menu_id IN (CAST(@contract_menu_id AS CHAR), '1559793561455198208', '1565272183973126145')
    AND del_flag = '0'
) module_list
LEFT JOIN sys_business_module_menu existing_book
  ON existing_book.menu_id = CAST(@book_menu_id AS CHAR)
  AND existing_book.module_id = module_list.module_id
  AND existing_book.del_flag = '0'
WHERE existing_book.id IS NULL;

INSERT INTO sys_business_module_menu (
  id, create_by, create_time, update_by, update_time, del_flag, remark, menu_id, module_id
)
SELECT
  1867000000000001999,
  'zxcmAdmin', NOW(), 'zxcmAdmin', NOW(), '0', NULL, CAST(@book_menu_id AS CHAR), '1545614447077617665'
WHERE NOT EXISTS (
  SELECT 1
  FROM sys_business_module_menu
  WHERE menu_id = CAST(@book_menu_id AS CHAR)
    AND module_id = '1545614447077617665'
    AND del_flag = '0'
);

INSERT INTO sys_role_menu (role_id, menu_id, tenant_id)
SELECT DISTINCT rm.role_id, @book_menu_id, rm.tenant_id
FROM sys_role_menu rm
LEFT JOIN sys_role_menu existing_book
  ON existing_book.role_id = rm.role_id
  AND existing_book.tenant_id = rm.tenant_id
  AND existing_book.menu_id = @book_menu_id
WHERE rm.menu_id IN (@contract_menu_id, 1559793561455198208, 1565272183973126145)
  AND existing_book.menu_id IS NULL;
