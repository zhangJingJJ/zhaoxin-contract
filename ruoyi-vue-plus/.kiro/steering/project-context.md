---
inclusion: always
---

# 项目背景 / Project Context

## 公司信息 / Company

- 公司名称：山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
- 成立时间：2021 年
- 主营业务：合同管理系统 (Contract Management System)
- 官网：http://zhaoxinms.com
- 愿景：励志打造国内最好的合同系统

## 本仓库定位 / Repository Positioning

- 本仓库是合同系统的 **早期版本 (0.9)**，现用于 **开源**。
- 公司最新版本（2026 年）已迭代到 **2.x**，与本仓库代码不同。
- 技术底座：基于开源框架 **RuoYi-Vue-Plus**（MIT 协议）二次开发，后端 Spring Boot + 前端 Vue/Element UI。

## 前端代码说明 / Frontend Note

- `zxcm-ui`：**本项目（0.9 版本）的 PC 前端代码**，属于本开源项目（原名 `ruoyi-ui`，已重命名）。
- `zxcm-ui-v3`：**最新 2.x 版本的前端代码，仅供参考，不属于本项目**。开源时应排除。
- `zxcm-mobile`：移动端前端（未纳入 git 跟踪），开源范围需确认。

## 后端模块结构 / Backend Modules

整体已整理：基础框架收敛到 `ruoyi-base` 聚合模块下，突出合同业务模块。

### 有效模块（git 跟踪、被 pom.xml 引用、含源码）
- 启动入口：`ruoyi-admin`
- 基础框架聚合 `ruoyi-base/`（基于 RuoYi-Vue-Plus）：
  `ruoyi-common`、`ruoyi-framework`、`ruoyi-system`、`ruoyi-generator`、`ruoyi-tenant`
  - 注意：这 5 个模块的 parent 需用 `<relativePath>../../pom.xml</relativePath>` 指向根 pom。
- 合同业务模块：`zxcm-contract`、`zxcm-form`、`zxcm-workflow`、`zxcm-notify`、`zxcm-third`（仅 `zxcm-excel` 子模块含源码）

### 核心优势（用于宣传）
- 合同在线编辑：OnlyOffice + WPS 双引擎（WPS 为旧接口，官方已切换新接口，旧接口不可用，仅供参考）。
- 合同智能比对（`@Compare` 注解 + `CompareUtils`）。
- 合同模板/条款库/要素库（拼装式起草）。
- 全生命周期流程（Activiti：起草→审批→用印→复核→变更→归档）。
- 合同档案与借阅（密级管理）。
- 台账与看板、文档处理（docx4j/iText/POI、DocMergeUtil）、邮件+短信通知。

### 遗留/无用目录（未被 git 跟踪、未被任何 pom 引用、仅剩 `target/` 构建产物与 Eclipse 元数据）
`ruoyi-oss`、`ruoyi-job`、`ruoyi-extend`、`zxcm-comparsion`、`zxcm-lucene`、
`zxcm-search`、`zxcm-wps`、`zxcm-report`、`zxcm-license`，
以及 `zxcm-third` 下的无源码子目录：`zxcm-api`、`zxcm-qywx`、`zxcm-qywx-demo`、`zxcm-syncData`。
这些是早期开发遗留，属于“不需要的后端模块”，开源前应清理。

## 最新版本（2.x）架构 / Latest 2.x Architecture

最新 2.x 版本是以 AI 为核心的合同解决方案，技术栈：Vue 3 + Vite、Element Plus、
Vuex4(PC)/Pinia2(移动)、Vue Router 4、Spring Boot 3.2.x (Java 17)、Sa-Token+JWT、
MySQL 8、Redis 6、MyBatis-Plus 3、Flowable 6、本地文件存储、OnlyOffice、
OpenAI 兼容 AI（聊天助手/预审/履约任务/RAG 知识库）、企业微信/钉钉/飞书、Docker+Compose。
亮点：AI 解决方案 + 合同智能比对。README 已在“最新版本（2.x）架构”章节体现。

## 开源准备工作进度 / Open Source Progress

