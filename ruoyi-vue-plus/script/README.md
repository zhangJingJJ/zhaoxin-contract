# 目录结构说明

```
.
...
├── docker           # 系统部署包
│    ├── backup             # 部分备份脚本，需要设置好数据库用户名密码等参数才能使用
│    ├── nginx              # nginx配置文件，前端代码部署在这里，onlyoffice插件部署在这里
│    ├── redis              # redis配置文件，需要配置可读写
│    ├── server1            # 合同系统配置文件，配置文件路径、数据库、onlyoffice、邮件等
│    ├── xxljob             # xxljob配置文件，数据库等
│    └── docker-compose     # docker-compose配置文件
├── xxljobDocker     # xxljob打包镜像dockerfile,没有做代码修改无需打包。
├── zxcmDocker       # 合同打包镜像dockerfile文件，里面用到libreoffice已废弃，里面用到go语言
                     # 打包的runner文件（用于java代码加密）可以去掉。

...
```