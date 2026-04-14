# 前后端接口对接文档

- **Base URL**：`{后端地址}/api`（示例：`http://localhost:8080/api`）
- **统一响应**（JSON）：

```json
{
  "code": 200,
  "msg": "success",
  "data": {}
}
```

- `code === 200` 表示业务成功；非 200 时 `msg` 为错误说明。
- 除登录外，需在请求头携带：`Authorization: Bearer {token}`

---

## 1. 登录

- **POST** `/user/login`
- **Body（JSON）**

| 字段     | 类型   | 说明     |
|----------|--------|----------|
| username | string | 用户名   |
| password | string | 密码     |

- **成功 data**

| 字段  | 类型   | 说明        |
|-------|--------|-------------|
| token | string | JWT         |
| user  | object | 用户信息（无 password） |

`user`：`id`, `username`, `phone`, `status`

---

## 2. 用户分页列表

- **GET** `/user/list`
- **Query**

| 参数     | 类型   | 必填 | 说明                |
|----------|--------|------|---------------------|
| current  | long   | 否   | 当前页，默认 1      |
| size     | long   | 否   | 每页条数，默认 10   |
| username | string | 否   | 用户名模糊          |
| phone    | string | 否   | 手机号模糊          |
| status   | int    | 否   | 0 禁用 / 1 启用     |

- **成功 data**

```json
{
  "records": [
    {
      "id": 1,
      "username": "admin",
      "phone": "13800138000",
      "status": 1,
      "createTime": "2026-04-14T10:00:00"
    }
  ],
  "total": 100,
  "current": 1,
  "size": 10
}
```

---

## 3. 用户详情（编辑回显，无密码）

- **GET** `/user/detail/{id}`
- **成功 data**：`id`, `username`, `phone`, `status`, `createTime`, `updateTime`

---

## 4. 新增用户

- **POST** `/user/add`
- **Body（JSON）**

| 字段     | 类型   | 说明        |
|----------|--------|-------------|
| username | string | 用户名，必填 |
| password | string | 密码，6–16 位 |
| phone    | string | 手机号，11 位国内号 |
| status   | int    | 0 禁用 / 1 启用 |

---

## 5. 编辑用户

- **PUT** `/user/update`
- **Body（JSON）**

| 字段     | 类型   | 说明                          |
|----------|--------|-------------------------------|
| id       | long   | 必填                          |
| username | string | 必填                          |
| password | string | 可选；不传或空则不修改；填则 6–16 位 |
| phone    | string | 必填                          |
| status   | int    | 0 / 1                         |

---

## 6. 单条删除

- **DELETE** `/user/delete/{id}`

---

## 7. 批量删除

- **POST** `/user/deleteBatch`
- **Body（JSON）**

```json
{ "ids": [1, 2, 3] }
```

---

## 8. HTTP 状态与错误

- 参数校验失败、业务异常：多为 **400**，body 仍为 `{ code, msg, data }`。
- 未登录或 token 无效：**401**，body 同上（由 JWT 拦截器写入）。

---

## 9. 跨域

后端已配置 CORS，开发环境下前端可直连后端 Base URL。