1. [x] 清理不需要的后端模块（已删除遗留目录与无源码子模块，并清理 target/）。
2. [x] 为所有源码文件添加统一版权标识（857 个 Java 文件，脚本：`script/add_license_header.py` + `script/license-header.txt`，幂等，置于文件顶部）。
3. [x] 更新 LICENSE（补充公司版权与“打造国内最好的合同系统”愿景，保留 RuoYi-Vue-Plus MIT 归属）。
4. [x] 重写 README（合同系统介绍 + 0.9 技术栈 + 2.x AI 架构 + 模块结构 + 快速开始）。
5. [x] 清理配置文件敏感信息（db/控制台/JWT/docker-compose 改为占位值）。
6. [x] 排除非本项目代码（`zxcm-ui-v3`、`zxcm-mobile` 加入 .gitignore）。
7. [x] 代码质量与功能清理（2026-05 轮次）：
   - **XXL-JOB 恢复为可用的计划任务机制**：原 `@XxlJob` 注解被注释、`xxl-job-core` 依赖随
     `ruoyi-job` 删除而丢失、无执行器配置（实际不工作）。现已：根 pom + `ruoyi-framework`
     引入 `xxl-job-core 2.3.0`；新增 `XxlJobConfig`（`@ConditionalOnProperty xxl.job.enabled`）；
     启用 `archiveReturnHandler`、`errorMsgScheduleHandler` 两个真实 handler；
     SQL 仅保留这 2 个任务定义（删除 demo/无代码 handler：demoJobHandler/taskRemindHandler/
     luceneCreateIndex/syncDing/qualificationsReturnHander）；在《开发运行文档》新增「八、计划任务（XXL-JOB）」章节。
   - **删除死代码**：`ModelerController.java`、`ModelEditorJsonRestResource.java`（整文件注释）；
     `ExcelChangeToSql.java`、`ExcelCompare.java`（test 目录下含硬编码个人路径的 main 脚本，非测试）；
     `comparePRO.vue`（孤立页面，泄露第三方合合 intsig 付费 API 的 app-key/app-secret，无路由引用）。
   - **日志规范化**：全后端（除 zxcm-third 第三方 easypoi）`e.printStackTrace()`→SLF4J `log.error(描述, e)`，
     冗余的（紧邻已有日志）直接删除；`System.out.println` 调试输出→`log.debug`；保留启动 banner。
   - **新增机密清理（关键）**：`zxcm_init.sql` 中的真实密钥全部置空——腾讯短信 accessKeyId/Secret/sdkAppId、
     天眼查 token；删除 29 条 `sys_err_log` 演示日志（含 JWT 片段/内网地址）；清除内网 IP
     `192.168.1.105`(xxl_job_group/registry)、`121.5.233.137`(Java 注释)、`10.58.50.71`(邮件URL)。
   - **前端**：删除 `vue.config.js` 第三方 `/hehe→intsig` 代理、修正 `devtool` 写法、
     `package.json` repository 改为公司地址；清理 ~15 处活跃 `console.log`。
   - 注：`zxcm-ui` 未安装 node_modules，前端未跑 ESLint（改动均为简单语句删除，已过 IDE 诊断）。
8. [x] 作者标签归一化 + SQL 机密复审（2026-05 轮次）：
   - 将我方开发者个人 `@author`（xiaolei/pengju.liao/yueyang/风轻云淡/H/Z/huibi/lyyz/zhaoff/
     Administrator/xiaowd/gfchen）统一替换为 `zhaoxinms`，共 168 个文件；
     **保留第三方开源署名**（JueYue/easypoi、Tijs Rademakers/henryyan/Activiti、
     ruoyi/Lion Li/芋道源码/Yjoioooo/zhengjie、jeecg-boot/wangshuai、zhujie、zyqok/@Compare、
     bubao 及前端 JS 库作者，未改动）。
构建验证：`mvn -o clean compile` 全模块 BUILD SUCCESS。

## 标杆开源建设进度 / Flagship Open Source Progress

