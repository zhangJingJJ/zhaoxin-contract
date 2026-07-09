# 更新日志 / Changelog

本文件记录本项目的所有重要变更。

格式参考 [Keep a Changelog](https://keepachangelog.com/zh-CN/1.0.0/)，
版本号遵循 [语义化版本](https://semver.org/lang/zh-CN/)。

## [Unreleased]

### 新增 / Added
- 恢复钉钉组织与用户同步能力：重新接入 `zxcm-third/zxcm-syncData` 后端模块、`/syncData/user/synDingDeptToSys`
  接口、用户管理页"同步钉钉"按钮和 `dingEnabled` 前端配置装配。

### 修复 / Fixed
- 修复钉钉同步旧逻辑的可用性问题：异步任务补齐租户上下文、同步锁前置防止重复触发、配置缺失时给出明确错误；
  同步用户时保留已有角色，部门 / 用户 / 负责人映射增加空值保护与自愈处理，默认未开启钉钉时不影响系统启动。
- 修复登录报错 `Unknown column 'u.reset_password_time'`：`zxcm_init.sql` 的 `sys_user`
  建表语句缺少 `RESET_PASSWORD_TIME` 列（实体 `SysUser`、`SysUserMapper.xml`、`SysLoginService`
  密码有效期校验均依赖该列）。已补列定义并对齐 `INSERT` 值；存量库需执行
  `ALTER TABLE sys_user ADD COLUMN RESET_PASSWORD_TIME datetime NULL DEFAULT NULL COMMENT '上次重置密码的时间';`

### 计划中
- 在线 Demo 体验环境
- 产品功能截图与架构图
- 核心能力（合同比对、流程引擎、编号规则）单元测试

## [0.9.0] - 2026-05

首个开源发布版本，对应产品 2021—2022 年的核心模块。

### 新增 / Added
- 合同全生命周期：起草、模板拼装、审批、用印、复核、变更、归档
- 合同模板与条款库、要素库（拼装式起草）
- 合同智能比对（`@Compare` 注解 + `CompareUtils`）
- OnlyOffice 在线编辑：合同文档在线编辑/预览/修订、文档合成、回调保存（`com.ruoyi.onlyoffice` + `com.ruoyi.wps` 后端 + `components/wps` 前端编辑器）
- 自研工作流（基于 Activiti 6）：流程设计器、会签/或签、抄送
- 合同档案与借阅（密级管理）、工作交接
- 相对方资信核查：天眼查集成（`TycController` `/conf/tyc/*`），自动带出工商信息、拉取风险信息并标记信用状态（默认关闭，token 占位，内置 demoMode 演示开关）
- 台账与统计看板
- OnlyOffice 在线编辑、多人协同
- 多渠道通知（邮件、短信、系统消息）
- 多租户、Sa-Token + JWT 鉴权、代码生成器
- XXL-JOB 计划任务（档案归还、日志清理）

### 变更 / Changed
- 基础框架收敛至 `ruoyi-base` 聚合模块，突出合同业务模块
- 版本统一为 0.9

### 移除 / Removed
- 清理早期遗留模块与无源码子目录
- 移除积木报表（JimuReport）相关接口
- 移除泄露第三方付费 API 凭据的孤立页面
- 移除已无后端实现的文档比对功能（前端 compare / pdfCompare 页面、相关菜单与映射）
- 移除系统授权（license）与代码加密/混淆（Allatori）相关模块与构建步骤
- 清理 31 个指向不存在前端页面的死菜单（用印/复核/变更/报表等商业版功能）及其权限、角色/模块映射；同步清理 25 个孤立前端 API 桩与 4 个孤立死组件

### 测试 / Tests
- 新增合同字段变更追踪（`CompareUtils`）单元测试（9 个用例）

### 安全 / Security
- 清理配置文件、SQL 种子数据中的真实凭据与内网信息（数据库、JWT、短信、天眼查等改为占位/空值）
- 移除个人隐私信息，统一版权头与作者署名

[Unreleased]: http://zhaoxinms.com
[0.9.0]: http://zhaoxinms.com
