# script 目录说明

本目录存放部署、打包和数据库初始化相关资产。发布和部署前请优先阅读 [`docs/服务器部署文档.md`](../docs/服务器部署文档.md)。

## 目录结构

```text
script
├── docker-compose.yml              # Docker Compose 编排文件
├── docker-compose-linux-x86_64     # Linux x86_64 docker-compose 可执行文件
├── setup                           # 历史部署备忘，包含 Docker/OnlyOffice 手工配置说明
├── bin
│   ├── package.bat                 # Windows 后端生产 Profile 打包脚本
│   ├── clean.bat                   # 清理脚本
│   └── config.xml                  # 历史打包/混淆配置
└── sql
    ├── zxcm_init.sql               # 数据库初始化脚本
    └── zxcm_truncate.sql           # 业务数据清空脚本，执行前必须备份
```

## 常用入口

### 数据库初始化

```bash
mysql -u root -p zxcm < script/sql/zxcm_init.sql
```

完整步骤见 [`docs/数据库初始化.md`](../docs/数据库初始化.md)。

### 后端打包

Windows 可执行：

```bat
script\bin\package.bat
```

等价 Maven 命令：

```bash
mvn clean package -DskipTests -P prod
```

产物为：

```text
ruoyi-admin/target/zxcm-admin.jar
```

### Docker Compose 部署

编排文件：

```text
script/docker-compose.yml
```

该 Compose 文件默认使用 `/docker` 作为宿主机部署目录，并挂载 MySQL、Redis、Nginx、后端配置、上传文件等目录。首次部署前需要准备这些目录和配置文件，完整步骤见 [`docs/服务器部署文档.md`](../docs/服务器部署文档.md)。

### 系统初始化

服务启动并导入数据库后，还需要在系统内完成租户、组织、角色、用户、签约主体、合同类型、流程、编号规则、模板等配置。完整步骤见 [`docs/系统初始化文档.md`](../docs/系统初始化文档.md)。