9. [x] 移除积木报表（JimuReport，AGPL/商业双协议）：删除未被引用的 `JiMuReportMapper`
   （含 `@Select("${sql}")` 任意 SQL 执行接口）、`application.yml` 的 `/jmreport/**` 放行。
10. [x] 新增社区健康文件：`CONTRIBUTING.md`、`CODE_OF_CONDUCT.md`、`SECURITY.md`、`CHANGELOG.md`、
    `.github/ISSUE_TEMPLATE/`（bug/feature/config）、`.github/PULL_REQUEST_TEMPLATE.md`。
11. [x] CI：`.github/workflows/build.yml`（后端 mvn compile + 前端 lint）。
12. [x] README 增强：补全真实徽章（build/stars/issues/last-commit，仓库名 `zhaoxinms/zxcm-contract` 为占位待替换）、
    新增「功能截图」占位（`docs/images/`，待补图）、「在线体验」占位（Demo 待补充）、顶部导航与「参与贡献」索引。
13. [x] AI 友好：根目录新增 `llms.txt`（结构化项目地图）+ `ARCHITECTURE.md`（模块/依赖/关键设计/请求链路）。
    - 英文 README 暂不做（按要求）。
    - 待用户补充：产品截图、在线 Demo 地址、GitHub 真实仓库名（替换徽章/链接占位）。
14. [x] 核心实现文档 `docs/核心实现.md`（提升成熟度可信度）：剖析 4 个标志性设计——
    合同智能比对（@Compare 注解+反射）、领域事件驱动生命周期（ContractEvent/ContractEventEnum +
    @EventListener 记节点日志）、工作流联动（AuditFlowEvent + instanceId 关联 + FlowEndListener 回调
構建验证：`mvn -o clean compile` 全模块 BUILD SUCCESS。

## 死功能与授权/加密模块清理（2026-05 轮次）

15. [x] **澄清并修正"智能比对"表述**：`@Compare`/`CompareUtils` 是**对象字段级变更追踪**（活跃，用于变更单差异），
    并非文档级比对；README/核心实现.md/images 已据实改为「合同字段变更追踪」。
16. [x] **移除已死的文档比对功能**（后端 `zxcm-comparsion` 早已删除，前端是调用死接口的孤儿）：
    删除 `zxcm-ui/src/views/compare/`（index/compareDialog/reviewCompareDialog/fileUpload）与
    `zxcm-ui/src/views/tool/pdfCompare/`（index/compareDialog/showTwoPdf）整两个目录；
    删除后端 `CommonController` 的 `/common/upload/compare`；删除 SQL `合同比对` 菜单。
    死接口：`/compare/fileCompare`、`/compare/sealCompare`、`/compare/reviewCompare`。
17. [x] **移除系统授权 + 代码加密/混淆**：删除 ruoyi-admin/pom.xml 的 Allatori `exec-maven-plugin`
    （引用不存在的 allatori_crack.jar）、`RuoYiApplication` 的 `//license` 注释、SQL `系统授权信息`
    （license/license）菜单；script/README 去除 go-runner 加密说明。
18. [x] **SQL 菜单引用连带清理**：脚本移除引用已删菜单（license `1594961630725447681`、
    compare `1592466543902830593`）的 48 条 `sys_business_module_menu` + 6 条 `sys_role_menu` 孤儿映射。
19. [x] **首个单元测试**：`zxcm-contract` 引入 junit-jupiter，新增 `CompareUtilsTest`（9 用例，全绿），
    用桩 `DictService` 注入 Spring 上下文，验证字段差异/字典翻译/日期格式化/忽略字段/新建场景等。
    运行方式：`mvn -o test -Dtest=CompareUtilsTest -Dsurefire.failIfNoSpecifiedTests=false`（需走 reactor）。

构建验证：`mvn -o clean compile` 全模块 BUILD SUCCESS；`CompareUtilsTest` 9/9 通过。

## 死菜单与前端孤儿清理（2026-05 轮次）

