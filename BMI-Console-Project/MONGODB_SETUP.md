# MongoDB Setup Guide for BMI Console Project

## Option 1: Manual MongoDB Download & Setup (Recommended for your system)

### Step 1: Download MongoDB Binaries
1. Visit: https://www.mongodb.com/try/download/community
2. Select:
   - Version: 7.0.5 (or latest)
   - OS: Windows
   - Package: ZIP
3. Extract to: `C:\mongodb-7.0.5\` (or any location without spaces)

### Step 2: Create Data Directory
```batch
mkdir C:\mongodb-data
mkdir C:\mongodb-logs
```

### Step 3: Start MongoDB Server
Run this command in Command Prompt (as Administrator):
```batch
C:\mongodb-7.0.5\bin\mongod.exe --dbpath C:\mongodb-data --logpath C:\mongodb-logs\mongod.log --logappend
```

You should see: `waiting for connections on port 27017`

### Step 4: Create Database (in another terminal)
```batch
C:\mongodb-7.0.5\bin\mongosh.exe
```

Then run these commands:
```javascript
use bmi_database
db.createCollection("bmi_records")
show dbs
show collections
exit
```

### Step 5: Run Your Java App
```batch
cd C:\Users\Hp\Desktop\BMI-Console-Project
java -cp "bin;lib/*" main.Main
```

---

## Option 2: MongoDB Atlas (Cloud - Free Tier)

1. Go to: https://www.mongodb.com/cloud/atlas
2. Sign up for free account
3. Create a cluster (shared M0)
4. Get connection string (looks like): `mongodb+srv://username:password@cluster.mongodb.net/`
5. Update `MongoDBConnection.java` line 18 with your Atlas connection string

---

## Option 3: Using Online MongoDB Sandbox
- Visit: https://www.mongodb.com/docs/manual/tutorial/install-mongodb-on-windows/
- Follow the "Install MongoDB Community Edition" section

---

## Troubleshooting

**If mongod.exe shows "Address already in use":**
- MongoDB is already running
- Or another service is using port 27017
- Kill the process: `taskkill /IM mongod.exe /F`

**If mongosh connection fails:**
- Ensure mongod.exe is running in another terminal first
- Wait 5 seconds after starting mongod before connecting

**If your Java app still shows "Connection refused":**
- Check mongod.exe is running (`tasklist | find mongod`)
- Check port 27017 is open: `netstat -an | find ":27017"`
- Verify `MongoDBConnection.java` has correct connection string

---

## Quick Start Command (Once set up)

Keep this open:
```batch
C:\mongodb-7.0.5\bin\mongod.exe --dbpath C:\mongodb-data
```

Then run your app:
```batch
cd C:\Users\Hp\Desktop\BMI-Console-Project
java -cp "bin;lib/*" main.Main
```

---

## Verify Setup

To test connection, run:
```batch
C:\mongodb-7.0.5\bin\mongosh.exe
db.version()
exit
```

If you see version output, MongoDB is working correctly!
