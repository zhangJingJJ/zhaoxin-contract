-- Remove the obsolete log warning/event log menu from existing databases.
-- Menu ID: 1714562115328233474, name: 日志预警, path: contractLog.

DELETE FROM `sys_business_module_menu`
WHERE `MENU_ID` = '1714562115328233474';

DELETE FROM `sys_role_menu`
WHERE `MENU_ID` = 1714562115328233474;

DELETE FROM `sys_menu`
WHERE `MENU_ID` = 1714562115328233474
   OR (`MENU_NAME` = '日志预警' AND `PATH` = 'contractLog');
