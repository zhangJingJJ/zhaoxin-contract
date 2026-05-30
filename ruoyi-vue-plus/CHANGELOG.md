# 更新日志 / Changelog

本文件记录本项目的所有重要变更。

格式参考 [Keep a Changelog](https://keepachangelog.com/zh-CN/1.0.0/)，
版本号遵循 [语义化版本](https://semver.org/lang/zh-CN/)。

## [Unreleased]

### 计划中
- 在线 Demo 体验环境
- 产品功能截图与架构图
- 核心能力（合同比对、流程引擎、编号规则）单元测试
- CI 持续集成（编译 + Lint）

## [0.9.0] - 2026-05

首个开源发布版本，对应产品 2021—2022 年的核心模块。

### 新增 / Added
- 合同全生命周期：起草、模板拼装、审批、用印、复核、变更、归档
- 合同模板与条款库、要素库（拼装式起草）
- 合同智能比对（`@Compare` 注解 + `CompareUtils`）
- 自研工作流（基于 Activiti 6）：流程设计器、会签/或签、抄送
- 合同档案与借阅（密级管理）、工作交接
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

### 测试 / Tests
- 新增合同字段变更追踪（`CompareUtils`）单元测试（9 个用例）

### 安全 / Security
- 清理配置文件、SQL 种子数据中的真实凭据与内网信息（数据库、JWT、短信、天眼查等改为占位/空值）
- 移除个人隐私信息，统一版权头与作者署名

[Unreleased]: http://zhaoxinms.com
[0.9.0]: http://zhaoxinms.com
