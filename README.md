# 校园失物招领管理系统（后端）

## 一、项目介绍

校园失物招领管理系统是一个基于 Spring Boot 开发的校园信息管理项目，用于管理校园内失物和招领信息，帮助用户发布、查询和管理物品信息。

后端提供 RESTful API，为前端页面提供数据支持，并通过 JWT 实现用户身份认证和权限控制。

## 二、技术栈

- Java 21
- Spring Boot 4
- MyBatis
- MySQL 8
- JWT
- Maven
- RESTful API

## 三、主要功能

### 1. 用户管理
- 用户登录与身份认证
- 用户信息查询
- 用户角色管理
- 管理员用户管理
- 用户权限控制

### 2. 失物信息管理
- 发布失物信息
- 查询失物信息
- 分页查询
- 关键词搜索
- 编辑和删除失物信息

### 3. 招领信息管理
- 发布招领信息
- 查询招领信息
- 分页查询
- 关键词搜索
- 编辑和删除招领信息

### 4. 图片管理
- 上传物品图片
- 图片格式和大小限制
- 图片访问与展示
- 编辑时更换图片

### 5. 权限与安全
- JWT Token 身份认证
- 管理员和普通用户角色区分
- 普通用户只能修改和删除自己发布的信息
- 联系方式脱敏展示
- 查看完整联系方式需要确认
- 未授权请求拦截

## 四、项目结构

```text
campus-lost-found/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/campuslostfound/
│       │       ├── common/       # 统一响应与分页结果
│       │       ├── config/       # 配置类
│       │       ├── controller/   # 控制器
│       │       ├── dto/          # 数据传输对象
│       │       ├── entity/       # 实体类
│       │       ├── interceptor/  # 拦截器
│       │       ├── mapper/       # MyBatis 数据访问层
│       │       ├── service/      # 业务逻辑层
│       │       └── utils/        # 工具类
│       └── resources/
│           └── application.properties
├── pom.xml
└── README.md
```

## 五、运行环境

- JDK 21
- Maven
- MySQL 8
- IntelliJ IDEA

## 六、本地运行

### 1. 克隆项目

```bash
git clone https://github.com/6666Apex/campus-lost-found.git
```

### 2. 创建数据库

在 MySQL 中创建数据库：

```sql
CREATE DATABASE campus_lost_found
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
```

项目运行所需的数据表需要根据实际 SQL 建表脚本初始化。

### 3. 配置环境变量

启动后端前，需要配置以下环境变量：

```text
DB_URL=jdbc:mysql://localhost:3306/campus_lost_found?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
DB_USERNAME=你的MySQL用户名
DB_PASSWORD=你的MySQL密码
JWT_SECRET=你自己生成的至少32字节随机密钥
```

注意：不要将真实数据库密码和 JWT 密钥提交到 GitHub。

### 4. 启动项目

使用 IntelliJ IDEA 打开项目，等待 Maven 依赖加载完成，然后运行 Spring Boot 启动类。

默认后端地址：

http://localhost:8080

## 七、前端项目

前端项目使用 Vue 3、Vite 和 Element Plus 开发：

https://github.com/6666Apex/campus-lost-found-frontend

## 八、项目说明

本项目为个人实战学习项目，涵盖 Spring