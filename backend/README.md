# CareBridge Healthcare - Java Spring Boot Backend

A production-ready Level 7 Hospital Management System built with Java Spring Boot, designed specifically for healthcare facilities in Kenya.

## 🏥 Features

- **Patient Management**: Full CRUD operations, medical history tracking, allergies management
- **Staff Management**: Employee profiles, roles, permissions, schedules
- **Admission Management**: Patient admission tracking, discharge management, bed allocation
- **OPD Services**: Out-patient department visits, consultations, follow-ups
- **Lab Services**: Test orders, results management, billing integration
- **Pharmacy**: Medication inventory, prescription management, dispensing
- **Billing System**: Invoice generation, payment tracking, financial reports
- **Department Management**: Department hierarchy, staff allocation
- **Dashboard**: Real-time statistics, bed occupancy, revenue tracking
- **Security**: JWT-based authentication, role-based access control
- **API Documentation**: Swagger/OpenAPI integration for easy testing

## 🛠️ Tech Stack

- **Backend**: Java 17, Spring Boot 3.1.5
- **Database**: PostgreSQL
- **Authentication**: JWT (JSON Web Tokens)
- **API Documentation**: Springdoc OpenAPI (Swagger)
- **Build Tool**: Maven
- **Testing**: JUnit 5, Mockito

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.8+
- PostgreSQL 12+
- Git

## 🚀 Local Development Setup

### 1. Clone the Repository
```bash
git clone https://github.com/willy2026/CareBridge-Healthcare-Java.git
cd CareBridge-Healthcare-Java
```

### 2. Database Setup

#### Using Docker Compose (Recommended)
```bash
docker-compose up -d postgres
```

#### Manual PostgreSQL Setup
```bash
psql -U postgres

CREATE DATABASE carebridge_db;
CREATE USER carebridge_user WITH PASSWORD 'carebridge_password';
ALTER ROLE carebridge_user SET client_encoding TO 'utf8';
ALTER ROLE carebridge_user SET default_transaction_isolation TO 'read committed';
ALTER ROLE carebridge_user SET default_transaction_deferrable TO on;
ALTER ROLE carebridge_user SET timezone TO 'UTC';
GRANT ALL PRIVILEGES ON DATABASE carebridge_db TO carebridge_user;
\q
```

### 3. Configure Application

Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/carebridge_db
spring.datasource.username=carebridge_user
spring.datasource.password=carebridge_password
jwt.secret=your-secret-key
```

### 4. Build and Run

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run

# Or run the JAR file
java -jar target/carebridge-healthcare-1.0.0.jar
```

The API will be available at: `http://localhost:8080/api`

## 📚 API Documentation

Swagger UI: `http://localhost:8080/api/swagger-ui.html`
OpenAPI JSON: `http://localhost:8080/api/v3/api-docs`

## 📦 API Endpoints

### Authentication
- `POST /auth/register` - Register new user
- `POST /auth/login` - Login user
- `POST /auth/refresh` - Refresh JWT token

### Patients
- `GET /patients` - List all patients
- `POST /patients` - Create new patient
- `GET /patients/{id}` - Get patient details
- `PUT /patients/{id}` - Update patient
- `DELETE /patients/{id}` - Delete patient
- `GET /patients/search` - Search patients

### Admissions
- `GET /admissions` - List all admissions
- `POST /admissions` - Create new admission
- `GET /admissions/{id}` - Get admission details
- `PUT /admissions/{id}` - Update admission
- `POST /admissions/{id}/discharge` - Discharge patient

### OPD
- `GET /opd/visits` - List OPD visits
- `POST /opd/visits` - Create OPD visit
- `GET /opd/visits/{id}` - Get visit details

### Lab
- `GET /lab/tests` - List lab tests
- `POST /lab/tests` - Create test order
- `GET /lab/tests/{id}` - Get test details
- `POST /lab/tests/{id}/results` - Add test results

### Pharmacy
- `GET /pharmacy/medications` - List medications
- `POST /pharmacy/dispensing` - Dispense medication
- `GET /pharmacy/inventory` - Check inventory

