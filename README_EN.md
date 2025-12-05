# ProFlowHub – Intelligent Project Management System

<p align="right">
  <a href="./README.md">中文版本</a>
</p>

<!-- Logo -->
<p align="center">
  <img src="https://cdn.tobebetterjavaer.com/stutymore/proflowhub_%E7%AE%80%E4%BB%8B%E7%89%88.png" width="280">
</p>

<!-- Badges -->
<p align="center">
  <img src="https://img.shields.io/github/stars/hykql/proflowhub?style=for-the-badge&logo=github" />
  <img src="https://img.shields.io/github/forks/hykql/proflowhub?style=for-the-badge" />
  <img src="https://img.shields.io/badge/License-MIT-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/ProFlowHub-Open%20Source-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Demo-Online-orange?style=for-the-badge" />
</p>

---

## 📚 Table of Contents

- [ProFlowHub – Intelligent Project Management System](#proflowhub--intelligent-project-management-system)
  - [📚 Table of Contents](#-table-of-contents)
  - [📖 Introduction](#-introduction)
  - [🛠 Tech Stack](#-tech-stack)
  - [📁 Project Structure](#-project-structure)
  - [🚀 How to Start](#-how-to-start)
    - [1. Clone](#1-clone)
    - [2. Import Databases](#2-import-databases)
    - [3. Start Dependencies](#3-start-dependencies)
    - [4. Start Backend Services](#4-start-backend-services)
  - [🖥 Start Frontend](#-start-frontend)
  - [📄 License](#-license)

---

## 📖 Introduction

ProFlowHub is an intelligent project management system powered by **SpringCloud microservices and LLM capabilities**.

It includes:

- Project management  
- Workflow & approval engine  
- User/role/permission system  
- Form designer + workflow designer  
- Support for enterprise-level workflow customization  

Perfect for:

- Learning distributed microservice architecture  
- Resume / interview projects  
- Real enterprise workflow system development  
- LLM + enterprise engineering integration  

---

## 🛠 Tech Stack

<p align="center">
  <img src="https://skillicons.dev/icons?i=spring,java,mysql,redis,maven,docker,vue,ts,md" />
</p>

Additional technologies:

```
SpringCloud · SpringCloud Alibaba · SpringBoot  
Nacos · Gateway · Sentinel · Seata  
RocketMQ · Redis · MySQL  
Vue3 · Vite · TS  
Docker · Jenkins · SkyWalking
```

---

## 📁 Project Structure
```
com.hykql.proflowhub     
├── proflowhub-ui              
├── proflowhub-gateway         
├── proflowhub-auth            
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

## 🚀 How to Start

### 1. Clone
```bash
git clone https://github.com/hykql/proflowhub.git
```

### 2. Import Databases

SQL files are located at:

```
proflowhub/sql/
```

---

### 3. Start Dependencies

| Service | Required | Description |
|---------|----------|-------------|
| MySQL | ✔ | Database |
| Redis | ✔ | Cache |
| Nacos | ✔ | Config & Registry |
| JDK 1.8+ | ✔ | Required |

---

### 4. Start Backend Services

| Module | Main Class |
|--------|------------|
| Gateway | ProFlowHubGatewayApplication |
| Auth | ProFlowHubAuthApplication |
| System | ProFlowHubSystemApplication |
| Project | ProFlowHubProjectApplication |
| Workflow | ProFlowHubWorkflowApplication |
| CodeGen | ProFlowHubGenApplication |
| Scheduler | ProFlowHubJobApplication |
| Monitor | ProFlowHubMonitorApplication |

---

## 🖥 Start Frontend

```bash
cd proflowhub-ui
npm install
npm run dev
```

---

## 📄 License

MIT License © 2025 ProFlowHub
