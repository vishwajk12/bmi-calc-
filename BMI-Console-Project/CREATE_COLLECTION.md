# How to Create MongoDB Collection for BMI Application

## Method 1: Using the DatabaseInitializer Script (EASIEST)

This is the quickest way to set up your database.

### Step 1: Compile the DatabaseInitializer
```batch
cd C:\Users\Hp\Desktop\BMI-Console-Project
javac -d bin -cp "lib/*" src/db/DatabaseInitializer.java
```

### Step 2: Start MongoDB Server (if not running)
Open a Command Prompt and run:
```batch
C:\mongodb-7.0.5\bin\mongod.exe --dbpath C:\mongodb-data
```
Wait until you see: `waiting for connections on port 27017`

### Step 3: Run the Initializer (in another terminal)
```batch
cd C:\Users\Hp\Desktop\BMI-Console-Project
java -cp "bin;lib/*" db.DatabaseInitializer
```

You should see:
```
✓ Connected to MongoDB successfully!
✓ Database: bmi_database
✓ Created collection: bmi_records
✓ Created index on 'name' field
✓ Inserted sample record

╔════════════════════════════════════╗
║    DATABASE INITIALIZED ✓           ║
╚════════════════════════════════════╝
Database: bmi_database
Collection: bmi_records
Total Records: 1
```

---

## Method 2: Using MongoDB Compass (GUI)

### Step 1: Download & Install MongoDB Compass
- Download from: https://www.mongodb.com/products/tools/compass
- Install and launch

### Step 2: Connect to MongoDB
- Click "New Connection"
- Keep default: `mongodb://localhost:27017`
- Click "Connect"

### Step 3: Create Database
- Right-click "Databases" on the left
- Click "Create Database"
- Database name: `bmi_database`
- Collection name: `bmi_records`
- Click "Create Database"

### Step 4: Insert Sample Document
- Click on `bmi_records` collection
- Click "Insert Document" button
- Paste this JSON:
```json
{
  "name": "Sample User",
  "height": 1.75,
  "weight": 70.0,
  "bmi": 22.86,
  "category": "Normal"
}
```
- Click "Insert"

---

## Method 3: Using MongoDB Shell (mongosh)

### Step 1: Open MongoDB Shell
```batch
C:\mongodb-7.0.5\bin\mongosh.exe
```

### Step 2: Run These Commands
```javascript
// Switch to database
use bmi_database

// Create collection
db.createCollection("bmi_records")

// Insert sample document
db.bmi_records.insertOne({
  name: "Sample User",
  height: 1.75,
  weight: 70.0,
  bmi: 22.86,
  category: "Normal"
})

// Verify
db.bmi_records.find()

// Exit
exit
```

---

## Verify Collection Created

### Option A: Using Compass
- Open MongoDB Compass
- Connect to localhost:27017
- Navigate: `bmi_database` → `bmi_records`
- You should see 1 sample record

### Option B: Using Shell
```javascript
use bmi_database
db.bmi_records.find()
// Should show 1 document
```

### Option C: Using Java App
```batch
cd C:\Users\Hp\Desktop\BMI-Console-Project
java -cp "bin;lib/*" main.Main
// Select option 2: View All Records
// Should see: "Name: Sample User, Height: 1.7, Weight: 70.0, BMI: 22.86, Category: Normal"
```

---

## Collection Schema

Your `bmi_records` collection has this structure:

```javascript
{
  "_id": ObjectId("..."),        // Auto-generated MongoDB ID
  "name": String,                // User's name
  "height": Number,              // Height in meters
  "weight": Number,              // Weight in kg
  "bmi": Number,                 // Calculated BMI
  "category": String             // BMI Category (Underweight, Normal, Overweight, Obese)
}
```

---

## Troubleshooting

| Problem | Solution |
|---------|----------|
| **Connection Refused** | Make sure mongod.exe is running in another terminal |
| **Collection Already Exists** | The initializer will skip creation if collection exists (safe!) |
| **No Documents Show Up** | Try Method 1 (DatabaseInitializer) to auto-insert sample data |
| **Compass Won't Connect** | Verify mongod is running, then click "Try New Connection" in Compass |

---

## Next Steps

Once collection is created and you see the sample record:

```batch
# Run your BMI Console Application
cd C:\Users\Hp\Desktop\BMI-Console-Project
java -cp "bin;lib/*" main.Main
```

Start calculating BMI records - they will be saved to MongoDB!
