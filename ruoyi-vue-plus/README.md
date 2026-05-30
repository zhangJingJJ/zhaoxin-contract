<div align="center">

# 肇新合同管理系统（开源版）

**Zhaoxin Contract Management System — Open Source Edition**

[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Java](https://img.shields.io/badge/Java-11-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.6.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Vue](https://img.shields.io/badge/Vue-2.6-42b883.svg)](https://v2.vuejs.org/)
[![Activiti](https://img.shields.io/badge/Activiti-6.x-005571.svg)](https://www.activiti.org/)

[![Build](https://img.shields.io/github/actions/workflow/status/zhaoxinms/zxcm-contract/build.yml?branch=master)](../../actions)
[![Stars](https://img.shields.io/github/stars/zhaoxinms/zxcm-contract?style=social)](../../stargazers)
[![Issues](https://img.shields.io/github/issues/zhaoxinms/zxcm-contract.svg)](../../issues)
[![Last Commit](https://img.shields.io/github/last-commit/zhaoxinms/zxcm-contract.svg)](../../commits)

由 **山西肇新科技有限公司** 出品 · 官网 [zhaoxinms.com](http://zhaoxinms.com)

> 我们立志打造**国内最好的合同系统**。本系统是目前国内开源最好的合同管理系统。

[功能截图](#-功能截图) · [在线体验](#-在线体验) · [快速开始](#快速开始) · [文档](#-文档)

</div>

---

> 📌 **仓库地址中的 `zhaoxinms/zxcm-contract` 为占位**，请在正式发布后替换为真实的 GitHub 组织/仓库名（涉及徽章与链接）。

---

## 项目简介

肇新合同管理系统是一套面向企业的合同全生命周期管理平台，覆盖合同起草、模板管理、审批流转、用印、履约、归档等核心环节。

山西肇新科技有限公司成立于 2021 年，专注合同系统领域。本仓库开源的是产品 **早期版本（0.9）的核心模块**，用于技术交流与学习参考。

> ⚠️ **版本说明**
> - 本仓库对应 **2021—2022 年** 的版本，仅包含当时的**核心模块（并非全部功能）**。
> - 公司最新版本（2026 年）已迭代至 **2.x**，采用全新架构并集成 AI 能力（详见下文）。最新版与本开源版本在架构和功能上存在较大差异。

## 🖼 功能截图

> 📸 截图待补充。以下为占位，请将对应图片放入 `docs/images/` 目录后替换链接。

| 合同起草 | 流程设计器 |
|---|---|
| ![合同起草](docs/images/screenshot-draft.png) | ![流程设计器](docs/images/screenshot-workflow.png) |

| 在线编辑（OnlyOffice） | 合同台账与看板 |
|---|---|
| ![在线编辑](docs/images/screenshot-editor.png) | ![台账看板](docs/images/screenshot-dashboard.png) |

| 合同模板与条款库 | 合同审批与用印 |
|---|---|
| ![模板条款](docs/images/screenshot-template.png) | ![审批用印](docs/images/screenshot-approval.png) |

## 🌐 在线体验

> 🔧 在线 Demo 待补充。

- 演示地址：_待补充_
- 演示账号：_待补充_

> 演示环境仅供功能预览，数据会定期重置，请勿录入真实数据。

## 技术栈（开源版 0.9）

| 分类 | 技术选型 | 说明 |
|---|---|---|
| 后端框架 | Spring Boot 2.6.x | Java 11 |
| 权限认证 | Sa-Token + JWT | 无状态 Token |
| 数据库 | MySQL 8.x | |
| 缓存 | Redis | 会话、分布式锁、限流 |
| ORM | MyBatis-Plus 3.5.x | |
| 工作流 | Activiti 6.x | 合同审批流程 |
| 在线编辑 | OnlyOffice / WPS | 合同文档在线编辑、多人协同 |
| 文件存储 | 本地文件系统 | |
| 前端框架（PC） | Vue 2.6 + Element UI 2.15 | `zxcm-ui` 模块 |
| 部署 | Docker + Compose | 容器化部署 |

> 本系统基于优秀的开源框架 [RuoYi-Vue-Plus](https://gitee.com/JavaLionLi/RuoYi-Vue-Plus)（MIT 协议）二次开发，在此致谢。

## ✨ 核心优势

本系统是目前 **国内开源最好的合同管理系统**，相较于通用后台脚手架，重点沉淀了合同领域的专业能力：

- **📝 合同在线编辑（OnlyOffice + WPS 双引擎）**
  集成 OnlyOffice 实现合同文档的在线编辑、多人协同与回调保存；同时内置 WPS 开放平台对接能力。
  > ⚠️ 说明：本开源版本中的 WPS 对接基于 WPS 早期开放接口实现，WPS 官方现已切换为新版接口，**旧接口已不可用**，仅作历史参考。推荐使用 OnlyOffice 方案。

- **🔍 合同字段变更追踪（@Compare）**
  内置基于注解的对象差异比对工具（`@Compare`），自动追踪合同/变更单的字段变化，只返回有变化的字段（支持字典值翻译、日期格式化），快速定位改动点，用于变更审批的差异展示。

- **🧩 合同模板与要素库**
  支持合同模板、条款库（`TemplateClause`）、条款类型、合同要素（`TemplateElement`）、模板使用范围与版本（发布/停用）管理，实现“拼装式”起草。

- **🔄 合同全生命周期流程**
  基于 Activiti 工作流，覆盖起草 → 审批 → 用印（印章类型、盖章顺序、双章上传）→ 复核 → 变更 → 归档的完整流转，并通过领域事件（`ContractEvent`）驱动状态扭转。

- **🗂️ 合同档案与借阅管理**
  合同归档、密级管理（`SECRET_LEVEL`）、借阅申请与归还、工作交接，满足企业合规与内控要求。

- **📊 台账与看板**
  合同台账、统计看板（`DashboardController`），多维度掌握合同执行情况。

- **📄 文档处理能力**
  集成 docx4j、iText、POI 等，支持 Word/Excel/PDF 解析、文档合并（`DocMergeUtil`）、模板渲染与导出。

- **📨 多渠道通知**
  邮件 + 短信（sms4j）通知，覆盖审批、到期等关键节点提醒。

## 🚀 最新版本（2.x）架构 —— 全新 AI 解决方案

公司最新的 **2.x 版本采用最新技术架构，是一套以 AI 为核心的合同解决方案**。除合同全生命周期管理外，重点能力包括：

- **🤖 AI 智能合同**：聊天助手、合同智能预审、履约任务自动生成、基于 RAG 的知识库问答。
- **📑 合同智能比对**：版本差异比对、条款变更追踪，快速定位风险点。
- **🏢 企业级集成**：企业微信 / 钉钉 / 飞书 三端打通。

最新版本（2.x）技术方案：

| 分类 | 技术选型 | 版本 | 说明 |
|---|---|---|---|
| 前端框架 | Vue 3 + Vite | 3.x / 5.x | 组合式 API，`<script setup>` |
| UI 组件库 | Element Plus | 2.x | 主题色 `#4361ee` |
| 状态管理 | Vuex 4.x（PC）/ Pinia 2.x（移动端） | | |
| 路由 | Vue Router | 4.x | |
| 后端框架 | Spring Boot | 3.2.x | Java 17 |
| 权限认证 | Sa-Token + JWT | | 无状态 Token，支持多端 |
| 数据库 | MySQL | 8.x | |
| 缓存 | Redis | 6.x | 会话、分布式锁、限流 |
| ORM | MyBatis-Plus | 3.x | 分页、Lambda 查询 |
| 工作流 | Flowable | 6.x | 合同审批 / 变更 / 用印流程 |
| 文件存储 | 本地文件系统 | | 上传文件落盘，支持配置存储路径 |
| 在线编辑 | OnlyOffice | | 合同文档在线编辑 |
| AI 能力 | OpenAI 兼容接口 | | 聊天助手、预审、履约任务、RAG 知识库 |
| 企业通讯 | 企业微信 / 钉钉 / 飞书 | | OAuth 登录、组织架构同步、消息推送 |
| 部署 | Docker + Compose | | 容器化一键部署 |

> 如需了解或试用最新 2.x 版本，欢迎访问官网 [zhaoxinms.com](http://zhaoxinms.com)。

## 模块结构

整体结构以 **合同业务模块** 为核心，基础框架统一收敛到 `ruoyi-base` 之下，目录更清晰：

```
ruoyi-vue-plus (root)
├── ruoyi-admin            # 启动入口、Web 控制层
├── ruoyi-base             # 基础框架聚合（基于 RuoYi-Vue-Plus）
│   ├── ruoyi-common       # 通用工具
│   ├── ruoyi-framework    # 框架核心配置
│   ├── ruoyi-system       # 系统管理（用户、角色、菜单、字典等）
│   ├── ruoyi-generator    # 代码生成器
│   └── ruoyi-tenant       # 多租户支持
├── zxcm-contract          # ★ 合同核心业务（合同、模板、条款、要素、档案、比对等）
├── zxcm-form              # 动态表单
├── zxcm-workflow          # 合同工作流（基于 Activiti）
├── zxcm-notify            # 消息通知（邮件、短信）
├── zxcm-third             # 第三方能力
│   └── zxcm-excel         # Excel/Word 导入导出
└── zxcm-ui                # PC 前端（Vue 2 + Element UI）
```

### 基础框架模块（`ruoyi-base`，基于 RuoYi-Vue-Plus）

| 模块 | 说明 |
|---|---|
| `ruoyi-common` | 通用工具 |
| `ruoyi-framework` | 框架核心配置 |
| `ruoyi-system` | 系统管理（用户、角色、菜单、字典等） |
| `ruoyi-generator` | 代码生成器 |
| `ruoyi-tenant` | 多租户支持 |

### 合同业务模块（核心）

| 模块 | 说明 |
|---|---|
| `zxcm-contract` | 合同核心业务（合同、模板、条款、要素、档案、借阅、比对、在线编辑等） |
| `zxcm-form` | 动态表单 |
| `zxcm-workflow` | 合同工作流（基于 Activiti，审批/用印/变更） |
| `zxcm-notify` | 消息通知（邮件、短信） |
| `zxcm-third/zxcm-excel` | Excel / Word 导入导出 |

### 前端

| 目录 | 说明 |
|---|---|
| `zxcm-ui` | 本版本 PC 前端（Vue 2 + Element UI） |

## 📚 文档

完整文档位于 [`docs/`](docs/) 目录：

| 文档 | 内容 |
|---|---|
| [架构说明](ARCHITECTURE.md) | 模块结构、依赖、关键设计、请求链路（开发者 / AI 友好概览） |
| [核心实现逻辑](docs/核心实现.md) | 智能比对、事件驱动生命周期、工作流联动、编号引擎的实现剖析 |
| [技术文档（架构）](docs/技术文档.md) | 技术栈、模块结构、模块依赖、关键设计 |
| [开发与运行文档](docs/开发运行文档.md) | 本地环境搭建、后端/前端运行、计划任务、常见问题 |
| [服务器部署文档](docs/服务器部署文档.md) | Docker + Compose 容器化部署、上线安全清单 |
| [数据库初始化](docs/数据库初始化.md) | 初始化脚本说明与导入步骤、默认账号 |
| [数据库设计](docs/数据库设计.md) | 表分组、通用字段、业务域说明 |

## 🤝 参与贡献

欢迎任何形式的贡献！参与前请阅读：

| 文档 | 内容 |
|---|---|
| [贡献指南](CONTRIBUTING.md) | 如何提 Issue / PR、代码与提交规范 |
| [行为准则](CODE_OF_CONDUCT.md) | 社区行为准则 |
| [安全策略](SECURITY.md) | 如何报告安全漏洞 |
| [更新日志](CHANGELOG.md) | 版本变更记录 |

## 快速开始

### 环境要求

- JDK 11
- Maven 3.8+
- MySQL 8.x
- Redis
- Node.js（前端）
- OnlyOffice（合同在线编辑，可选）

详细步骤见 [开发与运行文档](docs/开发运行文档.md)。

### 数据库初始化

```bash
# 创建数据库（utf8mb4）后导入初始化脚本
mysql -u <账号> -p zxcm < script/sql/zxcm_init.sql
# 可选：补全字段注释
mysql -u <账号> -p zxcm < script/sql/zxcm_patch_comments.sql
```

完整说明见 [数据库初始化](docs/数据库初始化.md)。

### 后端启动

```bash
# 1. 修改配置文件中的数据库、Redis 等连接信息
#    ruoyi-admin/src/main/resources/application-dev.yml

# 2. 编译并启动
mvn clean package -DskipTests
java -jar ruoyi-admin/target/zxcm-admin.jar
```

后端默认端口 8080。

### 前端启动

```bash
cd zxcm-ui
npm install
npm run dev
```

前端默认端口 80，默认账号 `zxcmAdmin` / `admin123`（首次登录请立即修改）。

### Docker 部署

部署脚本与编排文件位于 `script/` 目录，完整步骤见 [服务器部署文档](docs/服务器部署文档.md)。

> 📌 部署前请务必修改 `script/docker-compose.yml` 与各 `application-*.yml` 中的默认账号、密码与密钥。

## 配置安全提示

开源版本中的数据库账号、密码、控制台账号、JWT 密钥等均为**占位/默认值**，请在实际部署前全部替换为自己的安全配置，切勿在生产环境直接使用默认值。

## 开源协议

本项目基于 [MIT 协议](LICENSE) 开源。

```
Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
```

## 关于我们

**山西肇新科技有限公司**，成立于 2021 年，专注合同管理系统领域，立志打造国内最好的合同系统。

- 🌐 官网：[http://zhaoxinms.com](http://zhaoxinms.com)

欢迎 Star、Issue 与 PR，一起把开源合同系统做得更好。
