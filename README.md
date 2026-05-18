# 多商户点餐系统

## 项目简介

本项目是一个多商户入驻的点餐平台，用户可浏览不同商户的菜品，下单购买。系统包含用户端、商户管理端和平台管理端三个角色。

## 技术架构

### 后端技术栈
- **框架**: Spring Boot 3.4.x
- **认证**: JWT
- **数据存储**: ConcurrentHashMap (内存存储)
- **接口文档**: SpringDoc OpenAPI

### 前端技术栈
- **框架**: Vue 3 + TypeScript
- **UI组件**: Element Plus
- **状态管理**: Pinia
- **路由**: Vue Router
- **HTTP客户端**: Axios
- **构建工具**: Vite

## 核心功能

### 用户模块
- 手机号注册登录
- JWT身份认证
- 个人信息修改
- 收货地址管理（增删改查）

### 商户模块
- 商户入驻申请（名称、营业执照、联系人）
- 平台管理员审核通过后可营业
- 商户独立管理后台

### 菜品模块
- 菜品归属商户
- 菜品属性（名称、图片、价格、分类、月销量、库存）
- 状态：上架/下架
- 支持按分类筛选和关键词搜索

### 购物车模块
- 添加菜品到购物车
- 修改数量（不能超过库存）
- 删除购物车项
- 跨商户商品分开结算

### 订单模块
- 下单后生成订单（含订单详情）
- 订单状态流转：待支付→待接单→配送中→已完成/已取消
- 15分钟未支付自动取消
- 用户可申请退款（待接单状态）
- 商户可接单/拒单

### 支付模块
- 模拟支付（微信/支付宝）
- 支付成功后状态变更为待接单
- 退款功能

### 配送模块
- 平台管理员分配配送员
- 配送员查看配送任务
- 配送状态更新（已取餐→配送中→已送达）

### 统计模块
- 商户端（本商户日/周/月销售额统计、菜品销量排行）
- 平台端（全平台订单总额、商户销量排行、用户活跃度统计）

## 项目结构

```
├── backend/                    # 后端项目
│   ├── src/main/java/com/foodorder/
│   │   ├── controller/         # REST API控制层
│   │   ├── service/            # 业务逻辑层
│   │   ├── mapper/             # MyBatis Mapper接口
│   │   ├── mapper/impl/        # 内存存储Mapper实现
│   │   ├── entity/             # 实体类
│   │   ├── config/             # 配置类
│   │   ├── utils/              # 工具类（含MemoryStorage）
│   │   └── common/             # 通用类
│   ├── src/main/resources/
│   │   ├── application.yml     # 应用配置
│   │   └── sql/init.sql        # 数据库初始化脚本（备用）
│   └── pom.xml                 # Maven配置
├── src/                        # 前端项目
│   ├── views/                  # 页面视图
│   │   ├── admin/              # 平台管理后台
│   │   └── merchant/           # 商户管理后台
│   ├── components/             # 公共组件
│   ├── api/                    # API接口封装
│   ├── types/                  # TypeScript类型定义
│   ├── utils/                  # 工具函数
│   ├── router/                 # 路由配置
│   └── stores/                 # Pinia状态管理
├── public/                     # 静态资源
├── index.html                  # HTML入口
├── package.json                # npm依赖配置
├── vite.config.ts              # Vite配置
└── tsconfig.json               # TypeScript配置
```

## 环境要求

- JDK 1.8+
- Node.js 18+
- Maven 3.6+

## 快速开始

### 1. 启动后端服务

```bash
cd backend
mvn spring-boot:run
```

后端服务将在 http://localhost:8080 启动。

### 2. 安装前端依赖

```bash
npm install
```

### 3. 启动前端开发服务器

```bash
npm run dev
```

前端服务将在 http://localhost:5173 启动。

## 测试账号

| 角色 | 手机号 | 密码 |
|------|--------|------|
| 平台管理员 | 13800138000 | 123456 |
| 商户管理员(美食餐厅) | 13800138001 | 123456 |
| 商户管理员(快餐小店) | 13800138002 | 123456 |
| 普通用户 | 13800138005 | 123456 |

## API文档

启动后端服务后，访问 http://localhost:8080/swagger-ui/ 查看接口文档。

## 项目运行

### 开发模式
```bash
# 后端
cd backend
mvn spring-boot:run

# 前端
npm run dev
```

### 生产构建
```bash
# 前端构建
npm run build

# 后端打包
cd backend
mvn clean package
java -jar target/food-order-system-1.0.0.jar
```

## 功能清单

- [x] 用户注册登录
- [x] JWT身份认证
- [x] 商户入驻申请与审核
- [x] 菜品管理（增删改查、上下架）
- [x] 购物车功能
- [x] 订单创建与状态流转
- [x] 模拟支付
- [x] 退款功能
- [x] 配送管理
- [x] 投诉处理
- [x] 数据统计
- [x] Swagger接口文档
- [x] 内存存储实现（ConcurrentHashMap）