20. [x] **清理 31 个死菜单**：开源版 `zxcm-ui` 仅含完整产品的页面子集，但 SQL 种子带着完整菜单树，
    导致 78 个页面菜单中 31 个（40%）指向不存在的前端页面（用印/复核/变更/资质申请借阅/纠纷/履行/
    各类报表/协同/超期提醒等，前后端均未开源）。用脚本按"视图文件是否存在"判定 + 级联（子权限 F、
    空目录 M），移除 **124 行 sys_menu + 352 行 sys_role_menu + 1029 行 sys_business_module_menu**，
    并校验 0 死菜单、0 孤儿映射残留。
21. [x] **清理前端孤儿**：删除 25 个无任何视图引用的 `src/api/*.js` 桩（review/seal/changeForm/
    qualification/disputeNode/report 等）+ 4 个 import 已失效的死组件（`components/Process/*`、
    `TreeSelect/deptSelect.vue`）。**关键**：用 grep 复核真实 import 后，发现并恢复了被误删但仍被
    存活页面引用的 `conf/seal.js`（deptTreeSelect）与 `tianyan/index.js`（天眼查查询）。
    全前端 `@/api` import 校验：0 broken。
22. [x] **README 据实修正**：全生命周期描述改为"起草→审批→归档核心闭环"，并注明用印/复核/变更等
    扩展环节前端未含在开源版；新增"合同编号规则引擎"亮点条目。
23. [x] **天眼查集成已从 git 历史还原为亮点**：此前是"活页面调用未开源后端"的半死集成，
    现已从 `b049fb8` 恢复 `TycController`（`zxcm-contract` 下 `com.ruoyi.conf.controller`，
    提供 `/conf/tyc/searchCompany`、`/conf/tyc/basicInfo`），与存活的前端页面（相对方录入"自动录入信息"、
    `ZnQcc` 工商信息组件）接口对齐。详见后文「天眼查集成找回」轮次。

构建验证：`mvn -o clean compile` 全模块 BUILD SUCCESS；前端 0 broken import。

## OnlyOffice 在线编辑功能找回（2026-05 轮次）

24. [x] **从 git 历史恢复 OnlyOffice 完整功能**（此前被 `4558ec5 去掉无用功能` 误删，导致开源版只剩
    配置/数据库字段/部署脚本的空壳，前端编辑器组件、后端回调闭环全缺，是"半死的头号优势功能"）。
    - 后端：从 `b049fb8` 恢复整个 `com.ruoyi.onlyoffice` 包（~50 文件）+ zxcm-contract 下
      `com.ruoyi.wps` 包（`WpsController` 提供 `/wps/weboffice/getConfig|geturl`、
      `OnlyofficeCallbackController` 处理 `/onlyofficeCallback` 保存、`JwtManager`、domain/enums）。
      仅一处依赖修复：`ChangeFileToPDFService` 把 `org.thymeleaf.util.StringUtils.substring`
      换成 JDK `String.substring`（避免引入 thymeleaf 直接依赖）。已补版权头。
    - 配置：`onlyoffice.*`（domain/port/callbackUrl/secret/plugin）已在 application-dev/prod.yml 中（占位）。
    - 前端：从 `b049fb8` 恢复 `components/wps/` 编辑器组件集（onlyoffice.vue/contractFileEdit/View/Revise/
      fileView/templateMerge/TemplateDesign 等 16 文件）+ `utils/onlyofficeUtil` + `api/tool/wps.js` +
      `api/contract/wordEditor.js` + 完整版 `contractDraft/info/index.vue`/`editInfo.vue`；
      在 `router/index.js` 注册 `/contractFileEdit`、`/contractFileView`、`/contractFileRevise`、
      `/fileView`、`/WordEditor/TemplateDesign` 路由（跳过不存在的 collab/Synergy）。
    - 校验：后端 BUILD SUCCESS；前端 0 broken import；前后端接口一致
      （`tool/wps.js` ↔ `WpsController` 的 weboffice/getConfig|geturl）。
    - 注：WPS 旧接口随包一并恢复（`WpsController`/`WpsCallbackController` 等），保持编译，
      但 WPS 官方已切新接口、旧接口不可用，README 已注明仅作参考；推荐 OnlyOffice。

构建验证：`mvn -o clean compile` 全模块 BUILD SUCCESS；前端 0 broken import。