### Billing
- `GET /billing/invoices` - List invoices
- `POST /billing/invoices` - Create invoice
- `GET /billing/invoices/{id}` - Get invoice details
- `POST /billing/invoices/{id}/payment` - Record payment

### Staff
- `GET /staff` - List staff members
- `POST /staff` - Add staff member
- `GET /staff/{id}` - Get staff details

### Dashboard
- `GET /dashboard/statistics` - Get dashboard stats
- `GET /dashboard/bed-occupancy` - Get bed occupancy
- `GET /dashboard/revenue` - Get revenue data

## 🐳 Docker Deployment

### Build Docker Image
```bash
docker build -t carebridge-healthcare:latest .
```

### Run with Docker Compose
```bash
docker-compose up
```

## 🌐 Render.com Deployment

### Prerequisites
- Render.com account
- GitHub repository (public or private)

### Steps

1. **Create PostgreSQL Database on Render**
   - Visit https://render.com
   - Create new PostgreSQL database
   - Note the DATABASE_URL

2. **Create Web Service**
   - Connect your GitHub repository
   - Runtime: Java
   - Build Command: `mvn clean install`
   - Start Command: `java -jar target/carebridge-healthcare-1.0.0.jar`

3. **Set Environment Variables**
   ```
   SPRING_DATASOURCE_URL=postgresql://user:password@host:5432/carebridge_db
   SPRING_DATASOURCE_USERNAME=user
   SPRING_DATASOURCE_PASSWORD=password
   JWT_SECRET=your-production-secret-key
   SPRING_PROFILES_ACTIVE=prod
   ```

4. **Deploy**
   - Click Deploy
   - Wait for build and startup
   - Your API will be live at: `https://carebridge-api.onrender.com`

## 📂 Project Structure

```
CareBridge-Backend-Java/
├── src/
│   ├── main/
│   │   ├── java/com/carebridge/healthcare/
│   │   │   ├── config/           # Spring configurations
│   │   │   ├── controllers/      # REST endpoints
│   │   │   ├── entities/         # JPA entities
│   │   │   ├── repositories/     # Data access layer
│   │   │   ├── services/         # Business logic
│   │   │   ├── dto/              # Data transfer objects
│   │   │   ├── exceptions/       # Custom exceptions
│   │   │   ├── utils/            # Utility classes
│   │   │   └── CareBridgeApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-prod.properties
│   │       └── data.sql
│   └── test/                     # Unit and integration tests
├── Dockerfile
├── docker-compose.yml
├── pom.xml
├── README.md
└── .gitignore
```

## 🔐 Security

- JWT-based authentication
- Role-based access control (RBAC)
- Password encryption with bcrypt
- CORS configuration
- SQL injection prevention via JPA

## 📊 Database Schema

The application uses the following core tables:
- `patients` - Patient information
- `users` - User accounts and authentication
- `staff` - Staff members and roles
- `departments` - Hospital departments
- `admissions` - Patient admissions
- `opd_visits` - Out-patient visits
- `beds` - Hospital beds and status
- `lab_tests` - Laboratory tests
- `pharmacy_items` - Medication inventory
- `prescriptions` - Medication prescriptions
- `billing_invoices` - Financial billing

## 🧪 Testing

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=PatientControllerTest

# Run with coverage
mvn jacoco:report
```

## 📝 License

This project is proprietary software for CareBridge Healthcare System.

## 👥 Authors

- **Willy Admin** - Lead Developer
- **Copilot** - AI Assistant

## 📞 Support

For issues and questions, please contact: willyg3002@gmail.com

## 🔄 Contributing

1. Create a feature branch (`git checkout -b feature/amazing-feature`)
2. Commit changes (`git commit -m 'Add amazing feature'`)
3. Push to branch (`git push origin feature/amazing-feature`)
4. Open a Pull Request

## 📈 Roadmap

- [ ] Mobile app (React Native)
- [ ] Advanced reporting
- [ ] SMS/Email notifications
- [ ] Insurance integration
- [ ] Telemedicine features
- [ ] Multi-language support (Swahili)
- [ ] Offline mode for field staff

---

**Made with ❤️ for Healthcare in Kenya**
