

# 电影院管理系统

一个基于前后端分离架构的电影院管理系统，提供完整的电影、影厅、场次、订单和用户管理功能。

## 项目架构

```
├── cinema-admin-frontend    # 影院管理后台前端 (Vue + Element UI)
├── cinema-backend          # 后端服务 (Spring Boot + MyBatis + Shiro)
└── cinema-user-frontend    # 用户端前端 (Vue + Element UI)
```

## 技术栈

### 后端
- **Spring Boot** - 应用程序框架
- **MyBatis** - 数据持久层框架
- **Shiro** - 权限认证框架
- **JWT** - Token 认证
- **Quartz** - 定时任务调度
- **MySQL** - 数据库

### 前端
- **Vue.js** - 渐进式前端框架
- **Element UI** - UI 组件库
- **Axios** - HTTP 请求库
- **Vue Router** - 路由管理
- **Vuex** - 状态管理

## 功能模块

### 管理后台 (cinema-admin-frontend)
- 🎬 电影管理 - 电影信息维护、分类管理
- 🏠 影厅管理 - 影厅信息、座位配置
- 📅 场次管理 - 排片安排
- 🎟 订单管理 - 订单查询、处理
- 👥 用户管理 - 系统用户管理
- 🔐 角色权限 - 权限分配
- 🏢 影院管理 - 影院信息维护

### 用户端 (cinema-user-frontend)
- 🎥 电影浏览 - 正在热映、即将上映、经典电影
- 🔍 电影搜索 - 关键词搜索
- 💺 座位选择 - 在线选座
- 📱 订单支付 - 订单创建与支付
- 📋 订单管理 - 订单查询、取消
- 🏆 票房排行 - 总票房、国内票房、海外票房
- 👤 个人中心 - 用户信息管理

## 项目结构

### 后端结构
```
cinema-backend/
├── src/main/java/com/Yuxuan/cm/
│   ├── BackendApplication.java          # 启动类
│   ├── common/                          # 公共组件
│   │   ├── config/                     # 配置类 (CORS、Quartz、Shiro)
│   │   ├── constant/                   # 常量定义
│   │   ├── exception/                  # 异常处理
│   │   ├── file/                       # 文件上传工具
│   │   ├── page/                       # 分页工具
│   │   ├── response/                   # 统一响应
│   │   └── utils/                      # 工具类
│   ├── controller/                     # 控制器层
│   ├── domain/                         # 实体类
│   ├── mapper/                         # 数据访问层
│   └── service/                        # 业务逻辑层
└── src/main/resources/
    ├── mapper/                         # MyBatis XML 映射文件
    └── application.yml                 # 应用配置
```

### 前端结构
```
cinema-admin-frontend/  /  cinema-user-frontend/
├── src/
│   ├── assets/           # 静态资源
│   ├── components/       # 公共组件
│   ├── plugins/         # 插件配置
│   ├── router/           # 路由配置
│   ├── store/           # 状态管理
│   ├── views/           # 页面视图
│   ├── App.vue          # 根组件
│   └── main.js          # 入口文件
└── public/              # 公共资源
```

## 快速开始

### 环境要求
- JDK 1.8+
- Maven 3.6+
- Node.js 14+
- MySQL 5.7+

### 后端配置

1. 创建数据库并导入数据：
```sql
CREATE DATABASE cinema DEFAULT CHARACTER SET utf8mb4;
# 导入 DB_Cinema.sql 文件
```

2. 修改 `cinema-backend/src/main/resources/application.yml` 数据库配置：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/cinema
    username: your_username
    password: your_password
```

3. 启动后端服务：
```bash
cd cinema-backend
mvn spring-boot:run
```

### 管理后台启动

```bash
cd cinema-admin-frontend
npm install
npm run serve
```

### 用户端启动

```bash
cd cinema-user-frontend
npm install
npm run serve
```

## API 接口

| 模块 | 接口路径 | 描述 |
|------|----------|------|
| 用户 | /sysUser/login | 用户登录 |
| 用户 | /sysUser/register | 用户注册 |
| 电影 | /sysMovie/find | 电影列表 |
| 电影 | /sysMovie/find/rankingList | 票房排行 |
| 影厅 | /sysHall | 影厅管理 |
| 场次 | /sysSession | 场次管理 |
| 订单 | /sysBill | 订单管理 |
| 影院 | /sysCinema | 影院信息 |

## 定时任务

系统集成了 Quartz 定时任务，用于自动处理超时未支付订单的取消操作。

## 安全特性

- JWT Token 认证
- Shiro 权限控制
- 密码加盐加密存储
- CORS 跨域配置

##  License

本项目仅供学习交流使用。