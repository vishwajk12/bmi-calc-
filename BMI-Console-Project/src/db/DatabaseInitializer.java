package db;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import java.util.Arrays;

public class DatabaseInitializer {

    public static void main(String[] args) {
        try {
            // Connect to MongoDB
            MongoClient client = MongoClients.create("mongodb://localhost:27017/?serverSelectionTimeoutMS=5000&connectTimeoutMS=5000");
            MongoDatabase database = client.getDatabase("BMI");

            System.out.println("✓ Connected to MongoDB successfully!");
            System.out.println("✓ Database: BMI");

            // Drop existing collection if it exists (optional - comment out to keep data)
            // database.getCollection("bmi_records").drop();
            // System.out.println("✓ Dropped existing bmi_records collection");

            // Create collection with validation schema
            try {
                database.createCollection("bmi_records");
                System.out.println("✓ Created collection: bmi_records");
            } catch (com.mongodb.MongoCommandException e) {
                if (e.getErrorMessage().contains("already exists")) {
                    System.out.println("✓ Collection 'bmi_records' already exists");
                } else {
                    throw e;
                }
            }

            // Get the collection
            MongoCollection<Document> collection = database.getCollection("bmi_records");

            // Create an index on the 'name' field for faster queries
            try {
                collection.createIndex(new Document("name", 1));
                System.out.println("✓ Created index on 'name' field");
            } catch (Exception e) {
                System.out.println("ℹ Index creation skipped or already exists");
            }

            // Insert sample document to verify collection works
            Document sampleRecord = new Document("name", "Sample User")
                    .append("height", 1.75)
                    .append("weight", 70.0)
                    .append("bmi", 22.86)
                    .append("category", "Normal");

            // Check if sample already exists
            long count = collection.countDocuments();
            if (count == 0) {
                collection.insertOne(sampleRecord);
                System.out.println("✓ Inserted sample record");
            }

            // Display collection stats
            System.out.println("\n╔════════════════════════════════════╗");
            System.out.println("║    DATABASE INITIALIZED ✓           ║");
            System.out.println("╚════════════════════════════════════╝");
            System.out.println("Database: BMI");
            System.out.println("Collection: bmi_records");
            System.out.println("Total Records: " + collection.countDocuments());
            System.out.println("\nYou can now run your BMI Console Application!");
            System.out.println("Command: java -cp \"bin;lib/*\" main.Main");

            client.close();

        } catch (Exception e) {
            System.err.println("✗ ERROR: Failed to initialize database");
            System.err.println("Make sure MongoDB is running on localhost:27017");
            System.err.println("\nTo start MongoDB, run:");
            System.err.println("C:\\mongodb-7.0.5\\bin\\mongod.exe --dbpath C:\\mongodb-data");
            System.err.println("\nError details: " + e.getMessage());
        }
    }
}
