# ProFlowHub（智能项目管理系统）

<p align="right">
  <a href="./README_EN.md">English Version</a>
</p>

<!-- Logo -->
<p align="center">
  <img src="https://cdn.tobebetterjavaer.com/stutymore/proflowhub_%E7%AE%80%E4%BB%8B%E7%89%88.png" width="280">
</p>

<!-- Badges -->
<p align="center">
  <img src="https://img.shields.io/github/stars/HYKQL-K/ProFlowHub?style=for-the-badge&logo=github" />
  <img src="https://img.shields.io/github/forks/HYKQL-K/ProFlowHub?style=for-the-badge" />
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
  - [启动微服务](#4-启动微服务)
  - [前端启动](#前端启动)
- [许可证](#许可证)

---

## 📖 项目简介

ProFlowHub 是一个基于 **SpringCloud 微服务 + LLM（大模型）** 的智能项目管理系统，包含：

- 项目管理  
- 流程/审批流  
- 用户/权限体系  
- 企业级工作流  
- 表单设计器 + 流程设计器  

适合作为：

- 微服务学习项目  
- 校招/社招简历亮点  
- 企业级工作流系统二开基础  
- 大模型与企业业务结合的示例工程  

---

## 🛠 技术栈

<p align="center">
  <img src="https://skillicons.dev/icons?i=spring,java,mysql,redis,maven,docker,vue,ts,md" />
</p>

更多技术：

```
SpringCloud · SpringCloud Alibaba · SpringBoot
Nacos · Gateway · OpenFeign · Sentinel · Seata
Redis · MySQL · RocketMQ
Vue3 · Vite · TypeScript
Docker · Jenkins · SkyWalking
```

---

## 📁 项目结构
```
com.hykql.proflowhub     
├── proflowhub-ui              # 前端 Vue3
├── proflowhub-gateway         # 网关服务
├── proflowhub-auth            # 登录认证
├── proflowhub-api             
│       ├── system
│       └── workflow
├── proflowhub-base
│       ├── core / datasource / seata / security / swagger / notice
├── proflowhub-modules
│       ├── system
│       ├── gen
│       ├── job
│       ├── project
│       └── workflow
├── proflowhub-monitor
└── pom.xml
```

---

## 🚀 启动方式

### 1. 克隆项目
```bash
git clone https://github.com/hykql/proflowhub.git
```

---

### 2. 导入数据库

所有 SQL 文件位于：

```
proflowhub/sql/
```

导入所有相关数据库。

---

### 3. 启动依赖服务

| 服务 | 必须 | 说明 |
|------|------|------|
| MySQL | ✔ | 数据库 |
| Redis | ✔ | 缓存 |
| Nacos | ✔ | 配置中心 & 注册中心 |
| JDK 1.8+ | ✔ | 必须 |

---

### 4. 启动微服务

| 服务 | 启动类 |
|------|--------|
| 网关 | ProFlowHubGatewayApplication |
| 认证 | ProFlowHubAuthApplication |
| 系统 | ProFlowHubSystemApplication |
| 项目 | ProFlowHubProjectApplication |
| 流程 | ProFlowHubWorkflowApplication |
| 代码生成 | ProFlowHubGenApplication |
| 定时任务 | ProFlowHubJobApplication |
| 监控 | ProFlowHubMonitorApplication |

> ⚠️ 在 Nacos 中修改对应服务的 `*-dev.yml` 数据库配置。

---

## 🖥 前端启动

```bash
cd proflowhub-ui
npm install
npm run dev
```

---

## 📄 许可证

MIT License © 2025 ProFlowHub
