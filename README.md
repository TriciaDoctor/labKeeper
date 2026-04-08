# LabKeeper 实验室耗材管理系统

一个前后端分离的实验室耗材管理系统，用于管理实验室耗材的入库、出库及库存状态。

## 项目结构

```
labKeeper/
├── Labkeeper/     # 后端（Spring Boot）
└── keepervue/    # 前端（Vue 2）
```

## 技术栈

### 后端
- Java 17
- Spring Boot 3.2.4
- Spring Security + JWT 认证
- MyBatis + PageHelper
- MySQL

### 前端
- Vue 2
- Vue Router / Vuex
- Element UI
- Axios

## 功能模块

- 登录认证（JWT）
- 仪表板（库存概览）
- 耗材管理（增删改查）
- 耗材分类管理
- 入库管理
- 出库管理
- 用户管理
- 个人资料

## 快速开始

### 环境要求

- JDK 17+
- Node.js 16+
- MySQL 8.0+

### 后端启动

1. 创建数据库并执行初始化脚本：

```bash
mysql -u root -p < Labkeeper/src/main/resources/db_init.sql
```

2. 修改数据库连接配置（`Labkeeper/src/main/resources/application.yml`）：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/lab_keeper
    username: your_username
    password: your_password
```

3. 启动后端：

```bash
cd Labkeeper
mvn spring-boot:run
```

后端默认运行在 `http://localhost:8080/api`

### 前端启动

```bash
cd keepervue
npm install
npm run serve
```

前端默认运行在 `http://localhost:8081`

## 项目截图

> 待补充

## License

MIT
