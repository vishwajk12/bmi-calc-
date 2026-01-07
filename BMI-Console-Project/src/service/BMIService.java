package service;

import db.MongoDBConnection;
import model.BMIRecord;

import com.mongodb.client.MongoCollection;
import org.bson.Document;
import java.util.ArrayList;
import java.util.List;

public class BMIService {

    private MongoCollection<Document> collection;
    private List<BMIRecord> inMemoryRecords = new ArrayList<>();
    private boolean usingInMemory = false;

    public BMIService() {
        try {
            collection = MongoDBConnection
                    .getDatabase()
                    .getCollection("bmi_records");
        } catch (Exception e) {
            System.out.println("\n[INFO] MongoDB connection failed. Using in-memory storage instead.\n");
            usingInMemory = true;
        }
    }

    public double calculateBMI(double height, double weight) {
        return weight / (height * height);
    }

    public String getCategory(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    public void saveRecord(BMIRecord record) {
        if (usingInMemory) {
            inMemoryRecords.add(record);
        } else {
            try {
                Document doc = new Document("name", record.getName())
                        .append("height", record.getHeight())
                        .append("weight", record.getWeight())
                        .append("bmi", record.getBmi())
                        .append("category", record.getCategory());
                collection.insertOne(doc);
            } catch (Exception e) {
                System.out.println("Failed to save to MongoDB, using in-memory storage.");
                usingInMemory = true;
                inMemoryRecords.add(record);
            }
        }
        System.out.println("Record saved successfully!");
    }

    public void showAllRecords() {
        System.out.println("\n=== ALL BMI RECORDS ===");
        if (usingInMemory) {
            if (inMemoryRecords.isEmpty()) {
                System.out.println("No records found.");
            } else {
                for (BMIRecord record : inMemoryRecords) {
                    System.out.println("Name: " + record.getName() +
                            ", Height: " + record.getHeight() +
                            ", Weight: " + record.getWeight() +
                            ", BMI: " + record.getBmi() +
                            ", Category: " + record.getCategory());
                }
            }
        } else {
            try {
                for (Document doc : collection.find()) {
                    System.out.println("Name: " + doc.getString("name") +
                            ", Height: " + doc.getDouble("height") +
                            ", Weight: " + doc.getDouble("weight") +
                            ", BMI: " + doc.getDouble("bmi") +
                            ", Category: " + doc.getString("category"));
                }
            } catch (Exception e) {
                System.out.println("Failed to retrieve records from MongoDB.");
                usingInMemory = true;
                showAllRecords();
            }
        }
    }
}
