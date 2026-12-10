# CareBridge Hospital Management System - Quick Start Guide

## 🚀 Quick Start (5 Minutes)

### Option 1: Using Docker Compose (Easiest)

```bash
# 1. Navigate to project directory
cd CareBridge-Backend-Java

# 2. Start services
docker-compose up -d

# 3. Wait for services to be ready (check with curl)
curl http://localhost:8080/api/health

# 4. Access the application
API:       http://localhost:8080/api
Swagger:   http://localhost:8080/api/swagger-ui.html
Database:  localhost:5432
```

### Option 2: Local Development

```bash
# 1. Prerequisites
# Install Java 17, Maven, PostgreSQL

# 2. Create Database
psql -U postgres
CREATE DATABASE carebridge_db;
CREATE USER carebridge_user WITH PASSWORD 'carebridge_password';
GRANT ALL PRIVILEGES ON DATABASE carebridge_db TO carebridge_user;

# 3. Build and Run
cd CareBridge-Backend-Java
mvn clean install
mvn spring-boot:run

# 4. Access Application
API:       http://localhost:8080/api
Swagger:   http://localhost:8080/api/swagger-ui.html
```

## 📚 Available Endpoints

### Authentication
```
POST /auth/login                    - User login
POST /auth/refresh-token            - Refresh JWT token
```

### Patients
```
POST   /patients                    - Create patient
GET    /patients/{id}               - Get patient details
GET    /patients                    - Get all patients (paginated)
GET    /patients/search             - Search patients
PUT    /patients/{id}               - Update patient
DELETE /patients/{id}               - Delete patient
```

### Users & Staff
```
POST   /users                       - Create user
GET    /users/{id}                  - Get user details
GET    /users                       - Get all users
GET    /staff                       - Get all staff
POST   /staff                       - Create staff member
GET    /staff/{id}                  - Get staff details
```

### Departments
```
POST   /departments                 - Create department
GET    /departments/{id}            - Get department
GET    /departments                 - Get all departments
GET    /departments/active/all      - Get active departments
PUT    /departments/{id}            - Update department
```

### Admissions
```
POST   /admissions                  - Create admission
GET    /admissions/{id}             - Get admission
GET    /admissions                  - Get all admissions
GET    /admissions/patient/{id}     - Get patient admissions
PUT    /admissions/{id}/discharge   - Discharge patient
```

### OPD Visits
```
POST   /opd-visits                  - Create OPD visit
GET    /opd-visits/{id}             - Get OPD visit
GET    /opd-visits                  - Get all visits
GET    /opd-visits/patient/{id}     - Get patient visits
```

### Lab Tests
```
POST   /lab-tests                   - Request lab test
GET    /lab-tests/{id}              - Get test details
GET    /lab-tests                   - Get all tests
PUT    /lab-tests/{id}/results      - Submit test results
```

### Pharmacy
```
POST   /pharmacy                    - Add medicine
GET    /pharmacy/{id}               - Get medicine details
GET    /pharmacy                    - Get all medicines
GET    /pharmacy/low-stock          - Get low stock items
PUT    /pharmacy/{id}/stock         - Update stock
```

### Billing
```
POST   /billing                     - Create invoice
GET    /billing/{id}                - Get invoice
GET    /billing                     - Get all invoices
POST   /billing/{id}/payment        - Record payment
GET    /billing/revenue/total       - Get total revenue
```

### Dashboard
```
GET    /dashboard/stats             - Get dashboard statistics
```

### Health
```
GET    /health                      - Health check
GET    /version                     - Version info
```

## 🔐 Default Credentials

| Role | Username | Password |
|------|----------|----------|
| Admin | admin | password123 |
| Doctor | doctor1 | password123 |
| Nurse | nurse1 | password123 |
| Pharmacist | pharmacist1 | password123 |
| Lab Tech | labtech1 | password123 |

**⚠️ IMPORTANT**: Change these credentials immediately after first login!

## 📋 Example API Calls

### 1. Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "password123"
  }'
```

### 2. Create Patient
```bash
curl -X POST http://localhost:8080/api/patients \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <TOKEN>" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "phoneNumber": "+254712345678",
    "dateOfBirth": "1980-05-15",
    "gender": "MALE",
    "address": "123 Main St",
    "emergencyContact": "Jane Doe +254712345679"
  }'
