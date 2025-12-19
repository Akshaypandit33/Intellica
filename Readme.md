# Advance LMS - Multi-Tenant Learning Management System

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.3-brightgreen)
![Next.js](https://img.shields.io/badge/Next.js-16.0.7-black)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue)
![Kafka](https://img.shields.io/badge/Apache%20Kafka-7.6.0-231F20)
![Docker](https://img.shields.io/badge/Docker-Ready-blue)
![License](https://img.shields.io/badge/License-Proprietary-red)

A scalable, production-ready **Multi-Tenant Adaptive Learning Management System (LMS)** built with microservices architecture. This platform enables educational institutions to manage courses, users, and learning content with complete tenant isolation and support for AI-powered adaptive learning features.

## 📋 Table of Contents

- [Features](#-features)
- [Architecture](#-architecture)
- [Technology Stack](#-technology-stack)
- [Project Structure](#-project-structure)
- [Prerequisites](#-prerequisites)
- [Quick Start](#-quick-start)
- [Running Locally](#-running-locally)
- [Running with Docker](#-running-with-docker)
- [API Documentation](#-api-documentation)
- [Service Endpoints](#-service-endpoints)
- [Multi-Tenancy](#-multi-tenancy)
- [Development](#-development)
- [Contributing](#-contributing)
- [License](#-license)
- [Contact](#-contact)

## ✨ Features

### Core Features
- 🏢 **Multi-Tenant Architecture** - Schema-per-tenant isolation for complete data separation
- 🔐 **Identity & Access Management** - Role-based access control (RBAC) with global and tenant-specific roles
- 👥 **User Management** - Comprehensive user management with tenant-aware operations
- 🏛️ **Tenant Management** - Dynamic tenant provisioning and schema management
- 🔑 **Authentication & Authorization** - JWT-based authentication with tenant-aware security
- 📊 **Service Discovery** - Eureka-based service registry for microservices communication
- 📨 **Event-Driven Architecture** - Kafka-based asynchronous communication between services

### Technical Features
- 🐳 **Fully Dockerized** - Complete Docker Compose setup for easy deployment
- 🔄 **Microservices Architecture** - Loosely coupled, independently deployable services
- 📚 **API Documentation** - OpenAPI/Swagger documentation for all services
- 🗄️ **Database Migrations** - Flyway-based database versioning and migrations
- 🧪 **Test Coverage** - Comprehensive test suites for all microservices
- 📦 **Shared Libraries** - Reusable common-library and tenant-core modules

## 🏗️ Architecture

### System Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                         Frontend Layer                          │
│                    (Next.js - Intellica)                        │
│                         Port: 3000                              │
└────────────────────────────┬────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                      API Gateway Layer                          │
│                    (Future Implementation)                      │
└────────────────────────────┬────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                    Microservices Layer                           │
├──────────────┬──────────────┬──────────────┬───────────────────┤
│ Auth Service │ Identity     │ User Mgmt    │ Tenant Mgmt        │
│ Port: 8081   │ Port: 8082  │ Port: 8084  │ Port: 8083        │
└──────────────┴──────────────┴──────────────┴───────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                  Service Discovery (Eureka)                      │
│                         Port: 8761                               │
└────────────────────────────┬────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                    Infrastructure Layer                          │
├──────────────┬──────────────┬──────────────┬───────────────────┤
│ PostgreSQL   │ Kafka       │ Zookeeper    │ Kafka UI          │
│ Port: 5432   │ Port: 9092  │ Port: 2181  │ Port: 9090        │
└──────────────┴──────────────┴──────────────┴───────────────────┘
```

### Microservices Overview

| Service | Port | Description | Database |
|---------|------|-------------|----------|
| **Service Discovery** | 8761 | Eureka server for service registry | - |
| **Auth Service** | 8081 | Authentication and authorization | - |
| **Identity Service** | 8082 | Global identity management, roles, permissions | `identityService` |
| **Tenant Management** | 8083 | Tenant provisioning and schema management | `tenantManagementService` |
| **User Management** | 8084 | User management with tenant isolation | `userManagementService` |
| **Frontend** | 3000 | Next.js web application | - |

## 🛠️ Technology Stack

### Backend
- **Java 21** - Latest LTS version with modern language features
- **Spring Boot 3.5.x** - Enterprise-grade application framework
- **Spring Cloud** - Microservices ecosystem (Eureka, Config)
- **Spring Data JPA** - Data persistence layer
- **Spring Kafka** - Event-driven messaging
- **Hibernate** - ORM with multi-tenancy support
- **Flyway** - Database migration tool
- **PostgreSQL** - Primary relational database
- **Maven** - Build and dependency management

### Frontend
- **Next.js 16** - React framework with SSR/SSG
- **TypeScript** - Type-safe JavaScript
- **Tailwind CSS** - Utility-first CSS framework
- **React 19** - UI library

### Infrastructure
- **Docker & Docker Compose** - Containerization and orchestration
- **Apache Kafka** - Distributed event streaming platform
- **Zookeeper** - Coordination service for Kafka
- **Eureka** - Service discovery and registration

### Shared Libraries
- **common-library** - Shared DTOs, exceptions, constants, Kafka utilities
- **tenant-core** - Multi-tenancy support with schema-per-tenant architecture

## 📁 Project Structure

```
Advance-LMS/
├── authService/                    # Authentication Service
│   ├── src/
│   └── Dockerfile
├── IdentityService/                # Identity Management Service
│   ├── src/
│   ├── docs/                       # API documentation
│   └── Dockerfile
├── UserManagementService/          # User Management Service
│   ├── src/
│   └── Dockerfile
├── Tenant-Management-Service/      # Tenant Management Service
│   ├── src/
│   └── Dockerfile
├── service-discovery/              # Eureka Service Discovery
│   ├── src/
│   └── Dockerfile
├── common-library/                 # Shared library (DTOs, exceptions, etc.)
│   └── src/
├── tenant-core/                    # Multi-tenancy core library
│   └── src/
├── intellica/                      # Next.js Frontend Application
│   ├── app/
│   ├── public/
│   └── Dockerfile
├── docker-compose.yml              # Docker Compose configuration
├── init-databases.sql              # Database initialization script
├── pom.xml                         # Parent Maven POM
└── README.md                       # This file
```

## 📋 Prerequisites

### For Local Development
- **Java 21** or higher
- **Maven 3.9+**
- **Node.js 20+** and **npm**
- **PostgreSQL 16+**
- **Apache Kafka** (or use Docker Compose)
- **Git**

### For Docker Deployment
- **Docker Engine 20.10+**
- **Docker Compose 2.0+**
- At least **4GB RAM** available
- At least **10GB disk space**

## 🚀 Quick Start

### Option 1: Docker (Recommended)

The fastest way to get started is using Docker Compose:

```bash
# Clone the repository
git clone <repository-url>
cd Advance-LMS

# Start all services
docker-compose up --build

# Or run in detached mode
docker-compose up -d --build
```

This will start all services including:
- PostgreSQL database
- Kafka and Zookeeper
- Service Discovery (Eureka)
- All microservices
- Frontend application

**Access Points:**
- Frontend: http://localhost:3000
- Eureka Dashboard: http://localhost:8761
- Kafka UI: http://localhost:9090
- Identity Service API: http://localhost:8082
- Tenant Management API: http://localhost:8083
- User Management API: http://localhost:8084
- Auth Service API: http://localhost:8081

For detailed Docker instructions, see [DOCKER.md](./DOCKER.md).

### Option 2: Local Development

#### 1. Start Infrastructure Services

```bash
# Start PostgreSQL, Kafka, and Zookeeper
docker-compose up -d db zookeeper kafka kafka-ui
```

#### 2. Create Databases

```bash
# Connect to PostgreSQL
docker exec -it postgres_db psql -U postgres

# Create databases
CREATE DATABASE "identityService";
CREATE DATABASE "userManagementService";
CREATE DATABASE "tenantManagementService";
\q
```

#### 3. Build and Start Services

```bash
# Build parent project and all modules
mvn clean install -DskipTests

# Start Service Discovery
cd service-discovery
mvn spring-boot:run

# In separate terminals, start each service:
# Terminal 2: Identity Service
cd IdentityService
mvn spring-boot:run

# Terminal 3: Tenant Management Service
cd Tenant-Management-Service
mvn spring-boot:run

# Terminal 4: User Management Service
cd UserManagementService
mvn spring-boot:run

# Terminal 5: Auth Service
cd authService
mvn spring-boot:run
```

#### 4. Start Frontend

```bash
cd intellica
npm install
npm run dev
```

## 🌐 Service Endpoints

### Service Discovery (Eureka)
- **Dashboard**: http://localhost:8761
- **Health Check**: http://localhost:8761/actuator/health

### Identity Service
- **Base URL**: http://localhost:8082
- **API Docs**: http://localhost:8082/swagger-ui.html
- **Health**: http://localhost:8082/actuator/health

### Tenant Management Service
- **Base URL**: http://localhost:8083
- **API Docs**: http://localhost:8083/api-docs
- **Health**: http://localhost:8083/actuator/health

### User Management Service
- **Base URL**: http://localhost:8084
- **API Docs**: http://localhost:8084/api-docs
- **Health**: http://localhost:8084/actuator/health

### Auth Service
- **Base URL**: http://localhost:8081
- **Health**: http://localhost:8081/actuator/health

### Frontend
- **Application**: http://localhost:3000

## 🔐 Multi-Tenancy

This system implements **schema-per-tenant** multi-tenancy architecture. Each tenant has its own database schema, ensuring complete data isolation.

### How It Works

1. **Tenant Identification**: All API requests must include the `X-Tenant-Id` header
2. **Schema Switching**: The `tenant-core` library automatically switches database schemas based on the tenant ID
3. **Dynamic Schema Creation**: New tenant schemas are created dynamically when tenants are provisioned

### Example API Request

```bash
curl -H "X-Tenant-Id: tenant_abc" \
     -H "Content-Type: application/json" \
     http://localhost:8084/v1/users
```

### Tenant Core Library

The `tenant-core` library provides:
- Automatic tenant context management
- HTTP header-based tenant resolution
- Hibernate multi-tenancy support
- Dynamic schema creation and validation

For detailed documentation, see [tenant-core.md](./tenant-core.md).

## 📚 API Documentation

### Identity Service API

The Identity Service provides APIs for:
- Global Actions management
- Global Resources management
- Global Roles management
- Global Permissions management
- Role-Permission mappings

**Full API Documentation**: See [ApiEndpoints.md](./ApiEndpoints.md)

**Swagger UI**: http://localhost:8082/swagger-ui.html

### Key Endpoints

#### Global Actions
```
GET    /api/v1/global/actions
POST   /api/v1/global/actions
GET    /api/v1/global/actions/{id}
PUT    /api/v1/global/actions/{id}
DELETE /api/v1/global/actions/{id}
```

#### Global Roles
```
GET    /api/v1/global-roles
POST   /api/v1/global-roles
GET    /api/v1/global-roles/{id}
PUT    /api/v1/global-roles/{id}
DELETE /api/v1/global-roles/{id}
```

#### Role Permissions
```
GET    /v1/role-permissions
POST   /v1/role-permissions
GET    /v1/role-permissions/role/{roleId}
DELETE /v1/role-permissions/{id}
```

**Note**: All endpoints require the `X-Tenant-Id` header for multi-tenancy context.

## 🧪 Development

### Building the Project

```bash
# Build all modules
mvn clean install

# Build without tests
mvn clean install -DskipTests

# Build specific module
cd IdentityService
mvn clean install
```

### Running Tests

```bash
# Run all tests
mvn test

# Run tests for specific module
cd IdentityService
mvn test
```

### Code Style

- Follow Java coding conventions
- Use Lombok for reducing boilerplate code
- Maintain consistent package structure
- Write unit and integration tests

### Database Migrations

Database migrations are managed using Flyway. Migration scripts are located in:
- `IdentityService/src/main/resources/db/migration/`
- `UserManagementService/src/main/resources/db/migration/`

## 📖 Additional Documentation

- [DOCKER.md](./DOCKER.md) - Docker setup and deployment guide
- [Backend Microservices Structure.md](./Backend%20Microservices%20Structure.md) - Architecture overview
- [ApiEndpoints.md](./ApiEndpoints.md) - Complete API documentation
- [Identity-Service.md](./Identity-Service.md) - Identity Service documentation
- [tenant-core.md](./tenant-core.md) - Multi-tenancy library documentation

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

### Development Guidelines

- Write clear commit messages
- Add tests for new features
- Update documentation as needed
- Follow the existing code style
- Ensure all tests pass before submitting PR

## 📄 License

Copyright (c) 2025 [Akshay Kumar Pandit]

All rights reserved.

Unauthorized copying, modification, distribution, or use of this code or any part of it is strictly prohibited without explicit permission from the copyright holder.

## 👤 Contact

**Author**: Akshay Kumar Pandit

For questions, issues, or contributions, please open an issue on GitHub.

## 🙏 Acknowledgments

- Spring Boot and Spring Cloud communities
- Apache Kafka project
- PostgreSQL community
- Next.js and React communities
- All open-source contributors whose libraries make this project possible

---

**Made with ❤️ for educational institutions**
