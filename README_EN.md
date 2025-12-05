# ProFlowHub (Intelligent Project Management System)

<p align="right">
  <a href="./README.md">中文版</a>
</p>

<!-- Logo -->
<p align="center">
  <img src="https://cdn.tobebetterjavaer.com/stutymore/proflowhub_%E7%AE%80%E4%BB%8B%E7%89%88.png?t=1" width="280">
</p>

<!-- Badges -->
<p align="center">
  <img src="https://img.shields.io/github/stars/HYKQL-K/ProFlowHub?style=for-the-badge&logo=github" />
  <img src="https://img.shields.io/github/forks/HYKQL-K/ProFlowHub?style=for-the-badge" />
  <img src="https://img.shields.io/github/license/HYKQL-K/ProFlowHub?style=for-the-badge" />
  <img src="https://img.shields.io/badge/ProFlowHub-Open%20Source-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Demo-Online-orange?style=for-the-badge" />
</p>

---

<details>
<summary><b>📚 Expand/Collapse Table of Contents</b></summary>

- [Introduction](#introduction)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
  - [Clone Project](#clone-project)
  - [Import Database](#import-database)
  - [Start Dependencies](#start-dependencies)
  - [Start Microservices](#start-microservices)
  - [Start Frontend](#start-frontend)
- [License](#license)

</details>

---

## Introduction

ProFlowHub is an intelligent project management system built with  
**SpringCloud Microservices + LLM (Large Language Models)**.

Key features include:

- Project Management  
- Workflow / Approval Flow  
- User & Permission System  
- Enterprise Workflow Engine  
- Form Designer + Process Designer  

Great for:

- Microservice learning projects  
- Resume highlights (campus or job interviews)  
- Enterprise workflow system customization  
- Examples of LLM integrated into enterprise business scenarios  

---

## Tech Stack

<p align="center">
  <img src="https://skillicons.dev/icons?i=spring,java,mysql,redis,maven,docker,vue,ts,md" />
</p>

More technologies:

```
SpringCloud · SpringCloud Alibaba · SpringBoot
Nacos · Gateway · OpenFeign · Sentinel · Seata
Redis · MySQL · RocketMQ
Vue3 · Vite · TypeScript
Docker · Jenkins · SkyWalking
```

---

## Project Structure

```
com.hykql.proflowhub     
├── proflowhub-ui              # Vue3 Frontend
├── proflowhub-gateway         # Gateway Service
├── proflowhub-auth            # Authentication Service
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

## Getting Started

### Clone Project

```bash
git clone https://github.com/HYKQL-K/ProFlowHub.git
```

---

### Import Database

SQL files are located in:

```
proflowhub/sql/
```

Import all required SQL files.

---

### Start Dependencies

| Service | Required | Description |
|---------|----------|-------------|
| MySQL | ✔ | Database |
| Redis | ✔ | Cache |
| Nacos | ✔ | Config Center & Registry |
| JDK 1.8+ | ✔ | Required |

---

### Start Microservices

| Service | Main Class |
|---------|------------|
| Gateway | ProFlowHubGatewayApplication |
| Auth | ProFlowHubAuthApplication |
| System | ProFlowHubSystemApplication |
| Project | ProFlowHubProjectApplication |
| Workflow | ProFlowHubWorkflowApplication |
| Code Generator | ProFlowHubGenApplication |
| Scheduled Jobs | ProFlowHubJobApplication |
| Monitor | ProFlowHubMonitorApplication |

> ⚠️ Update the database config in Nacos `*-dev.yml` before starting.

---

## Start Frontend

```bash
cd proflowhub-ui
npm install
npm run dev
```

---

## License

MIT License © 2025 ProFlowHub
