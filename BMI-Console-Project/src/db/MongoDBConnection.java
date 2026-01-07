package db;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.MongoTimeoutException;

public class MongoDBConnection {

    private static MongoDatabase database;
    private static boolean connectionTested = false;
    private static boolean connectionAvailable = false;

    public static MongoDatabase getDatabase() {
        if (!connectionTested) {
            connectionTested = true;
            try {
                // Try local MongoDB first, with fallback to production timeout
                String mongoUri = "mongodb://localhost:27017/?serverSelectionTimeoutMS=3000&connectTimeoutMS=3000";
                MongoClient client = MongoClients.create(mongoUri);
                database = client.getDatabase("BMI");
                // Test connection immediately
                database.listCollectionNames().first();
                connectionAvailable = true;
            } catch (MongoTimeoutException | com.mongodb.MongoSocketOpenException e) {
                connectionAvailable = false;
                throw new RuntimeException("MongoDB is not available. Using in-memory storage instead.");
            } catch (Exception e) {
                connectionAvailable = false;
                throw new RuntimeException("Failed to connect to MongoDB: " + e.getMessage());
            }
        }
        
        if (!connectionAvailable) {
            throw new RuntimeException("MongoDB connection not available");
        }
        
        return database;
    }
}
