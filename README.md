# AI 零代码应用生成平台

> 用户输入自然语言需求，AI 自动分析并生成可运行的代码项目（HTML / 多文件 / Vue 工程），支持实时预览、可视化编辑、一键部署分享。

## 项目简介

基于 Spring Boot 3 + LangChain4j + LangGraph4j + DeepSeek 实现的 AI 零代码应用生成平台，8000+ 行 Java 代码独立完成。系统采用 LangGraph4j 编排 AI 工作流，支持单 HTML / 多文件项目 / Vue 工程三种代码生成模式，通过 Spring WebFlux + SSE 实时推流式生成内容至前端。

## 技术栈

### 后端
- Spring Boot 3.5
- LangChain4j 1.1（LLM 集成）
- LangGraph4j（AI 工作流编排）
- DeepSeek API（默认大模型，可切换）
- MySQL 8 + MyBatis Flex（数据访问）
- Redis + Redisson（缓存 + 分布式限流）
- Caffeine（本地二级缓存）
- Spring WebFlux + SSE（响应式流式推送）
- MyBatis-Plus / MyBatis Flex

### 前端
- Vue 3 + TypeScript
- Ant Design Vue 4
- Vite + Pinia + Vue Router
- Axios

### 运维
- SpringDoc OpenAPI + Knife4j（接口文档）
- Micrometer + Prometheus + Grafana（监控）
- 腾讯云 COS（产物存储）
- Docker（容器化部署）

## 核心功能

- **AI 工作流编排**：基于 LangGraph4j 设计 4 类生成任务路由策略（HTML / 多文件 / Vue），AI 自动判断生成类型
- **流式生成**：通过 Spring WebFlux + SSE 实时推流，3 秒内首次响应
- **Tool Calling 工具集**：实现 writeFile / readFile / modifyFile 等标准工具，AI 自主操作文件
- **多文件生成**：单次会话平均生成 12 个文件
- **Vue 工程自动构建**：生成后自动触发 `npm install && npm run build`
- **一键部署**：集成腾讯云 COS，生成产物可对外发布
- **多级缓存**：Caffeine + Redis 二级缓存降低重复查询
- **分布式限流**：基于 Redisson 注解式多维度限流（用户/IP）
- **可视化编辑**：用户可在线编辑生成的应用

## 项目结构

```
ai-code-generator-server/
├── ai/                  # AI 服务核心
│   ├── AiCodeGeneratorService.java
│   ├── AiCodeGenTypeRoutingService.java
│   └── tools/            # AI 工具集
├── controller/          # REST 控制器
├── core/                # 代码生成核心引擎
├── monitor/             # AI 调用监控
├── ratelimter/          # Redisson 限流
└── service/             # 业务服务层
```

## 本地运行

### 前置要求
- JDK 21
- Maven 3.8+
- Node.js 18+（用于 Vue 工程自动构建）
- MySQL 8.0
- Redis 6.0+

### 启动步骤

1. 创建数据库 `ai_code_generator`，导入 `sql/init.sql`
2. 修改 `application-local.yml` 填入 DeepSeek API Key
3. 启动后端：`mvn spring-boot:run`
4. 启动前端：`cd ai-code-generator-frontend && pnpm install && pnpm dev`
5. 访问 `http://localhost:8123/api/doc.html` 查看接口文档

## 运行环境

- 操作系统：Windows / macOS / Linux
- 后端端口：8123
- API 上下文路径：`/api`

## License

本项目为个人学习作品，仅供技术交流。
