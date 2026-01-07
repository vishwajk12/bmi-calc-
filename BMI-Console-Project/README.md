# BMI Console Application - Complete Setup Guide

## 📋 Quick Start (3 Steps)

### Step 1: Start MongoDB Server
Double-click: **`start_mongodb.bat`**
- Or manually run: `C:\mongodb-7.0.5\bin\mongod.exe --dbpath C:\mongodb-data`
- Keep this window open!

### Step 2: Initialize Database (in another terminal)
Double-click: **`setup_database.bat`**
- This creates the database and collection
- Inserts a sample record

### Step 3: Run Your App
```batch
java -cp "bin;lib/*" main.Main
```

---

## 📁 Project Structure

```
BMI-Console-Project/
├── src/
│   ├── db/
│   │   ├── MongoDBConnection.java    (MongoDB connection config)
│   │   └── DatabaseInitializer.java  (Database setup - NEW!)
│   ├── model/
│   │   └── BMIRecord.java            (Data model)
│   ├── service/
│   │   └── BMIService.java           (Business logic)
│   └── main/
│       └── Main.java                 (Application entry point)
├── bin/                              (Compiled .class files)
├── lib/                              (MongoDB drivers)
├── start_mongodb.bat                 (START MONGODB - NEW!)
├── setup_database.bat                (INITIALIZE DB - NEW!)
├── MONGODB_SETUP.md                  (MongoDB installation guide)
├── CREATE_COLLECTION.md              (Collection creation methods)
└── README.md                         (This file)
```

---

## 🚀 Detailed Setup Instructions

### Prerequisites
1. **Java Development Kit (JDK)** - Already installed (Java 25)
2. **MongoDB** - Download from: https://www.mongodb.com/try/download/community
   - Choose: Windows, ZIP format
   - Extract to: `C:\mongodb-7.0.5\`

### Full Installation Steps

#### 1️⃣ Download MongoDB
```
https://fastdl.mongodb.org/windows/mongodb-windows-x86_64-7.0.5.zip
```

#### 2️⃣ Extract MongoDB
- Extract to: `C:\mongodb-7.0.5\`
- The path should look like: `C:\mongodb-7.0.5\bin\mongod.exe`

#### 3️⃣ Create Data Directory
```batch
mkdir C:\mongodb-data
mkdir C:\mongodb-logs
```

#### 4️⃣ Start MongoDB
```batch
cd c:\Users\Hp\Desktop\BMI-Console-Project
start_mongodb.bat
```
OR manually:
```batch
C:\mongodb-7.0.5\bin\mongod.exe --dbpath C:\mongodb-data
```

#### 5️⃣ Initialize Database (in NEW terminal)
```batch
cd c:\Users\Hp\Desktop\BMI-Console-Project
setup_database.bat
```

#### 6️⃣ Run the Application
```batch
cd c:\Users\Hp\Desktop\BMI-Console-Project
java -cp "bin;lib/*" main.Main
```

---

## 💾 Database Structure

**Database:** `bmi_database`  
**Collection:** `bmi_records`  

**Document Schema:**
```json
{
  "_id": ObjectId("..."),
  "name": "John Doe",
  "height": 1.75,
  "weight": 75.0,
  "bmi": 24.49,
  "category": "Normal"
}
```

---

## 🎯 Application Features

### 1. Calculate BMI
- Input: Name, Height (meters), Weight (kg)
- Output: BMI value, Category
- Saves to MongoDB

### 2. View All Records
- Displays all saved BMI records from MongoDB
- Shows: Name, Height, Weight, BMI, Category

### 3. Exit
- Closes the application gracefully

---

## 📊 Testing the Setup

### Verify MongoDB is Running
```batch
netstat -an | findstr ":27017"
```
Should show: `LISTENING` on port 27017

### Check Database & Collection
```batch
C:\mongodb-7.0.5\bin\mongosh.exe
use bmi_database
db.bmi_records.find()
exit
```

### Use MongoDB Compass (GUI)
1. Download: https://www.mongodb.com/products/tools/compass
2. Connect to: `mongodb://localhost:27017`
3. Browse: `bmi_database` → `bmi_records`

---

## ⚠️ Troubleshooting

| Issue | Solution |
|-------|----------|
| **"Connection refused"** | Start MongoDB first: `start_mongodb.bat` |
| **"Address already in use"** | Another MongoDB is running. Use `taskkill /IM mongod.exe /F` |
| **"Path not found"** | Extract MongoDB to `C:\mongodb-7.0.5\` |
| **"Database initialization failed"** | Make sure mongod.exe is running in another terminal |
| **"No records showing"** | Run `setup_database.bat` to insert sample data |

---

## 🔄 Regular Usage (After Setup)

**Every time you want to use the app:**

**Terminal 1 - Start MongoDB:**
```batch
double-click start_mongodb.bat
```
(OR keep it running in background)

**Terminal 2 - Run App:**
```batch
cd c:\Users\Hp\Desktop\BMI-Console-Project
java -cp "bin;lib/*" main.Main
```

---

## 📝 MongoDB Commands Reference

### Connect to MongoDB
```javascript
mongosh.exe
```

### List Databases
```javascript
show dbs
```

### Use Specific Database
```javascript
use bmi_database
```

### List Collections
```javascript
show collections
```

### View All Documents
```javascript
db.bmi_records.find()
```

### View Pretty Format
```javascript
db.bmi_records.find().pretty()
```

### Count Documents
```javascript
db.bmi_records.countDocuments()
```

### Clear Collection
```javascript
db.bmi_records.deleteMany({})
```

### Drop Collection
```javascript
db.bmi_records.drop()
```

---

## 🎓 Learning Resources

- **MongoDB Official**: https://docs.mongodb.com/
- **MongoDB Basics**: https://www.mongodb.com/docs/manual/
- **Java MongoDB Driver**: https://www.mongodb.com/docs/drivers/java/
- **BMI Information**: https://www.cdc.gov/healthyweight/assessing/bmi/

---

## 📞 Support

If you encounter issues:
1. Check the **Troubleshooting** section above
2. Verify MongoDB is running: `netstat -an | findstr ":27017"`
3. Check logs: `C:\mongodb-logs\mongod.log`
4. Restart everything: Stop mongod.exe → Close all terminals → Start fresh

---

## ✅ Verification Checklist

- [ ] Java is installed (check: `java -version`)
- [ ] MongoDB is downloaded and extracted to `C:\mongodb-7.0.5\`
- [ ] Data directory exists: `C:\mongodb-data\`
- [ ] MongoDB starts without errors: `start_mongodb.bat`
- [ ] Database initializes: `setup_database.bat`
- [ ] App runs: `java -cp "bin;lib/*" main.Main`
- [ ] Can view records in app (option 2)
- [ ] Can see data in MongoDB Compass

---

## 📌 Important Notes

- **Keep MongoDB running** while using the application
- **Fallback mode** is active - if MongoDB fails, the app uses in-memory storage
- **Sample data** is inserted automatically during initialization
- **No additional setup** is needed after first initialization

---

## 🎉 You're All Set!

Your BMI Console Application is now fully configured with MongoDB!

Start using it:
```batch
start_mongodb.bat
(in another terminal)
java -cp "bin;lib/*" main.Main
```

Enjoy! 🚀
