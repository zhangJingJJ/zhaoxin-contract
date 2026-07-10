-- 将原“审签跟踪”菜单调整为“我的合同”。
UPDATE sys_menu
SET menu_name = '我的合同'
WHERE menu_id = 1565272183973126145;

-- 初始化演示用户的快捷入口文案同步为“我的合同”。
UPDATE sys_user
SET config_json = REPLACE(config_json, '合同审签跟踪', '我的合同')
WHERE config_json LIKE '%合同审签跟踪%';

-- 清理参数设置表中已无运行时读取的旧配置。
DELETE FROM sys_config
WHERE config_key IN (
  'sys.stampApply.auto',
  'sys.index.skinName',
  'sys.index.sideTheme',
  'sys.account.registerUser',
  'sys.reviewSuccess.auto'
);
