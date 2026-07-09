# 架构说明 / Architecture

本文面向开发者与 AI 工具，提供项目的结构化概览，帮助快速理解代码组织、模块职责与关键设计。

> 配套阅读：[技术文档](docs/技术文档.md)（更详细的架构）、[数据库设计](docs/数据库设计.md)。
> 核心设计的实现剖析见 [核心实现逻辑](docs/核心实现.md)。

## 一句话定位

肇新合同管理系统是一套面向企业的 **合同全生命周期管理平台**，基于 Spring Boot 2.6 + Vue 2 + Activiti 6，覆盖合同起草、模板拼装、审批用印、履约、归档全流程，开源版对应产品 0.9（2021—2022）的核心模块。

## 技术栈速览

| 层 | 技术 |
|---|---|
| 后端 | Spring Boot 2.6（Java 11）、MyBatis-Plus 3.5、Sa-Token + JWT、Activiti 6 |
| 数据 | MySQL 8、Redis（会话/锁/限流） |
| 前端 | Vue 2.6 + Element UI 2.15（`zxcm-ui`） |
| 在线编辑 | OnlyOffice（推荐）、WPS（旧接口，仅参考） |
| 企业通讯 | 钉钉开放平台 / JustAuth（组织与用户同步，可选 OAuth / 消息推送） |
| 调度 | XXL-JOB |
| 文档处理 | docx4j、iText、Apache POI、EasyPOI |
| 部署 | Docker + Docker Compose |

## 模块结构与依赖

```
ruoyi-vue-plus (root, pom)
├── ruoyi-admin            启动入口 + Web 控制层（打包为 zxcm-admin.jar）
├── ruoyi-base             基础框架聚合（基于 RuoYi-Vue-Plus）
│   ├── ruoyi-common       通用工具、注解、异常、基础类
│   ├── ruoyi-framework    框架配置（Sa-Token、Redis、MyBatis-Plus、XxlJobConfig、异步、AOP）
│   ├── ruoyi-system       系统管理（用户/角色/菜单/字典/部门/岗位/租户/数据管辖）
│   ├── ruoyi-generator    代码生成器
│   └── ruoyi-tenant       多租户
├── zxcm-contract          ★ 合同核心业务
├── zxcm-form              动态表单（合同类型配置）
├── zxcm-workflow          合同工作流（Activiti 引擎 + 流程设计器）
├── zxcm-notify            消息通知（邮件 / 短信 / 系统消息）
└── zxcm-third
    ├── zxcm-excel         Excel/Word 导入导出（EasyPOI 衍生）
    └── zxcm-syncData      钉钉组织架构 / 用户同步、第三方账号映射
前端：zxcm-ui（独立 Vue 2 工程）
```

依赖方向（简化）：`ruoyi-admin` → 各 `zxcm-*` 业务模块 → `ruoyi-framework` → `ruoyi-system` / `ruoyi-common`。业务模块通过 `ruoyi-framework` 间接获得框架能力。

## 核心业务域（zxcm-contract）

包结构以业务域划分（均在 `com.ruoyi` 下）：

| 包 | 职责 |
|---|---|
| `contract` | 合同主体：草拟、审批、用印、借阅、归档、存量、台账、看板 |
| `template` | 模板体系：合同模板、条款库、条款类型、要素、发布/停用、模板审批 |
| `conf` | 配置域：相对方、签约主体、项目、编号规则、档案库、文件、工作交接、相对方资信核查（天眼查 `TycController`） |
| `report` | 报表：审签情况、台账导出 |
| `event` | 领域事件：`ContractEvent` + `ContractEventEnum` 驱动状态扭转 |
| `util` | 工具：`compare`（@Compare 智能比对）、`WpsUtil`、文档处理 |

## 关键设计

- **合同智能比对**：`@Compare` 注解标注需追踪的字段，`CompareUtils` 反射比对新旧对象，只返回有变化的字段，用于变更单的条款差异定位。
- **拼装式起草**：模板（`TemplateContract`）+ 条款库（`TemplateClause`）+ 要素（`TemplateElement`）组合生成合同。
- **流程驱动**：基于 Activiti 6，`zxcm-workflow` 内含自研流程设计器（`engine/designer`、`engine/modeler`）、监听器（会签/或签/抄送）、自定义流程图生成。业务侧通过 `business/service` 与合同状态联动。
- **事件驱动状态机**：合同状态变更通过 Spring 事件（`ContractEvent`）解耦发布/订阅。
- **多租户**：`ruoyi-tenant` 提供租户隔离，计划任务按租户循环执行。
- **相对方资信核查**：`TycController`（`/conf/tyc/*`）对接天眼查开放接口，录入相对方时自动带出工商基本信息并按需拉取风险信息（被执行/失信/违法等），落库缓存（10 天内复用，`forceUpdate` 可强刷）并给相对方打信用标记；默认关闭、token 占位、内置 `demoMode` 演示开关。
- **钉钉组织与用户同步**：`zxcm-third/zxcm-syncData` 对接钉钉通讯录，同步部门、用户与第三方账号映射；用户管理页提供"同步钉钉"入口，定时任务 handler 为 `syncDing`。
- **计划任务**：XXL-JOB 执行器（`XxlJobConfig`，`@ConditionalOnProperty xxl.job.enabled`），内置 `archiveReturnHandler`（档案归还）、`errorMsgScheduleHandler`（日志清理）。

## 请求主链路

```
浏览器 (zxcm-ui)
  → vue-cli devServer 代理 /dev-api
    → Spring Boot (ruoyi-admin, :8080)
      → Sa-Token 鉴权过滤
        → Controller（@Api/@SaCheckPermission）
          → Service（业务 + 事务）
            → MyBatis-Plus Mapper → MySQL
          ↘ 领域事件 / Activiti 流程 / 通知 / Redis 缓存
```

## 启动入口与配置

- 启动类：`ruoyi-admin/src/main/java/com/ruoyi/RuoYiApplication.java`
- 主配置：`ruoyi-admin/src/main/resources/application.yml`（+ `application-dev.yml` / `application-prod.yml`）
- 默认 Profile：`dev,workflow`（见根 `pom.xml` profiles）
- 后端端口 8080，前端端口 80，默认账号 `zxcmAdmin` / `admin123`

## 构建与运行

```bash
mvn -o clean compile          # 离线编译全部模块
mvn clean package -DskipTests # 打包，产物 ruoyi-admin/target/zxcm-admin.jar
cd zxcm-ui && npm install && npm run dev   # 前端
```

详见 [开发与运行文档](docs/开发运行文档.md)。
