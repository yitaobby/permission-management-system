# 企业通用权限管理系统

## 项目简介
本项目是一个面向企业内部系统的通用权限管理系统，用于实现用户、角色与权限之间的统一管理。系统支持复杂的多对多权限关系，并提供完整的用户管理、角色管理、菜单权限分配以及操作日志审计等功能，可用于企业后台管理系统的权限控制。

## 技术栈
- Java
- Spring Boot
- MyBatis-Plus
- MySQL
- Maven

## 核心功能
- 用户管理：支持用户的新增、查询、修改和删除  
- 角色管理：支持角色配置与权限管理  
- 权限分配：支持角色与菜单权限的灵活分配  
- 权限关系管理：支持用户、角色、权限之间的多对多关系  
- 操作日志审计：记录系统关键操作日志  

## 项目结构

```
permission-management-system
│
├── backend
│   └── guigu-auth-parent
│       ├── common
│       ├── model
│       ├── service-system
│       └── pom.xml
│
└── README.md
```

该项目采用 Maven 多模块结构，将公共模块、数据模型和业务逻辑进行分层管理。

## 说明
本仓库仅包含系统的 **后端实现部分（Backend）**。  
前端界面未包含在本项目中。

---

# Permission Management System

## Overview
This project is a backend system for enterprise permission management. It provides a unified way to manage users, roles, and permissions within internal enterprise applications.

The system supports complex many-to-many relationships between users, roles, and permissions, and includes modules such as user management, role management, permission allocation, and operation log auditing.

## Tech Stack
- Java
- Spring Boot
- MyBatis-Plus
- MySQL
- Maven

## Project Structure

```
permission-management-system
│
├── backend
│   └── guigu-auth-parent
│       ├── common
│       ├── model
│       ├── service-system
│       └── pom.xml
```

The project uses a multi-module Maven architecture to separate common utilities, data models, and business logic.

## Note
This repository contains only the backend implementation of the system. The frontend part is not included.