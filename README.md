# 前后端分离用户管理系统

技术栈：Nuxt 3 + Tailwind CSS v3 + shadcn-vue（radix-vue）+ Pinia + TypeScript；Spring Boot 2.7 + MyBatis-Plus + MySQL 8.0；接口统一前缀 `/api`。

## 环境要求

- Node.js 18+、npm
- JDK 11+
- Maven 3.6+
- MySQL 8.0

## 1. 数据库

1. 启动 MySQL，执行脚本：

   `sql/schema.sql`

2. 按需修改后端数据源（默认库名 `user_manage`，用户 `root` / 密码 `root`）：

   `backend/src/main/resources/application.yml`

3. 初始化管理员：**admin / 123456**（脚本已插入一条 BCrypt 密码）。

## 2. 启动后端

```bash
cd backend
mvn spring-boot:run
```

默认端口：**8080**，上下文路径 `/`，即登录地址示例：`http://localhost:8080/api/user/login`。

## 3. 启动前端

```bash
cd frontend
npm install
npm run dev
```

默认 Nuxt 开发地址：**http://localhost:3000**。

若后端不是 `http://localhost:8080/api`，可设置环境变量：

```bash
set NUXT_PUBLIC_API_BASE=http://你的主机:端口/api
npm run dev
```

（Linux/macOS 使用 `export NUXT_PUBLIC_API_BASE=...`）

## 4. 功能说明

- 登录：账号密码校验，成功后 JWT 写入 Pinia，并同步 `localStorage`；全局路由守卫未登录跳转 `/login`；布局内可退出登录。
- 用户管理：分页列表、用户名/手机号/状态筛选、新增/编辑（弹窗）、单删与批量删除（二次确认）、行内启用/禁用切换。
- 后端列表与详情接口均不返回密码字段。

## 5. 接口文档

见项目根目录 **`docs/API.md`**。

## 6. 目录结构

```
UserMange/
├── backend/          # Spring Boot 工程
├── frontend/         # Nuxt 3 工程
├── sql/schema.sql    # 建库建表与初始数据
└── docs/API.md       # 接口对接说明
```
