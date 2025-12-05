# ProFlowHub（智能项目管理系统）

<p align="right">
  <a href="./README_EN.md">English Version</a>
</p>

<p align="center">
  <img src="https://cdn.tobebetterjavaer.com/stutymore/proflowhub_%E7%AE%80%E4%BB%8B%E7%89%88.png" width="260">
</p>

<p align="center">
  <img src="https://img.shields.io/github/stars/hykql/proflowhub?style=for-the-badge&logo=github" />
  <img src="https://img.shields.io/github/forks/hykql/proflowhub?style=for-the-badge" />
  <img src="https://img.shields.io/badge/License-MIT-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/ProFlowHub-Open%20Source-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Demo-Online-orange?style=for-the-badge" />
</p>

---

## 📚 目录（Table of Contents）

- [项目简介](#项目简介)
- [技术栈](#技术栈)
- [项目结构](#项目结构)
- [启动方式](#启动方式)
  - [克隆项目](#1-克隆项目)
  - [导入数据库](#2-导入数据库)
  - [启动依赖服务](#3-启动依赖服务)
  - [启动后端服务](#4-启动后端服务)
  - [启动前端项目](#启动前端项目)
- [许可证](#许可证)

---

## 一、项目简介

ProFlowHub 是一个基于 **SpringCloud Alibaba + LLM（大模型）** 的智能项目管理系统，包含：

- 项目管理、任务管理  
- 流程审批、流程设计器  
- 表单设计器  
- 用户/角色/权限体系  
- OAuth2 统一认证  
- 企业级工作流能力  

系统支持 **单体版 + 微服务版**：

- **单体版**：适合入门学习 Spring + MyBatis + 权限系统  
- **微服务版**：适合进阶分布式架构（Nacos、Gateway、RocketMQ、OAuth2、Redis、Docker）

---

## 二、技术栈

<p align="center">
  <img src="https://skillicons.dev/icons?i=java,spring,redis,mysql,maven,docker,vue,ts" />
</p>

```
SpringCloud Alibaba · Nacos · Gateway · Sentinel  
MyBatis-Plus · Redis · RocketMQ  
OAuth2 · Flowable 部分能力 · Vue3 · Vite  
Docker · Jenkins · SkyWalking
```

---

## 三、项目结构

```
proflowhub
├── proflowhub-admin      # 单体核心模块：配置、国际化、日志、Swagger
├── proflowhub-common     # 公共工具：异常、注解、常量、XSS过滤、工具类
├── proflowhub-framework  # 框架封装：多数据源、限流、MyBatisPlus、Redis
├── proflowhub-system     # 系统模块：用户、角色、权限、日志等
├── proflowhub-project    # 项目/任务管理模块
├── proflowhub-workflow   # 工作流：流程分类、表单设计、流程设计
├── proflowhub-quartz     # 定时任务
├── proflowhub-generator  # 代码生成器
├── proflowhub-oa         # OA模块（企微、第三方系统）
├── proflowhub-ui         # 前端 Vue3
└── sql                   # 数据库 SQL 文件
```

---

## 四、启动方式

### 1. 克隆项目

```bash
git clone https://github.com/hykql/proflowhub.git
```

或使用 Gitee：

```bash
git clone https://gitee.com/hykql/proflowhub.git
```

---

### 2. 导入数据库

SQL 文件位置：

```
proflowhub/sql/*.sql
```

使用 Navicat / DBeaver 导入即可。

---

### 3. 启动依赖服务

| 服务 | 必须 | 说明 |
|------|------|------|
| MySQL | ✔ | 数据库 |
| Redis | ✔ | 缓存 |
| JDK 1.8+ | ✔ | 后端运行环境 |
| Maven | ✔ | 后端构建工具 |

启动 Redis（mac 示例）：

```bash
redis-server
```

---

### 4. 启动后端服务

修改配置文件：  
`proflowhub-admin/src/main/resources/application-local.yml`

```
spring:
  datasource:
    url: jdbc:mysql://127.0.0.1:3306/proflowhub
    username: root
    password: 你的密码
```

启动主类：

```
proflowhub-admin → ProFlowHubApplication
```

成功日志如下：

```
Tomcat started on port(s): 1024
Started ProFlowHubApplication in xxx seconds
```

---

### 启动前端项目

```bash
cd proflowhub-ui
npm install
npm run dev
```

---

## 许可证

MIT License © 2025 ProFlowHub
