# How to Set Environment Variables on Render.com - Step by Step Guide

## 📺 Video Alternative
If you prefer a visual walkthrough, Render.com has documentation at:
https://render.com/docs/environment-variables

## 🎯 Step-by-Step Instructions

### STEP 1: Go to Your Service in Render Dashboard

1. Open: https://dashboard.render.com
2. Log in with your Render account
3. Find your backend service (carebridge-api)
4. Click on it to open the service page

```
Dashboard
  └─ Your Services
     └─ carebridge-api  ← CLICK HERE
```

---

### STEP 2: Navigate to Environment Variables Section

Once you're on your service page:

1. Look for the left sidebar menu
2. Find and click **"Environment"**
3. You should see an empty list or existing variables

```
SERVICE PAGE (carebridge-api)
├─ Deploy
├─ Events
├─ Logs
├─ Settings
└─ Environment  ← CLICK HERE
```

---

### STEP 3: Add Environment Variables

You'll see a form that looks like this:

```
┌─────────────────────────────────────────────────────────┐
│ ENVIRONMENT VARIABLES                                   │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  Key                    Value                          │
│  ┌────────────────┐  ┌──────────────────────────────┐ │
│  │ DATABASE_URL   │  │ postgresql://...             │ │
│  └────────────────┘  └──────────────────────────────┘ │
│                                                         │
│  ┌────────────────┐  ┌──────────────────────────────┐ │
│  │ JWT_SECRET     │  │ your-secret-key...           │ │
│  └────────────────┘  └──────────────────────────────┘ │
│                                                         │
│                    [+ Add Variable] [Save Changes]     │
└─────────────────────────────────────────────────────────┘
```

---

### STEP 4: Add First Variable - DATABASE_URL

1. Click the **"+ Add Variable"** button (or first Key field if empty)
2. In the **Key** field, type: `DATABASE_URL`
3. In the **Value** field, type your database URL:
   ```
   postgresql://postgres:postgres@localhost:5432/carebridge_db
   ```
   
   Or if using Render PostgreSQL (recommended):
   ```
   postgresql://postgres:YOUR_PASSWORD@carebridge-db.c8jg0qn.postgres.render.com:5432/carebridge_db
   ```

**Example:**
```
Key:   DATABASE_URL
Value: postgresql://postgres:postgres@carebridge-db.c8jg0qn.postgres.render.com:5432/carebridge_db
```

---

### STEP 5: Add Second Variable - JWT_SECRET

1. Click **"+ Add Variable"** again (or move to next row)
2. In the **Key** field, type: `JWT_SECRET`
3. In the **Value** field, type a long random string (at least 32 characters):
   ```
   your-very-long-secret-key-at-least-32-characters-make-it-random
   ```

**Example:**
```
Key:   JWT_SECRET
Value: MySuper$ecretKey123!@#$%^&*()_+-=[]{}|;:',.<>?/~`
```

**⚠️ IMPORTANT:** Use a long, random string in production. This secures your JWT tokens.

---

### STEP 6: Add Third Variable - JWT_EXPIRATION

1. Click **"+ Add Variable"** again
2. In the **Key** field, type: `JWT_EXPIRATION`
3. In the **Value** field, type: `86400000`
   (This means tokens expire in 24 hours)

**Example:**
```
Key:   JWT_EXPIRATION
Value: 86400000
```

---

### STEP 7: Add Fourth Variable - SPRING_PROFILE

1. Click **"+ Add Variable"** again
2. In the **Key** field, type: `SPRING_PROFILE`
3. In the **Value** field, type: `prod`

**Example:**
```
Key:   SPRING_PROFILE
Value: prod
```

---

### STEP 8: Save Your Changes

After adding all variables, you should see:

```
┌────────────────────┬──────────────────────────────────┐
│ KEY                │ VALUE                            │
├────────────────────┼──────────────────────────────────┤
│ DATABASE_URL       │ postgresql://postgres:pass@...   │
│ JWT_SECRET         │ MySuper$ecretKey123!@#$...       │
│ JWT_EXPIRATION     │ 86400000                         │
│ SPRING_PROFILE     │ prod                             │
└────────────────────┴──────────────────────────────────┘
```

**Click the "Save Changes" button** (usually blue button at bottom right)

---

### STEP 9: Wait for Automatic Redeploy

After saving:
1. Render will automatically redeploy your service
2. You'll see a notification: "Deployment started"
3. Wait 2-5 minutes for deployment to complete
4. Watch the "Events" tab to see deployment progress

```
✓ Starting new deployment...
✓ Building...
✓ Deploying...
✓ Running
```

---

## 📋 Complete Variable Reference

Here's what each variable does:

| Variable | Meaning | Example Value |
|----------|---------|----------------|
| `DATABASE_URL` | PostgreSQL connection string | `postgresql://user:pass@host:5432/db` |
| `JWT_SECRET` | Secret key for encrypting tokens | Long random string (32+ chars) |
| `JWT_EXPIRATION` | Token expiration time in milliseconds | `86400000` (24 hours) |
| `SPRING_PROFILE` | Environment profile | `prod` (production) or `dev` |

