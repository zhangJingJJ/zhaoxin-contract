<div align="center">

# 肇新合同管理系统（开源版）

**Zhaoxin Contract Management System — Open Source Edition**

[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![CI](https://github.com/zhaoxinms/zxcm-contract/actions/workflows/ci.yml/badge.svg)](../../actions/workflows/ci.yml)
[![CodeQL](https://github.com/zhaoxinms/zxcm-contract/actions/workflows/codeql.yml/badge.svg)](../../actions/workflows/codeql.yml)
[![Java](https://img.shields.io/badge/Java-11-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.6.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Vue](https://img.shields.io/badge/Vue-2.6-42b883.svg)](https://v2.vuejs.org/)
[![Activiti](https://img.shields.io/badge/Activiti-6.x-005571.svg)](https://www.activiti.org/)

[![Stars](https://img.shields.io/github/stars/zhaoxinms/zxcm-contract?style=social)](../../stargazers)
[![Issues](https://img.shields.io/github/issues/zhaoxinms/zxcm-contract.svg)](../../issues)
[![Last Commit](https://img.shields.io/github/last-commit/zhaoxinms/zxcm-contract.svg)](../../commits)

由 **山西肇新科技有限公司** 出品 · 官网 [zhaoxinms.com](http://zhaoxinms.com)

🏢 **商用级合同管理系统 · 已交付数十家企业客户的生产验证之作**

[功能截图](#-功能截图) · [在线体验](#-在线体验) · [快速开始](#快速开始) · [文档](#-文档)

</div>

---

> 📌 **仓库地址中的 `zhaoxinms/zxcm-contract` 为占位**，请在正式发布后替换为真实的 GitHub 组织/仓库名（涉及徽章与链接）。

---

## 项目简介

肇新合同管理系统是一套面向企业的**商用级**合同全生命周期管理平台，覆盖合同起草、模板管理、审批流转等核心环节。该系统经过真实生产环境打磨，**已交付数十家企业客户**稳定使用，并非演示或脚手架项目。

山西肇新科技有限公司成立于 2021 年，专注合同系统领域。本仓库开源的是经过商用验证的产品 **早期版本（0.9）的核心模块**，源自实际交付的商业系统，可作为企业级合同管理的技术参考与二次开发基础。

> ⚠️ **版本说明**
> - 本仓库对应 **2021—2022 年** 的版本，仅包含当时的**核心模块**。
> - 公司最新版本（2026 年）已迭代至 **2.x**，内核已全面采用最新技术重写，并集成 AI 能力（详见下文）。最新版与本开源版本在架构和功能上存在较大差异。

## 🖼 功能截图

> 📸 截图待补充。发布前建议将截图放入 `docs/images/` 目录，并按下表文件名更新为真实图片。

| 截图 | 建议文件名 |
|---|---|
| 合同起草 | `screenshot-draft.png` |
| 流程设计器 | `screenshot-workflow.png` |
| 在线编辑（OnlyOffice） | `screenshot-editor.png` |
| 合同台账与看板 | `screenshot-dashboard.png` |
| 合同模板管理 | `screenshot-template.png` |
| 合同审批 | `screenshot-approval.png` |

## 🌐 在线体验

> 🔧 在线 Demo 建设中。

- 演示地址：_建设中_
- 演示账号：_建设中_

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
| 企业通讯 | 钉钉开放平台 / JustAuth | 钉钉组织架构与用户同步，可选 OAuth 登录、消息推送 |
| 部署 | Docker + Compose | 容器化部署 |

> 本系统基于优秀的开源框架 [RuoYi-Vue-Plus](https://gitee.com/JavaLionLi/RuoYi-Vue-Plus)（MIT 协议）二次开发，在此致谢。

## ✨ 核心优势

本系统相较于通用后台脚手架，重点沉淀了合同领域的专业能力：

- **📝 合同在线编辑（OnlyOffice + WPS 双引擎）**
  集成 OnlyOffice 实现合同文档的在线编辑、多人协同与回调保存；同时内置 WPS 开放平台对接能力。
  > ⚠️ 说明：本开源版本中的 WPS 对接基于 WPS 早期开放接口实现，WPS 官方现已切换为新版接口，**旧接口已不可用**，仅作历史参考。推荐使用 OnlyOffice 方案。

- **🧩 合同模板管理（上传式）**
  支持合同模板的上传、使用范围与版本（发布/停用）管理，按合同类型组织模板库，起草时一键引用。
  > ℹ️ 说明：商业版还包含条款库、要素库与模板在线设计/文档合成等"拼装式"起草能力；**开源版聚焦上传式模板管理**，在线设计与合成功能未包含在本仓库。

- **🔄 合同全生命周期流程（基于 Activiti 工作流）**
  内置自研流程引擎与设计器，支持起草 → 审批 → 用印（盖章/上传双章）→ 履行的完整闭环流转，并通过领域事件（`ContractEvent`）驱动状态扭转、记录全程节点日志。
  > ℹ️ 说明：商业版还包含复核、变更、履约、合同借阅归档、历史合同导入、合同交接等扩展环节；**开源版聚焦"起草 → 审批 → 用印 → 履行"核心闭环**，上述扩展环节的前后端未包含在本仓库。

- **🔢 合同编号规则引擎**
  可视化配置编号规则（前缀、日期、按主体/类型/年月维度的独立流水、自动重置），规则解释执行 + 同步事务保证并发下编号唯一，业务零代码适配任意编号规范。

- **🛡️ 相对方资信核查（天眼查集成）**
  对接天眼查开放接口，录入合同相对方时一键自动带出工商基本信息（统一社会信用代码、法人、注册资本、经营状态等），并按需拉取股东、主要人员、经营异常、被执行人、失信、违法、动产抵押等风险信息，自动给相对方打上「正常 / 被执行 / 重大违法」信用标记，把风险核查前置到合同起草环节。
  > ℹ️ 说明：该能力默认关闭，需在「系统设置 - 参数设置」中启用并填写自己的天眼查 token；内置 `demoMode` 演示数据开关，未购买接口时也可预览效果。

- **📊 看板与台账**
  合同统计看板（`DashboardController`），按草拟 / 审批 / 履行 / 完结多维度掌握合同执行情况。

- **📄 文档处理能力**
  集成 docx4j、iText、POI 等，支持 Word/Excel/PDF 解析、文档合并（`DocMergeUtil`）、模板渲染与导出。

- **📨 多渠道通知**
  邮件 + 短信（sms4j）通知，覆盖审批、到期等关键节点提醒。

- **🏢 钉钉组织与用户同步**
  保留 `zxcm-third/zxcm-syncData` 模块，支持从钉钉通讯录同步部门、用户和第三方账号映射到系统用户；用户管理页在开启钉钉配置后显示"同步钉钉"入口，可选配钉钉 OAuth 登录与消息推送。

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
| 状态管理 | Vuex 4.x | | |
| 路由 | Vue Router | 4.x | |
| 后端框架 | Spring Boot | 3.2.x | Java 17 |
| 权限认证 | Sa-Token + JWT | | 无状态 Token，登录鉴权 |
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
├── zxcm-contract          # ★ 合同核心业务（合同、模板、在线编辑等）
├── zxcm-form              # 合同类型配置
├── zxcm-workflow          # 合同工作流（基于 Activiti）
├── zxcm-notify            # 消息通知（邮件、短信）
├── zxcm-third             # 第三方能力
│   ├── zxcm-excel         # Excel/Word 导入导出
│   └── zxcm-syncData      # 钉钉组织架构 / 用户同步、第三方账号映射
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
| `zxcm-contract` | 合同核心业务（合同、模板、在线编辑等） |
| `zxcm-form` | 合同类型配置 |
| `zxcm-workflow` | 合同工作流（基于 Activiti，审批/用印/变更） |
| `zxcm-notify` | 消息通知（邮件、短信） |
| `zxcm-third/zxcm-excel` | Excel / Word 导入导出 |
| `zxcm-third/zxcm-syncData` | 钉钉组织架构 / 用户同步、第三方账号映射 |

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
| [系统初始化文档](docs/系统初始化文档.md) | 首次登录后的租户、组织、角色、合同类型、流程、模板、编号规则配置 |
| [流程配置说明](docs/流程配置说明.md) | 流程设计器、岗位变量、角色审批、学校/学院等复杂负责层级配置 |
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
# 创建数据库（utf8mb4）后导入初始化脚本（已含字段注释补全）
mysql -u <账号> -p zxcm < script/sql/zxcm_init.sql
```

完整说明见 [数据库初始化](docs/数据库初始化.md)。本地开发时请注意 `application-dev.yml` 中的默认库名，建议统一改为 `zxcm`。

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

### 系统初始化

首次登录后，请继续完成租户、部门、岗位、角色、用户、签约主体、合同类型、审批流程、编号规则、合同模板等基础配置。

完整步骤见 [系统初始化文档](docs/系统初始化文档.md)。

### Docker 部署

部署脚本与编排文件位于 `script/` 目录，完整步骤见 [服务器部署文档](docs/服务器部署文档.md)。

> 📌 部署前请务必修改 `script/docker-compose.yml` 与各 `application-*.yml` 中的默认账号、密码与密钥。

## 配置安全提示

开源版本中的数据库账号、密码、控制台账号、JWT 密钥等均为**占位/默认值**，请在实际部署前全部替换为自己的安全配置，切勿在生产环境直接使用默认值。

## 开源协议

本项目基于 [MIT 协议](LICENSE) 开源，允许商业使用、修改、分发、再许可和销售软件副本。

任何副本或实质部分必须保留 [LICENSE](LICENSE)、[NOTICE.md](NOTICE.md)、源代码/文档/界面中已有的版权与归属标记，包括“肇新合同管理系统”“山西肇新科技有限公司”版权声明以及 RuoYi-Vue-Plus 来源声明。

MIT 协议不授予商标或品牌背书权，未经书面许可，不得使用“肇新”“肇新合同管理系统”“山西肇新科技有限公司”等名称或标识暗示官方授权、认证、合作或背书。

```
Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
```

## 关于我们

**山西肇新科技有限公司**，成立于 2021 年，专注合同管理系统领域，立志打造国内最好的合同系统。多年来已为数十家企业客户交付商用合同管理系统，积累了扎实的合同业务沉淀与工程经验。

- 🌐 官网：[http://zhaoxinms.com](http://zhaoxinms.com)

欢迎 Star、Issue 与 PR，一起把开源合同系统做得更好。
