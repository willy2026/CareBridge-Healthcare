# CareBridge Hospital Management System - Deployment Guide

## Overview

This guide provides comprehensive instructions for deploying the CareBridge Hospital Management System in various environments.

## Table of Contents

1. [Prerequisites](#prerequisites)
2. [Local Development](#local-development)
3. [Docker Deployment](#docker-deployment)
4. [Production Deployment](#production-deployment)
5. [Database Management](#database-management)
6. [Monitoring & Maintenance](#monitoring--maintenance)
7. [Troubleshooting](#troubleshooting)

## Prerequisites

### System Requirements

- **OS**: Linux, macOS, or Windows 10+
- **CPU**: Minimum 2 cores, recommended 4 cores
- **RAM**: Minimum 4GB, recommended 8GB
- **Disk Space**: Minimum 10GB

### Software Requirements

- **Java**: OpenJDK 17 or higher
- **Maven**: 3.6.0 or higher
- **PostgreSQL**: 12.0 or higher
- **Docker**: 20.10+ (optional, for containerized deployment)
- **Docker Compose**: 2.0+ (optional)
- **Git**: 2.0+ (for version control)

### Network Requirements

- **Port 8080**: Spring Boot Application
- **Port 5432**: PostgreSQL Database
- **HTTPS**: Recommended for production (port 443)

## Local Development

### Step 1: Install Dependencies

#### On Windows (using Chocolatey)
```bash
choco install openjdk17 maven postgresql docker-desktop
```

#### On macOS (using Homebrew)
```bash
brew install openjdk@17 maven postgresql docker
brew services start postgresql
```

#### On Linux (Ubuntu/Debian)
```bash
sudo apt-get update
sudo apt-get install openjdk-17-jdk maven postgresql postgresql-contrib docker.io
sudo systemctl start postgresql
sudo usermod -aG docker $USER
```

### Step 2: Set Up PostgreSQL Database

```bash
# Connect to PostgreSQL
psql -U postgres

# In PostgreSQL CLI:
CREATE DATABASE carebridge_db;
CREATE USER carebridge_user WITH PASSWORD 'carebridge_password';

ALTER ROLE carebridge_user SET client_encoding TO 'utf8';
ALTER ROLE carebridge_user SET default_transaction_isolation TO 'read committed';
ALTER ROLE carebridge_user SET timezone TO 'UTC';

GRANT ALL PRIVILEGES ON DATABASE carebridge_db TO carebridge_user;
\q
```

### Step 3: Clone and Build Project

```bash
# Clone repository
git clone https://github.com/carebridge/carebridge-backend.git
cd carebridge-backend

# Build project
mvn clean install

# Run application
mvn spring-boot:run

# Or run JAR directly
java -jar target/carebridge-healthcare-1.0.0.jar
```

### Step 4: Access Application

```
API Base URL: http://localhost:8080/api
Swagger UI:   http://localhost:8080/api/swagger-ui.html
H2 Console:   http://localhost:8080/h2-console (if using H2)
```

## Docker Deployment

### Using Docker Compose (Recommended)

```bash
# Navigate to project root
cd carebridge-backend

# Build and start services
docker-compose up -d

# View logs
docker-compose logs -f backend

# Stop services
docker-compose down

# Stop and remove data
docker-compose down -v
```

### Manual Docker Deployment

#### Build Docker Image
```bash
docker build -t carebridge:1.0.0 .
docker tag carebridge:1.0.0 carebridge:latest
```

#### Run PostgreSQL Container
```bash
docker run -d \
  --name carebridge-postgres \
  -e POSTGRES_DB=carebridge_db \
  -e POSTGRES_USER=carebridge_user \
  -e POSTGRES_PASSWORD=carebridge_password \
  -p 5432:5432 \
  -v carebridge_data:/var/lib/postgresql/data \
  postgres:15-alpine
```

#### Run Application Container
```bash
docker run -d \
  --name carebridge-app \
  -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://carebridge-postgres:5432/carebridge_db \
  -e SPRING_DATASOURCE_USERNAME=carebridge_user \
  -e SPRING_DATASOURCE_PASSWORD=carebridge_password \
  -e JWT_SECRET=your-secret-key-here \
  --link carebridge-postgres:postgres \
  carebridge:latest
```

#### View Container Status
```bash
docker ps
docker logs carebridge-app
docker exec -it carebridge-app bash
```

## Production Deployment

### Pre-Deployment Checklist

- [ ] Obtain SSL/TLS certificates
- [ ] Configure firewall rules
- [ ] Set up monitoring and alerting
- [ ] Create backup strategy
- [ ] Configure logging and log rotation
- [ ] Update security credentials
- [ ] Configure CORS origins
- [ ] Enable HTTPS
- [ ] Set up CI/CD pipeline

### Environment Configuration

Create `application-prod.properties`:

```properties
# Server Configuration
server.port=8080
server.servlet.context-path=/api
server.ssl.enabled=true
server.ssl.key-store=classpath:keystore.jks
server.ssl.key-store-password=${KEY_STORE_PASSWORD}
server.ssl.key-store-type=JKS

# Database Configuration
spring.datasource.url=jdbc:postgresql://db-host:5432/carebridge_db
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false

# JWT Configuration
jwt.secret=${JWT_SECRET}
jwt.expiration=86400000
jwt.refresh-expiration=604800000

# Logging
logging.level.root=WARN
logging.level.com.carebridge=INFO
logging.file.name=/var/log/carebridge/app.log
logging.file.max-size=10MB
logging.file.max-history=30

# Actuator
management.endpoints.web.exposure.include=health,metrics,info
management.endpoint.health.show-details=when-authorized

# CORS
web.cors.allowed-origins=https://frontend.carebridge.com
web.cors.allowed-methods=GET,POST,PUT,DELETE,OPTIONS
web.cors.max-age=3600
```

### Deploy Using Docker

```bash
# Pull latest image
docker pull carebridge/carebridge-backend:latest

# Stop old container
docker stop carebridge-app
docker rm carebridge-app

# Run new container with production settings
docker run -d \
  --name carebridge-app \
  -p 8080:8080 \
  --restart=always \
  -e SPRING_PROFILES_ACTIVE=prod \
  -e SPRING_DATASOURCE_URL=${DB_URL} \
  -e SPRING_DATASOURCE_USERNAME=${DB_USER} \
  -e SPRING_DATASOURCE_PASSWORD=${DB_PASS} \
  -e JWT_SECRET=${JWT_SECRET} \
  -v /var/log/carebridge:/var/log/carebridge \
  -v /etc/ssl/certs:/etc/ssl/certs:ro \
  carebridge/carebridge-backend:latest
```

### Deploy Using Kubernetes

Create `deployment.yaml`:

```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: carebridge-backend
  labels:
    app: carebridge
spec:
  replicas: 3
  selector:
    matchLabels:
      app: carebridge
  template:
    metadata:
      labels:
        app: carebridge
    spec:
      containers:
      - name: backend
        image: carebridge/carebridge-backend:latest
        ports:
        - containerPort: 8080
        env:
        - name: SPRING_PROFILES_ACTIVE
          value: "prod"
        - name: SPRING_DATASOURCE_URL
          valueFrom:
            secretKeyRef:
              name: db-credentials
              key: url
        - name: SPRING_DATASOURCE_USERNAME
          valueFrom:
            secretKeyRef:
              name: db-credentials
              key: username
        - name: SPRING_DATASOURCE_PASSWORD
          valueFrom:
            secretKeyRef:
              name: db-credentials
              key: password
        - name: JWT_SECRET
          valueFrom:
            secretKeyRef:
              name: jwt-secret
              key: secret
        resources:
          requests:
            memory: "512Mi"
            cpu: "250m"
          limits:
            memory: "1Gi"
            cpu: "500m"
        livenessProbe:
          httpGet:
            path: /api/health
            port: 8080
          initialDelaySeconds: 30
          periodSeconds: 10
        readinessProbe:
          httpGet:
            path: /api/health
            port: 8080
          initialDelaySeconds: 5
          periodSeconds: 5
---
apiVersion: v1
kind: Service
metadata:
  name: carebridge-backend-service
spec:
  selector:
    app: carebridge
  ports:
  - port: 80
    targetPort: 8080
  type: LoadBalancer
```

Deploy with:
```bash
kubectl apply -f deployment.yaml
kubectl apply -f service.yaml
kubectl rollout status deployment/carebridge-backend
```

## Database Management

### Backup Database

```bash
# Full backup
pg_dump -U carebridge_user -h localhost carebridge_db > carebridge_backup.sql

# Compressed backup
pg_dump -U carebridge_user -h localhost carebridge_db | gzip > carebridge_backup.sql.gz

# Remote backup via Docker
docker exec carebridge-postgres pg_dump -U carebridge_user carebridge_db > carebridge_backup.sql
```

### Restore Database

```bash
# From SQL file
psql -U carebridge_user -h localhost carebridge_db < carebridge_backup.sql

# From compressed file
gunzip -c carebridge_backup.sql.gz | psql -U carebridge_user -h localhost carebridge_db

# Via Docker
docker exec -i carebridge-postgres psql -U carebridge_user carebridge_db < carebridge_backup.sql
```

### Database Maintenance

```bash
# Vacuum and analyze
psql -U carebridge_user -d carebridge_db -c "VACUUM ANALYZE;"

# Check database size
psql -U carebridge_user -d carebridge_db -c "SELECT pg_size_pretty(pg_database_size('carebridge_db'));"

# Monitor connections
psql -U carebridge_user -d carebridge_db -c "SELECT datname, count(*) FROM pg_stat_activity GROUP BY datname;"
```

## Monitoring & Maintenance

### Application Health Check

```bash
curl -X GET http://localhost:8080/api/health

# Expected response:
{
  "success": true,
  "message": "Service is healthy",
  "data": {
    "status": "UP",
    "service": "CareBridge Hospital Management System",
    "version": "1.0.0"
  }
}
```

### View Metrics

```bash
curl -X GET http://localhost:8080/api/actuator/metrics
curl -X GET http://localhost:8080/api/actuator/metrics/jvm.memory.used
curl -X GET http://localhost:8080/api/actuator/health/db
```

### Setup Monitoring with Prometheus

Create `prometheus.yml`:

```yaml
global:
  scrape_interval: 15s

scrape_configs:
  - job_name: 'carebridge'
    static_configs:
      - targets: ['localhost:8080']
    metrics_path: '/api/actuator/prometheus'
```

### Setup Logging with ELK Stack

Add to `application-prod.properties`:

```properties
logging.pattern.console=%d{yyyy-MM-dd HH:mm:ss} - %logger{36} - %msg%n
logging.pattern.file=%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n
logging.file.name=/var/log/carebridge/app.log
logging.file.max-size=10MB
logging.file.max-history=30
logging.level.root=WARN
logging.level.com.carebridge=INFO
```

## Troubleshooting

### Application Won't Start

```bash
# Check Java installation
java -version

# Check Maven installation
mvn -version

# Check port availability
lsof -i :8080
# Kill process if needed: kill -9 <PID>

# Check database connection
psql -U carebridge_user -h localhost -d carebridge_db -c "SELECT 1;"

# View detailed logs
tail -f logs/spring.log
```

### Database Connection Issues

```bash
# Test connection
psql -U carebridge_user -h localhost -d carebridge_db

# Check PostgreSQL service
sudo systemctl status postgresql

# Restart PostgreSQL
sudo systemctl restart postgresql

# Check Docker PostgreSQL
docker logs carebridge-postgres
```

### High Memory Usage

```bash
# Check Java processes
ps aux | grep java

# View heap size
jmap -heap <PID>

# Increase heap size (before running)
export JAVA_OPTS="-Xmx2g -Xms1g"
java -jar target/carebridge-healthcare-1.0.0.jar
```

### API Endpoints Not Responding

```bash
# Check if service is running
curl http://localhost:8080/api/health

# Check application logs
docker logs carebridge-app

# Check network connectivity
netstat -an | grep 8080

# Restart application
docker restart carebridge-app
```

### Database Locked

```bash
# Kill idle connections
psql -U carebridge_user -d carebridge_db -c "
SELECT pg_terminate_backend(pid)
FROM pg_stat_activity
WHERE datname = 'carebridge_db' AND pid <> pg_backend_pid();"
```

## Security Best Practices

1. **Change Default Credentials**: Update all default passwords immediately
2. **Enable HTTPS**: Use SSL/TLS certificates in production
3. **Firewall**: Restrict access to database and admin ports
4. **Backups**: Implement regular automated backups
5. **Updates**: Keep dependencies and OS patches current
6. **Monitoring**: Set up real-time alerts for anomalies
7. **Logs**: Enable comprehensive logging and secure log storage
8. **Secrets Management**: Use environment variables or secret managers
9. **Rate Limiting**: Implement API rate limiting
10. **Validation**: Validate all user inputs

## Support

For deployment issues, contact:
- Email: devops@carebridge.com
- Phone: +254 (0) 123 456 7890
- Documentation: https://docs.carebridge.com

---

**Last Updated**: December 2026
**Version**: 1.0.0
