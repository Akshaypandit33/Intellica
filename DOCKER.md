# Docker Setup Guide

This document provides instructions for running the Advance LMS microservices application using Docker.

## Architecture Overview

The application consists of the following microservices:

### Infrastructure Services
- **PostgreSQL Database** (port 5432)
- **Zookeeper** (port 2181)
- **Kafka** (port 9092)
- **Kafka UI** (port 9090)

### Microservices
- **Service Discovery (Eureka)** (port 8761)
- **Identity Service** (port 8082)
- **Tenant Management Service** (port 8083)
- **User Management Service** (port 8084)
- **Auth Service** (port 8081)

### Frontend
- **Intellica Frontend (Next.js)** (port 3000)

## Prerequisites

- Docker Engine 20.10+
- Docker Compose 2.0+
- At least 4GB of available RAM
- At least 10GB of available disk space

## Quick Start

### 1. Build and Start All Services

```bash
docker-compose up --build
```

This will:
- Build all Docker images
- Start all infrastructure services (PostgreSQL, Kafka, Zookeeper)
- Start all microservices
- Start the frontend application

### 2. Start Services in Detached Mode

```bash
docker-compose up -d --build
```

### 3. View Logs

View logs for all services:
```bash
docker-compose logs -f
```

View logs for a specific service:
```bash
docker-compose logs -f identity-service
```

### 4. Stop All Services

```bash
docker-compose down
```

Stop and remove volumes (⚠️ This will delete database data):
```bash
docker-compose down -v
```

## Service URLs

Once all services are running, you can access:

- **Frontend**: http://localhost:3000
- **Eureka Dashboard**: http://localhost:8761
- **Kafka UI**: http://localhost:9090
- **Identity Service API**: http://localhost:8082
- **Tenant Management Service API**: http://localhost:8083
- **User Management Service API**: http://localhost:8084
- **Auth Service API**: http://localhost:8081
- **PostgreSQL**: localhost:5432

## Database Setup

The PostgreSQL container automatically creates the database. However, you may need to create individual databases for each service:

```sql
CREATE DATABASE identityService;
CREATE DATABASE userManagementService;
CREATE DATABASE tenantManagementService;
```

You can connect to PostgreSQL using:
```bash
docker exec -it postgres_db psql -U postgres
```

## Building Individual Services

To build a specific service:

```bash
# Identity Service
docker build -f IdentityService/Dockerfile -t identity-service .

# User Management Service
docker build -f UserManagementService/Dockerfile -t user-management-service .

# Tenant Management Service
docker build -f Tenant-Management-Service/Dockerfile -t tenant-management-service .

# Auth Service
docker build -f authService/Dockerfile -t auth-service .

# Service Discovery
docker build -f service-discovery/Dockerfile -t service-discovery .

# Frontend
docker build -f intellica/Dockerfile -t intellica-frontend ./intellica
```

## Health Checks

All services include health checks. You can verify service health:

```bash
# Check all services status
docker-compose ps

# Check specific service health
docker inspect <container-name> | grep -A 10 Health
```

## Troubleshooting

### Services Not Starting

1. Check logs: `docker-compose logs <service-name>`
2. Verify ports are not in use: `netstat -an | grep <port>`
3. Ensure Docker has enough resources allocated

### Database Connection Issues

1. Verify PostgreSQL is healthy: `docker-compose ps db`
2. Check database logs: `docker-compose logs db`
3. Ensure services wait for database: Check `depends_on` in docker-compose.yml

### Kafka Connection Issues

1. Verify Kafka is healthy: `docker-compose ps kafka`
2. Check Kafka logs: `docker-compose logs kafka`
3. Ensure Zookeeper is running first

### Service Discovery Issues

1. Verify Eureka is accessible: http://localhost:8761
2. Check service registration: Look for services in Eureka dashboard
3. Verify `application-docker.yml` files have correct Eureka URLs

## Environment Variables

You can override environment variables by creating a `.env` file in the root directory:

```env
POSTGRES_USER=postgres
POSTGRES_PASSWORD=manager
SPRING_PROFILES_ACTIVE=docker
```

## Development Mode

For development, you may want to mount source code volumes. Add volume mounts to docker-compose.yml:

```yaml
services:
  identity-service:
    volumes:
      - ./IdentityService/src:/src/IdentityService/src
```

## Production Considerations

Before deploying to production:

1. Change default passwords
2. Use secrets management for sensitive data
3. Configure proper resource limits
4. Set up monitoring and logging
5. Use a reverse proxy (nginx/traefik)
6. Enable SSL/TLS
7. Configure backup strategies for databases

## Clean Up

Remove all containers, networks, and volumes:
```bash
docker-compose down -v --rmi all
```

Remove unused Docker resources:
```bash
docker system prune -a
```