## 天眼查集成找回 + CI 取舍 + 仓库属性（2026-05 轮次）

25. [x] **从 git 历史恢复天眼查后端，标记为亮点**（闭环原待办 #23）：从 `b049fb8` 恢复
    `zxcm-contract/.../conf/controller/TycController.java`（`/conf/tyc/searchCompany`、
    `/conf/tyc/basicInfo`），与存活前端（相对方"自动录入信息"`searchCompany`、`ZnQcc` 的
    `getTycBasicInfo`、`api/tianyan/index.js`）接口对齐。
    - 依赖核查：`TContractCounterpart`(含 lastCredit/tycResult/creditStatus)、`PartnerEnums.creditStatusEnums`、
      `TContractCounterpartMapper`、`DictService`、`SpringUtils`、hutool `HttpUtil` 均在现有代码库；
      `sys.tianyancha.enable/token/usccEnable/demoMode` 配置项 SQL 已存在（占位/false）。
    - 改动：补版权头 + `@author zhaoxinms`；`@Value("${tianyancha.url:...}")` 加默认值（天眼查开放接口地址），
      避免未配置时启动失败；移除未使用的 `RuoYiConfig config` 注入；demoMode 演示 JSON 精简、去除
      真实企业冗长经营范围/被执行人证件号片段（保留结构）。
    - 定位为「相对方资信核查」亮点：README 核心优势新增条目、ARCHITECTURE 关键设计 + conf 包说明、
      llms.txt 核心能力、CHANGELOG Added 均已补充。默认关闭、token 占位、内置 demoMode。
26. [x] **CI 取舍——删除而非修复**（用户决定）：原 `.github/workflows/build.yml` 用 `-DskipTests` 且
    `npm run lint || true`（绿徽章无意义、不跑新单测）。按用户意见直接删除 workflow 文件、移除 README
    顶部 build 徽章、删除 CHANGELOG「计划中」的 CI 条目。CONTRIBUTING 中本地 `npm run lint` 实践保留。
    （dependabot、ROADMAP 用户明确不做。）
27. [x] **新增 `.gitattributes`**：统一换行符（LF，.bat 用 CRLF）+ GitHub Linguist 规则——
    `zxcm-ui/public|src/lib|src/static`、`*.min.*`、editor-app/diagram-viewer/pdfViewer、`script/sql`
    标 `linguist-vendored`，`docs/`、`*.md` 标 `linguist-documentation`，`target/`、`dist/` 标
    `linguist-generated`，使语言占比真实反映自研代码。

构建验证：`mvn -o clean compile` 全模块 BUILD SUCCESS（含恢复的 TycController）。

## 钉钉死功能清理 + 登录建表缺列修复（2026-05 轮次）

28. [x] **去掉钉钉登录与钉钉组织同步**（前端孤儿，后端无实现）：首页/用户管理页存在钉钉登录按钮与
    "同步钉钉"按钮，分别调用 `/syncData/oauth/login/dingtalk`、`/syncData/user/synDingDeptToSys`，
    但全后端搜 `syncData`/`synDingDeptToSys`/`DingTalk` 均 0 匹配（承载该功能的 `zxcm-syncData` 模块此前
    已作为无源码遗留删除）。已删除：`login.vue` 钉钉入口 + `dingdingLogin()` + `dingdingLogo`；
    `system/user/index.vue` "同步钉钉"按钮 + `syncDing()` + `syncDingUser` import + `dingEnabled` computed；
    `store/modules/settings.js` 的 `dingEnabled` 装配（后端 `getConfig` 本就从未返回该字段）；
    孤儿文件 `api/syncData/syncData.js`（及空目录）、`assets/images/dingding.png`；
    根 `pom.xml` 悬空的 `dingtalk` 依赖声明与 `dingtalk.version` 属性（无模块引用）。
    - 注：企业微信（qywx）登录同为后端无实现的孤儿，但当前登录页模板未渲染其按钮，本轮按用户范围只清钉钉，未动 qywx；
      通告表 `DT_TASK_ID`（钉钉撤回消息）仅为列注释，属表结构，未动。
