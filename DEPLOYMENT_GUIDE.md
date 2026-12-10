# CareBridge Hospital Management System - Deployment Guide

## 🚀 Complete Step-by-Step Deployment to Render.com

This guide covers deploying CareBridge to production on Render.com (free tier compatible).

---

## Table of Contents
1. [Prerequisites](#prerequisites)
2. [GitHub Setup](#github-setup)
3. [Backend Deployment](#backend-deployment)
4. [Database Setup](#database-setup)
5. [Frontend Deployment](#frontend-deployment)
6. [Domain Configuration](#domain-configuration)
7. [Testing & Verification](#testing--verification)
8. [Troubleshooting](#troubleshooting)

---

## Prerequisites

You need:
- GitHub account with repository access
- Render.com account (free tier)
- Git installed on your system
- Understanding of REST APIs

### GitHub Repository
Your code is already pushed to: https://github.com/willy2026/CareBridge-Healthcare

---

## GitHub Setup

### 1. Connect GitHub to Render

1. Go to https://dashboard.render.com
2. Click **New +**
3. Click **GitHub** to connect your account
4. Authorize Render to access your GitHub repositories
5. Select the **CareBridge-Healthcare** repository

Your repository is now connected to Render and ready for deployment.

---

## Backend Deployment

### Step 1: Create Backend Service

1. In Render Dashboard, click **New +** → **Web Service**
2. Select **Connect a repository**
3. Search and select **CareBridge-Healthcare**
4. Click **Connect**

### Step 2: Configure Backend Service

**Service Settings:**
- **Name**: `carebridge-api`
- **Region**: Select closest to your location (e.g., us-east-1)
- **Runtime**: `Java`
- **Build Command**: `cd backend && mvn clean install`
- **Start Command**: `java -jar target/carebridge-api-*.jar`
- **Plan**: Free

### Step 3: Set Environment Variables

Click **Environment** and add these variables:

```properties
DATABASE_URL=postgresql://user:password@host:port/database
JWT_SECRET=your-very-long-secret-key-at-least-32-characters
JWT_EXPIRATION=86400000
SPRING_PROFILE=prod
```

**Note**: The `DATABASE_URL` will be provided after creating PostgreSQL (see next section).

### Step 4: Deploy

1. Click **Deploy**
2. Watch the deployment logs
3. Once successful, you'll get a URL like `https://carebridge-api.onrender.com`

**Deployment typically takes 5-10 minutes.**

---

## Database Setup

### Step 1: Create PostgreSQL Database

1. In Render Dashboard, click **New +** → **PostgreSQL**
2. Configure:
   - **Name**: `carebridge-db`
   - **Database**: `carebridge_db`
   - **User**: `postgres`
   - **Region**: Same as backend service
   - **Plan**: Free

3. Click **Create Database**

### Step 2: Get Connection Details

1. After creation, go to the database dashboard
2. Copy the **Internal Database URL**:
   ```
   postgresql://postgres:PASSWORD@HOST:5432/carebridge_db
   ```

### Step 3: Update Backend Environment Variables

1. Go back to your backend service (carebridge-api)
2. Click **Environment**
3. Update `DATABASE_URL` with the connection string from above
4. Click **Save**
5. The service will automatically redeploy

### Step 4: Initialize Database

The database schema is automatically created by Spring Boot on first run using:
- JPA entity annotations
- Initial data from `src/main/resources/data.sql`

**To verify:**
1. After backend deployment completes
2. Visit: `https://carebridge-api.onrender.com/api/v1/health`
3. You should get: `{"status":"UP"}`

---

## Frontend Deployment

### Option A: Deploy Frontend as Separate Service (Recommended)

#### Step 1: Create Static Site Service

1. In Render Dashboard, click **New +** → **Static Site**
2. Select your GitHub repository
3. Click **Connect**

#### Step 2: Configure Frontend

**Service Settings:**
- **Name**: `carebridge-frontend`
- **Build Command**: `echo "Frontend ready"`
- **Publish Directory**: `frontend`
- **Plan**: Free

#### Step 3: Set Environment Variables

Add this to `frontend/js/config.js` before deployment:

```javascript
const API_BASE_URL = 'https://carebridge-api.onrender.com/api';
```

#### Step 4: Deploy

1. Click **Deploy**
2. Wait for deployment to complete
3. Get your frontend URL like `https://carebridge-frontend.onrender.com`

### Option B: Deploy Frontend from Different Render Account

If you have separate Render accounts:

1. Create a new repository with just the `frontend/` folder
2. Create a Static Site on Render connected to that repository
3. Update API endpoint in `frontend/js/config.js`

---

## Domain Configuration

### Connect Custom Domain (Optional)

1. Register a domain (e.g., carebridge.com)
2. In Render dashboard for each service:
   - Click **Settings**
   - Click **Custom Domains**
   - Add your domain
   - Follow DNS instructions from Render
   - Add CNAME records to your domain registrar

**Example:**
- Backend: `api.carebridge.com` → `carebridge-api.onrender.com`
- Frontend: `carebridge.com` → `carebridge-frontend.onrender.com`

---

## Testing & Verification

### Test Backend API

**1. Health Check**
```bash
curl https://carebridge-api.onrender.com/api/v1/health
```

Expected response:
```json
{"status":"UP"}
```

**2. Test Authentication**
```bash
curl -X POST https://carebridge-api.onrender.com/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "admin@carebridge.com",
    "password": "Admin@123"
  }'
```

Expected response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "user": {
    "id": "1",
    "email": "admin@carebridge.com",
    "firstName": "Admin",
    "lastName": "User"
  }
}
```

**3. List Patients**
```bash
curl -H "Authorization: Bearer YOUR_TOKEN" \
  https://carebridge-api.onrender.com/api/v1/patients
```

### Test Frontend

1. Open your frontend URL in browser
2. You should see the login page
3. Click on "Demo Credentials" section
4. Try logging in with:
   - **Email**: admin@carebridge.com
   - **Password**: Admin@123
5. After login, you should see the dashboard

### Access API Documentation

Swagger UI is available at:
```
https://carebridge-api.onrender.com/api/swagger-ui.html
```

---

## Troubleshooting

### Backend Won't Deploy

**Error: "Build failed"**

**Solutions:**
1. Check build command is correct:
   ```
   cd backend && mvn clean install
   ```
2. Verify Java version is correct (17+)
3. Check Maven dependencies are available
4. View full deployment logs in Render dashboard

**Error: "Database connection failed"**

**Solutions:**
1. Verify `DATABASE_URL` environment variable is set correctly
2. Check database is running and accessible
3. Verify credentials are correct
4. Test connection:
   ```bash
   psql postgresql://user:pass@host:5432/db
   ```

### Frontend Won't Load

**Error: "Page is blank" or "Cannot fetch API"**

**Solutions:**
1. Check API URL in `frontend/js/config.js`
2. Verify CORS is enabled on backend
3. Check browser console for errors (F12 → Console)
4. Ensure backend service is running

**Error: "API endpoint returns 403/401"**

**Solutions:**
1. Check JWT token is valid
2. Verify authentication endpoint returns token
3. Check token is being sent in request headers
4. Clear browser cache and localStorage

### Services Won't Connect

**Error: "CORS policy" or "No 'Access-Control-Allow-Origin'"**

**Solutions:**
Backend already has CORS configured for:
- `http://localhost:*`
- `https://carebridge-*.onrender.com`

If using custom domain:
1. Update `SecurityConfig.java` with your domain
2. Redeploy backend

### Database Issues

**Error: "Table doesn't exist"**

**Solutions:**
1. Check if initial migration ran
2. Verify `data.sql` exists and is in resources
3. Check Spring JPA auto-create is enabled
4. Manually run SQL from `backend/src/main/resources/data.sql`

**Error: "Connection timeout"**

**Solutions:**
1. Check database is online in Render dashboard
2. Verify network is allowing PostgreSQL port 5432
3. Test connection string locally first
4. Check database service status

---

## Performance Optimization

### Free Tier Limitations
- Services spin down after 15 minutes of inactivity
- Performance may be slower than paid plans
- Database has 100MB limit

### Upgrade to Paid Plans
1. Click service → **Settings**
2. Click **Change Plan**
3. Select **Standard** or higher
4. Services will auto-restart with new resources

---

## Monitoring

### View Logs
1. Go to service dashboard
2. Click **Logs**
3. View real-time application logs

### Common Log Entries
- `Tomcat started on port 8080` - Backend is running
- `JPA/Hibernate: Table created` - Database initialized
- `JWT token validated` - Authentication working

### Set Up Alerts (Paid Feature)
Monitor service health and get notifications on failures.

---

## Maintenance

### Updating Code
1. Push changes to GitHub main branch
2. Render automatically redeploys
3. Monitor deployment in Render dashboard

### Database Backups
1. Render provides automatic backups for paid plans
2. Free tier: Export data regularly:
   ```bash
   pg_dump postgresql://user:pass@host:5432/db > backup.sql
   ```

### Scaling
1. When users exceed free tier limits
2. Upgrade to Standard or higher plan
3. Services maintain data while scaling

---

## Support & Next Steps

### Documentation
- **Backend Docs**: See [backend/README.md](backend/README.md)
- **API Docs**: Available at `/api/swagger-ui.html` after deployment
- **Full Guide**: See [README.md](README.md)

### Contact
For issues or questions about deployment:
1. Check Render dashboard logs
2. Review this guide's troubleshooting section
3. Check backend README for backend-specific issues

### Next Steps
After successful deployment:
1. ✅ Set up custom domain (optional)
2. ✅ Configure SSL/HTTPS (automatic on Render)
3. ✅ Set up monitoring and alerts
4. ✅ Create admin user accounts
5. ✅ Import initial hospital data
6. ✅ Train staff on system usage

---

## Security Checklist

- [ ] Change JWT secret in production
- [ ] Use strong passwords for all accounts
- [ ] Enable HTTPS (automatic on Render)
- [ ] Configure firewall rules
- [ ] Regular database backups
- [ ] Update dependencies regularly
- [ ] Monitor access logs
- [ ] Implement data encryption for sensitive fields
- [ ] Set up audit logging
- [ ] Review security policies quarterly

---

## Production Deployment Checklist

- [ ] Backend deployed and healthy
- [ ] Database created and initialized
- [ ] Frontend deployed and accessible
- [ ] Authentication working end-to-end
- [ ] API endpoints responding correctly
- [ ] Database backups configured
- [ ] Monitoring and alerts enabled
- [ ] Custom domain configured (optional)
- [ ] SSL/HTTPS verified
- [ ] Security hardening completed
- [ ] Staff trained on system
- [ ] Go-live procedures documented

---

**Version**: 1.0.0  
**Last Updated**: December 2024  
**Status**: Ready for Production

For the latest updates, check: https://github.com/willy2026/CareBridge-Healthcare
