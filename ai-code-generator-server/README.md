# AI Code Generator

> 基于 Spring Boot 3 + LangChain4j + Vue 3 的企业级 AI 代码生成平台

## 项目简介

AI Code Generator 是一个智能代码生成平台，用户通过自然语言描述需求，AI 自动分析并生成完整的前端应用代码，支持流式输出、可视化预览、一键部署等功能。

### 核心功能

**1. 智能代码生成**
用户输入需求描述，AI 自动分析并选择合适的生成策略（HTML 单文件 / 多文件 / Vue 项目），通过工具调用生成代码文件，流式输出让用户实时看到 AI 执行过程。

**2. 可视化编辑与预览**
生成的应用实时展示，支持进入编辑模式，自由选择页面元素并通过 AI 对话快速修改页面。

**3. 一键部署分享**
将生成的应用一键部署到云端，自动截取封面图，获得可访问的分享链接，同时支持完整项目源码下载。

**4. 企业级后台管理**
提供用户管理、应用管理、精选应用设置等后台功能，支持系统监控和业务指标监控。

### 技术栈

| 层级 | 技术 |
|------|------|
| 后端框架 | Spring Boot 3.5 |
| AI 框架 | LangChain4j 1.1 + Open AI 兼容协议 |
| 数据库 | MySQL 8 + MyBatis Flex |
| 缓存 | Redis + Redisson + Caffeine 多级缓存 |
| 监控 | Spring Actuator + Micrometer + Prometheus |
| 对象存储 | 腾讯云 COS |
| 接口文档 | Knife4j + SpringDoc OpenAPI |
| 前端 | Vue 3 + TypeScript + Ant Design Vue + Vite |

### 架构设计

```
┌─────────────────────────────────────────────┐
│                  Vue 3 前端                   │
├─────────────────────────────────────────────┤
│              REST API / SSE 流式              │
├─────────────────────────────────────────────┤
│           Controller 层（业务接口）            │
├─────────────────────────────────────────────┤
│           Service 层（业务逻辑）               │
├─────────────────────────────────────────────┤
│           Core 层（AI 代码生成核心）            │
│  ┌─────┐ ┌──────┐ ┌──────┐ ┌───────────┐  │
│  │路由 │ │ 解析 │ │ 保存 │ │ Vue项目构建│  │
│  └─────┘ └──────┘ └──────┘ └───────────┘  │
├─────────────────────────────────────────────┤
│         AI 层（LangChain4j 智能体）           │
│  ┌─────┐ ┌──────┐ ┌──────┐ ┌───────────┐  │
│  │工具 │ │ Guard│ │ 消息 │ │ 流式处理   │  │
│  │调用 │ │ Rails│ │ 模型 │ │            │  │
│  └─────┘ └──────┘ └──────┘ └───────────┘  │
├─────────────────────────────────────────────┤
│           基础设施（MySQL/Redis）              │
└─────────────────────────────────────────────┘
```

### 项目结构

```
src/main/java/com/example/aicodegen/
├── ai/                     # AI 服务核心
│   ├── guardrail/          # 安全防护（输入/输出）
│   ├── model/              # AI 输出模型 + 流式消息
│   └── tools/              # AI 工具集（文件读写/删除等）
├── annotation/             # 自定义注解（权限校验）
├── aop/                    # AOP 拦截器
├── common/                 # 通用响应封装
├── config/                 # Spring 配置（CORS/JSON/Redis/AI模型）
├── constant/               # 常量定义
├── controller/             # REST 控制器
├── core/                   # 代码生成核心引擎
│   ├── builder/            # Vue 项目构建器
│   ├── handler/            # 流式消息处理器
│   ├── parser/             # 代码解析器（HTML/多文件）
│   └── saver/              # 代码文件保存器
├── exception/              # 异常处理
├── manager/                # 第三方服务管理（COS）
├── mapper/                 # 数据访问层
├── model/                  # 数据模型
│   ├── dto/                # 请求/响应 DTO
│   ├── entity/             # 数据库实体
│   ├── enums/              # 枚举
│   └── vo/                 # 视图对象
├── monitor/                # AI 模型监控指标
├── ratelimter/             # 限流组件（Redisson）
├── service/                # 业务服务层
└── utils/                  # 工具类
```

### 快速开始

**环境要求：**
- JDK 21+
- MySQL 8.0+
- Redis 6.0+
- Maven 3.8+

**1. 初始化数据库**

```sql
-- 执行 sql/create_table.sql
```

**2. 修改配置文件**

编辑 `src/main/resources/application.yml`，填入你的数据库、Redis 和 AI API Key 配置。

**3. 启动后端**

```bash
mvn spring-boot:run
```

**4. 启动前端**

```bash
cd ai-code-generator-frontend
npm install
npm run dev
```

### API 文档

启动后端后访问：`http://localhost:8123/api/doc.html`

### 关键技术实现

- **AI 工具调用机制**：基于 LangChain4j 的 `@Tool` 注解，让 AI 能够自主调用文件系统工具生成完整的项目代码
- **流式输出（SSE）**：通过 Spring WebFlux 响应式编程实现 AI 思考过程的实时推送
- **多级缓存架构**：Redis + Caffeine 两级缓存，支持多租户的 AI 对话记忆
- **代码生成策略路由**：使用轻量级 AI 模型自动判断用户需求类型，选择最优生成策略
- **安全防护**：Prompt 输入安全检测 + 输出重试机制
- **系统监控**：自定义 AI 模型指标采集，对接 Prometheus + Grafana

### License

MIT
