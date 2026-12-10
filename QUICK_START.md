# CareBridge Hospital System - Quick Start Guide

Get CareBridge running locally in 5 minutes!

## 🎯 Quick Setup (Docker - Easiest)

### Prerequisites
- Docker Desktop installed (https://www.docker.com/products/docker-desktop)

### Start Everything
```bash
# Navigate to project root
cd CareBridge-Healthcare

# Start all services (Backend + Database + Frontend)
docker-compose up -d

# Wait 30 seconds for services to start
sleep 30

# Open in browser
# Frontend: http://localhost
# Backend API: http://localhost:8080/api
# API Docs: http://localhost:8080/api/swagger-ui.html
```

### Stop Everything
```bash
docker-compose down
```

---

## 🖥️ Manual Setup (Without Docker)

### Backend Setup

**Requirements:** Java 17+, Maven, PostgreSQL 15+

```bash
# 1. Set up PostgreSQL
# - Create database: carebridge_db
# - User: postgres
# - Password: postgres
# - Host: localhost:5432

# 2. Navigate to backend
cd backend

# 3. Build the application
mvn clean install

# 4. Run the application
mvn spring-boot:run

# Backend will start at: http://localhost:8080/api
```

### Database

```bash
# Connect to PostgreSQL
psql -U postgres -d carebridge_db

# Tables are created automatically by Spring Boot
# Initial data is loaded from: backend/src/main/resources/data.sql
```

### Frontend Setup

```bash
# No build needed! Just serve the files

# Option 1: Python
cd frontend
python -m http.server 8000
# Open: http://localhost:8000

# Option 2: PHP
cd frontend
php -S localhost:8000
# Open: http://localhost:8000

# Option 3: Node.js (if installed)
cd frontend
npx http-server
# Open: http://localhost:8080
```

---

## 🔐 Default Credentials

```
Email: admin@carebridge.com
Password: Admin@123
```

Provided demo account has full system access.

---

## 📊 Testing the System

### 1. Test Frontend
1. Open http://localhost:8000 (or your frontend URL)
2. Login with demo credentials
3. Navigate through dashboard pages
4. Try creating a new patient record

### 2. Test Backend API
```bash
# Health check
curl http://localhost:8080/api/v1/health

# Login
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@carebridge.com","password":"Admin@123"}'

# List patients (use token from login response)
curl -H "Authorization: Bearer YOUR_TOKEN" \
  http://localhost:8080/api/v1/patients
```

### 3. Access API Documentation
Visit: http://localhost:8080/api/swagger-ui.html

Swagger UI shows all available endpoints with request/response examples.

---

## 📁 Key Files to Know

### Backend
- `backend/pom.xml` - Dependencies and build configuration
- `backend/src/main/resources/application.properties` - Database and server config
- `backend/src/main/java/com/carebridge/healthcare/` - Java source code
- `backend/Dockerfile` - Container configuration

### Frontend
- `frontend/index.html` - Main dashboard page
- `frontend/login.html` - Authentication page
- `frontend/js/config.js` - API configuration
- `frontend/css/style.css` - Styling

---

## 🐛 Troubleshooting

### "Port already in use"
```bash
# Find process using port
# Windows
netstat -ano | findstr :8080

# Linux/Mac
lsof -i :8080

# Kill process
# Windows
taskkill /PID <PID> /F

# Linux/Mac
kill -9 <PID>
```

### "Cannot connect to database"
```bash
# Check PostgreSQL is running
# Windows: Services → PostgreSQL
# Linux: sudo systemctl status postgresql
# Mac: brew services list | grep postgres

# Test connection
psql -U postgres -h localhost
```

### "API not responding"
```bash
# Check Java process
# Windows
tasklist | findstr java

# Linux/Mac
ps aux | grep java

# View logs
mvn spring-boot:run  # Logs will show in console
```

### "Frontend shows blank page"
1. Open browser console (F12)
2. Check for errors
3. Verify API URL in `frontend/js/config.js`
4. Ensure backend is running and accessible

---

## 📚 Documentation

| Document | Purpose |
|----------|---------|
| [README.md](README.md) | Complete project overview |
| [DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md) | Deploy to production on Render.com |
| [backend/README.md](backend/README.md) | Backend documentation and API details |

---

## 🚀 Common Tasks

### Create a Patient Record
1. Login to dashboard
2. Click "Patients" in sidebar
3. Click "Add New Patient"
4. Fill in patient details
5. Click "Save Patient"

### Create an Admission
1. Click "Admissions" in sidebar
2. Click "New Admission"
3. Enter patient ID and details
4. Click "Create Admission"

### View API Documentation
Visit: http://localhost:8080/api/swagger-ui.html

All endpoints are documented with:
- Request parameters
- Response formats
- Example data
- Error codes

### Check System Health
```bash
curl http://localhost:8080/api/v1/health
```

Response:
```json
{"status":"UP"}
```

---

## 🎓 Next Steps

1. **Explore the Dashboard** - Familiarize yourself with the UI
2. **Review API Docs** - Check available endpoints
3. **Create Test Data** - Add patients, staff, and other records
4. **Read Backend README** - Understand architecture
5. **Review Code** - Explore the implementation
6. **Plan Deployment** - See DEPLOYMENT_GUIDE.md

---

## 💡 Tips

- **Hot Reload Frontend**: Browser auto-refreshes when you save files
- **Hot Reload Backend**: Use `mvn clean install` and restart to pick up changes
- **Mock Data**: Initial data loads from `backend/src/main/resources/data.sql`
- **Clear Data**: Delete PostgreSQL database and recreate to reset
- **Debug Mode**: Add `--debug` to backend startup for verbose logs

---

## 🔍 System Architecture

```
┌─────────────────────────────────────────────────┐
│          Frontend (HTML/CSS/JavaScript)          │
│  http://localhost:8000 or http://localhost:80   │
└──────────────────────────────────────────────────┘
                        ↓
            (REST API Calls via HTTP)
                        ↓
┌─────────────────────────────────────────────────┐
│      Backend (Java Spring Boot)                  │
│      http://localhost:8080/api                   │
│  ├─ Controllers (Endpoints)                      │
│  ├─ Services (Business Logic)                    │
│  ├─ Repositories (Database Access)               │
│  └─ Entities (Data Models)                       │
└──────────────────────────────────────────────────┘
                        ↓
                  (SQL Queries)
                        ↓
┌─────────────────────────────────────────────────┐
│      PostgreSQL Database                         │
│      localhost:5432                              │
│  └─ 50+ Tables (Patients, Staff, Admissions...) │
└──────────────────────────────────────────────────┘
```

---

## 📞 Getting Help

If you encounter issues:

1. **Check Logs**
   - Frontend: Browser console (F12)
   - Backend: Console output or log files

2. **Review Documentation**
   - Start: This file
   - Details: backend/README.md
   - Deployment: DEPLOYMENT_GUIDE.md

3. **Common Issues**
   - Port conflicts: Use different ports
   - Database issues: Verify PostgreSQL is running
   - API issues: Check backend logs

---

**Ready to start?** Run `docker-compose up -d` and open http://localhost! 🚀

**Version**: 1.0.0  
**Last Updated**: December 2024