29. [x] **修复登录报错 `Unknown column 'u.reset_password_time'`**：实体 `SysUser.resetPasswordTime`、
    `SysUserMapper.xml`（resultMap + selectUserVo）、`SysLoginService` 密码有效期校验均依赖
    `sys_user.reset_password_time`，但 `zxcm_init.sql` 的 Navicat 导出建表语句漏了该列。已在建表语句补
    `RESET_PASSWORD_TIME datetime NULL DEFAULT NULL COMMENT '上次重置密码的时间'`，并给定位写法的
    `INSERT INTO sys_user` 补一个尾值（列数对齐 27/27）。
    - ⚠️ 脚本修复仅对全新导入生效；**存量库需手动补列**：
      `ALTER TABLE sys_user ADD COLUMN RESET_PASSWORD_TIME datetime NULL DEFAULT NULL COMMENT '上次重置密码的时间';`

构建验证：`mvn -o clean compile` 全模块 BUILD SUCCESS；前端改动 0 诊断、`dingding/syncData/dingEnabled/dingtalk` 全局 0 残留。

- 文档目录 `docs/`，README 已建“📚 文档”索引关联：
  - `docs/技术文档.md`（架构）、`docs/开发运行文档.md`、`docs/服务器部署文档.md`、
    `docs/数据库初始化.md`、`docs/数据库设计.md`。
- 初始化脚本（位于 `script/sql/`，**未被 git 跟踪**，需确认是否纳入开源）：
  - `zxcm_init.sql`：Navicat 导出的全量建表+基础数据（116 张表），已加文档化头注释。
    （原名 `v1.4空数据.sql`，已重命名）。**字段注释补全/修正（ALTER MODIFY COLUMN，
    严格保留原类型仅改 COMMENT，修正 CHANGE_ID/SEAL_FILES_ID 等含义不清注释）已合并到本脚本末尾的
    「字段注释修复 / 补全」段，原独立的 `zxcm_patch_comments.sql` 已删除，一次导入即生效。**
  - `zxcm_truncate.sql`：业务数据清空脚本（原名 `v1.4清空脚本`，已加头注释）。
- 默认管理员：`zxcmAdmin` / `admin123`（文档中已提示首次登录立即修改）。
- 注意：SQL 内置演示数据含个人信息（姓名/手机号，存于流程定义 JSON），开源前建议脱敏。

## 隐私清理与版本（已完成）/ Privacy Cleanup & Versioning

- 版本统一为 **0.9**（应用 version、swagger version、SQL 头注释、前端 package.json、
  docker 镜像 tag 均已从 1.4/1.3/4.0.1 调整为 0.9）。注：Maven 构建坐标仍保留 `4.0.1s`/`1.1.0s`
  （内部实现版本，未改以避免大范围 pom 变更）。
- 个人隐私信息已全部清除（姓名 范慧斌→管理员、手机号 13671354640→zxcmAdmin、
  个人邮箱 fanhuibin@→admin@、个人 gitee/微信 AGPL 头块整体移除、@author fanhuibin→zhaoxinms）。
  覆盖：SQL 种子数据、54+ Java 文件、application.yml、docker-compose.yml。
- 保留了第三方开源作者署名（JueYue / Tijs Rademakers / henryyan / ruoyi 等），勿删除。
- 演示业务公司信息"深圳博瑞天下科技有限公司"已全部清除：
  公司名→示例科技有限公司、编码 BRTX→DEMO、USCC 91440300MA5DPAJB24→中性占位，
  覆盖 contract_audit_form 与 sys_config（company.name）。
- 残留（非个人/企业隐私，占位）：SQL 中占位身份证号 151515151515151515。
- 构建验证：`mvn -o clean compile` 全模块 BUILD SUCCESS。

## 注意事项 / Notes

- 删除模块前确认未被 pom.xml 引用、未被代码 import。
- `application-dev.yml` / `application-prod.yml` 含明文凭据（如 db root/root、控制台 ruoyi/123456），开源前必须脱敏。
- 代码源文件普遍有 `@author` 个人标签但无统一版权头。