---

## 🔍 How to Get DATABASE_URL

### If using Render PostgreSQL:

1. Go back to dashboard
2. Find your PostgreSQL database service
3. Click on it
4. Look for "Internal Database URL" (don't use external URL)
5. Copy the entire URL
6. Paste it into the `DATABASE_URL` variable

**URL looks like:**
```
postgresql://postgres:PASSWORD@carebridge-db.c8jg0qn.postgres.render.com:5432/carebridge_db
```

---

## ✅ Verification Checklist

After setting environment variables:

- [ ] DATABASE_URL is set and correct
- [ ] JWT_SECRET is a strong, random string (32+ characters)
- [ ] JWT_EXPIRATION is set to `86400000`
- [ ] SPRING_PROFILE is set to `prod`
- [ ] All 4 variables are visible in the Environment section
- [ ] "Save Changes" button was clicked
- [ ] Deployment started automatically
- [ ] Deployment completed successfully

---

## 🧪 Testing After Deployment

Once deployment completes, test it:

1. Open terminal/command prompt
2. Test the health endpoint:
   ```bash
   curl https://carebridge-api.onrender.com/api/v1/health
   ```

3. Expected response:
   ```json
   {"status":"UP"}
   ```

4. If you get an error, check:
   - Deployment logs (Events tab)
   - Environment variables are correct
   - Database is running and accessible

---

## 🆘 Common Issues

### Issue: "Invalid environment variable"
**Solution:** 
- Check spelling (capitalization matters)
- No extra spaces in Key or Value
- PostgreSQL URL doesn't have typos

### Issue: "Database connection failed"
**Solution:**
- Verify DATABASE_URL is correct
- Check database credentials
- Ensure database service is running
- Try connecting with psql client first

### Issue: "JWT token error"
**Solution:**
- JWT_SECRET should be long random string
- Not too short (at least 32 characters)
- Use special characters for security

### Issue: "Service won't start"
**Solution:**
- Check deployment logs (Events tab)
- Look for specific error messages
- Redeploy manually if needed
- Contact Render support with error details

---

## 📸 Screenshots Reference

### Environment Variables Page Layout:
```
┌─ Dashboard
├─ Your service: carebridge-api
└─ Left Menu
   ├─ Deploy
   ├─ Events
   ├─ Logs
   ├─ Metrics
   ├─ Settings
   └─ Environment  ← You are here
      
      Form:
      ┌──────────────────────────────────────┐
      │ Key              │ Value              │
      ├──────────────────┼────────────────────┤
      │ DATABASE_URL     │ postgresql://...   │
      │ JWT_SECRET       │ MySecret...        │
      │ JWT_EXPIRATION   │ 86400000           │
      │ SPRING_PROFILE   │ prod               │
      └──────────────────────────────────────┘
      
      [+ Add Variable]        [Save Changes]
```

---

## 🎯 Final Steps

After environment variables are saved and deployment completes:

1. ✅ Backend is running with correct configuration
2. ✅ Database connection is established
3. ✅ JWT authentication is configured
4. ✅ System is ready to receive requests

Next: Deploy your frontend and PostgreSQL database (see DEPLOYMENT_GUIDE.md for complete instructions)

---

**Need more help?** 
- Check Render.com documentation: https://render.com/docs
- Review DEPLOYMENT_GUIDE.md for complete deployment instructions
- Check backend logs if something isn't working

Good luck! 🚀
