# 🚀 BMI Console - QUICK START GUIDE

## ⚡ Super Quick Setup (Copy-Paste Ready)

### Step 1: Download MongoDB ZIP
```
URL: https://fastdl.mongodb.org/windows/mongodb-windows-x86_64-7.0.5.zip
Extract to: C:\mongodb-7.0.5\
```

### Step 2: Create MongoDB Data Directory
```batch
mkdir C:\mongodb-data
mkdir C:\mongodb-logs
```

### Step 3: Start MongoDB (Keep this window open!)
```batch
C:\mongodb-7.0.5\bin\mongod.exe --dbpath C:\mongodb-data
```
✓ Wait until you see: `waiting for connections on port 27017`

### Step 4: Initialize Database (Open NEW terminal/command prompt)
```batch
cd c:\Users\Hp\Desktop\BMI-Console-Project
setup_database.bat
```
✓ You'll see: Database initialized successfully!

### Step 5: Run Your Application (Another NEW terminal)
```batch
cd c:\Users\Hp\Desktop\BMI-Console-Project
java -cp "bin;lib/*" main.Main
```

---

## 📋 What Each Script Does

### `start_mongodb.bat`
- Starts the MongoDB server
- Keeps it running for your app
- **KEEP THIS OPEN** while using the app

### `setup_database.bat`
- Connects to MongoDB
- Creates `bmi_database` database
- Creates `bmi_records` collection
- Inserts sample test data
- Shows confirmation message

### `java -cp "bin;lib/*" main.Main`
- Runs your BMI Calculator App
- Menu options:
  1. Calculate BMI
  2. View All Records
  3. Exit

---

## ✅ Verification Steps

### Check MongoDB is Running
Open a new terminal and run:
```batch
C:\mongodb-7.0.5\bin\mongosh.exe
db.version()
exit
```
✓ Should show version number

### Check Database Created
```batch
C:\mongodb-7.0.5\bin\mongosh.exe
use bmi_database
db.bmi_records.countDocuments()
exit
```
✓ Should show: `1` (the sample record)

### Test Your App
1. Run `java -cp "bin;lib/*" main.Main`
2. Select option `2` (View All Records)
3. ✓ Should show the sample record

---

## 🎯 Complete Terminal Setup (Visual)

You should have **3 terminals open:**

### Terminal 1: MongoDB Server
```
C:\mongodb-7.0.5\bin\mongod.exe --dbpath C:\mongodb-data

[Output shows: waiting for connections on port 27017]
█ KEEP THIS RUNNING
```

### Terminal 2: Setup/Admin (run once)
```
cd c:\Users\Hp\Desktop\BMI-Console-Project
setup_database.bat

[Output shows: Database initialized ✓]
█ Can close after setup
```

### Terminal 3: Your App (run whenever you want)
```
cd c:\Users\Hp\Desktop\BMI-Console-Project
java -cp "bin;lib/*" main.Main

==== BMI CONSOLE APPLICATION ====
1. Calculate BMI
2. View All Records
3. Exit
Enter choice: █
```

---

## 📊 Collection Structure in MongoDB

```
Database: bmi_database
└── Collection: bmi_records
    ├── _id (auto-generated)
    ├── name (text)
    ├── height (number in meters)
    ├── weight (number in kg)
    ├── bmi (calculated number)
    └── category (text: Normal/Underweight/Overweight/Obese)
```

---

## 🔧 If Something Goes Wrong

### "Connection refused"
```batch
REM MongoDB is not running
REM Solution: Run start_mongodb.bat first
```

### "Address already in use"
```batch
REM Another MongoDB is running
taskkill /IM mongod.exe /F
REM Then restart
```

### "Path not found"
```batch
REM MongoDB not in right location
REM Must be at: C:\mongodb-7.0.5\bin\mongod.exe
```

### "Database initialization failed"
```batch
REM Make sure MongoDB is running!
REM 1. Check Terminal 1 has MongoDB running
REM 2. Run setup_database.bat again
```

---

## 🌐 Alternative: Use MongoDB Cloud (Atlas)

**If you don't want to install MongoDB locally:**

1. Go to: https://www.mongodb.com/cloud/atlas
2. Create free account
3. Create M0 cluster
4. Get connection string
5. Update line 18 in `src/db/MongoDBConnection.java`:
   ```java
   MongoClient client = MongoClients.create("your-atlas-connection-string");
   ```
6. Recompile and run

---

## 📚 File Reference

| File | Purpose |
|------|---------|
| `start_mongodb.bat` | 🟢 Start MongoDB server |
| `setup_database.bat` | 🔧 Initialize database |
| `src/db/DatabaseInitializer.java` | 📝 Database setup code |
| `src/main/Main.java` | ▶️ Application entry point |
| `README.md` | 📖 Full documentation |
| `CREATE_COLLECTION.md` | 📋 Collection creation guide |

---

## 🎓 Test Drive

```batch
REM 1. Open Terminal 1
start_mongodb.bat

REM 2. Open Terminal 2 (while Terminal 1 is running)
setup_database.bat

REM 3. Open Terminal 3 (while Terminal 1 is running)
java -cp "bin;lib/*" main.Main

REM 4. In the app, press:
   2 (View All Records)
   
   Should see:
   === ALL BMI RECORDS ===
   Name: Sample User, Height: 1.7, Weight: 70.0, BMI: 22.86, Category: Normal
   
REM 5. Try calculating:
   1 (Calculate BMI)
   Your Name
   1.80
   80
   
   Should show: BMI = 24.69, Category = Normal
   
REM 6. View again:
   2 (View All Records)
   
   Should show 2 records now!
```

---

## 💡 Pro Tips

1. **Keep MongoDB running:** Once you start it, you can minimize but don't close it
2. **Only run setup once:** The `setup_database.bat` creates collection once, subsequent runs are safe
3. **Test with sample data:** The initializer adds a test record automatically
4. **Monitor logs:** Check `C:\mongodb-logs\mongod.log` for MongoDB issues
5. **Use MongoDB Compass:** Download GUI tool for visual database browsing

---

## 🎉 Ready to Go!

Your BMI Console Application is fully configured!

**Next time you want to use it:**
1. Double-click `start_mongodb.bat`
2. Open another terminal: `java -cp "bin;lib/*" main.Main`
3. Done! 🚀

---

**Questions?** Check `README.md` for detailed documentation.