```

### 3. Get All Patients
```bash
curl -X GET "http://localhost:8080/api/patients?page=0&size=10" \
  -H "Authorization: Bearer <TOKEN>"
```

### 4. Create Admission
```bash
curl -X POST http://localhost:8080/api/admissions \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <TOKEN>" \
  -d '{
    "patientId": "<patient_id>",
    "departmentId": "1",
    "doctorId": "1",
    "reason": "High fever and cough",
    "roomNumber": "101",
    "bedNumber": "A",
    "wardType": "General"
  }'
```

### 5. Get Dashboard Stats
```bash
curl -X GET http://localhost:8080/api/dashboard/stats \
  -H "Authorization: Bearer <TOKEN>"
```

## 📊 Database Schema

### Core Tables
- **users**: User accounts and authentication
- **staff**: Staff members and qualifications
- **departments**: Hospital departments
- **patients**: Patient information
- **admissions**: Hospital admissions and discharges
- **opd_visits**: Outpatient visits
- **lab_tests**: Laboratory tests
- **pharmacy**: Medicine inventory
- **prescriptions**: Patient prescriptions
- **billing**: Invoice and payment tracking

## 🛠️ Common Tasks

### View Application Logs
```bash
# Local
tail -f logs/spring.log

# Docker
docker logs -f carebridge-app
```

### Stop Application
```bash
# Docker Compose
docker-compose down

# Local
Ctrl+C (in terminal)
```

### Restart Application
```bash
# Docker Compose
docker-compose restart

# Local
mvn spring-boot:run
```

### Database Backup
```bash
# Docker
docker exec carebridge-postgres pg_dump -U carebridge_user carebridge_db > backup.sql

# Local PostgreSQL
pg_dump -U carebridge_user carebridge_db > backup.sql
```

## 🔍 Troubleshooting

### Port Already in Use
```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Linux/Mac
lsof -i :8080
kill -9 <PID>
```

### Database Connection Error
```bash
# Check PostgreSQL is running
docker ps | grep postgres

# Check credentials in application.properties
# Default: carebridge_user / carebridge_password

# Test connection
psql -U carebridge_user -d carebridge_db -h localhost
```

### Application Won't Start
```bash
# Check Java version
java -version  # Should be 17+

# Check Maven installation
mvn -version

# View full error logs
docker logs carebridge-app
```

## 📚 Documentation Files

- **README.md** - Comprehensive documentation
- **DEPLOYMENT.md** - Deployment guidelines
- **API Endpoints** - Swagger UI: http://localhost:8080/api/swagger-ui.html

## 🔗 Useful Links

- API Documentation: http://localhost:8080/api/swagger-ui.html
- OpenAPI Schema: http://localhost:8080/api/v3/api-docs
- Health Check: http://localhost:8080/api/health
- Version Info: http://localhost:8080/api/version

## 💡 Tips

1. **API Token**: Token expires in 24 hours, use refresh endpoint to get new token
2. **Pagination**: Most list endpoints support `page` and `size` parameters
3. **Search**: Use `/search` endpoint for advanced filtering
4. **Timestamps**: All timestamps are in UTC format
5. **Error Codes**: Check error messages for detailed failure reasons

## ⚙️ Configuration Files

- `application.properties` - Main configuration
- `application-dev.properties` - Development settings
- `application-prod.properties` - Production settings
- `pom.xml` - Maven dependencies
- `docker-compose.yml` - Container orchestration
- `Dockerfile` - Application container

## 📞 Support

For issues or questions:
1. Check the README.md and DEPLOYMENT.md files
2. Review API documentation in Swagger UI
3. Check application logs for error messages
4. Contact: support@carebridge.com

## ✅ Verification Checklist

After deployment, verify:
- [ ] Application starts without errors
- [ ] Database connection successful
- [ ] Health check endpoint responds
- [ ] Swagger UI accessible
- [ ] Can login with default credentials
- [ ] Dashboard statistics load
- [ ] Can create new patients
- [ ] API endpoints respond with proper authentication

---

**Version**: 1.0.0  
**Last Updated**: December 2026  
**Status**: Production Ready ✅
