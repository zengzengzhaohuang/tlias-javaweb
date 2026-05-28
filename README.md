# tlias-javaweb

Tlias 智能学习辅助系统后端项目，基于 Spring Boot、MyBatis 和 MySQL。

## 项目内容

- 员工、部门、班级、学员管理
- 登录认证与 JWT 校验
- 操作日志与登录日志记录
- 文件上传与阿里云 OSS 集成

## 本地运行

1. 创建并配置 `tlias` 数据库。
2. 配置数据库环境变量：`DB_URL`、`DB_USERNAME`、`DB_PASSWORD`。
3. 配置 JWT 签名环境变量：`JWT_SIGN_KEY`。
4. 如需使用 OSS 上传，配置环境变量 `OSS_ACCESS_KEY_ID` 和 `OSS_ACCESS_KEY_SECRET`。
5. 启动 Spring Boot 应用。
