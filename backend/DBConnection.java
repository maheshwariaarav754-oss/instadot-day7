import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class DBConnection {

    private static final String CONNECTION_STRING =
            "mongodb://localhost:27017";

    private static MongoDatabase database;

    static {

        try {

            MongoClient client =
                    MongoClients.create(CONNECTION_STRING);

            database =
                    client.getDatabase("inventoryDB");

            System.out.println(
                    "Connected to : "
                            + database.getName()
            );

        } catch (Exception e) {

            System.out.println(
                    "Database Connection Failed"
            );

            e.printStackTrace();
        }
    }

    public static MongoDatabase getDatabase() {

        return database;
    }
}