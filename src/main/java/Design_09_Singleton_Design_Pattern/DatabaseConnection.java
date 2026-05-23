package Design_09_Singleton_Design_Pattern;
//Type-4 DBConnection_Double_Locking

/*Thread A → Check 1 (null) → waits for lock
Thread B → Check 1 (null) → waits for lock
Thread A → gets lock → Check 2 (null) → creates instance → releases lock
Thread B → gets lock → Check 2 (NOT null) → skips creation ✅*/


public class DatabaseConnection {

    // volatile — ensures visibility across threads
    private static volatile DatabaseConnection instance;

    private DatabaseConnection() {}

    public static DatabaseConnection getInstance() {

        if (instance == null) {                    // Check 1 (no lock)
            synchronized (DatabaseConnection.class) {
                if (instance == null) {            // Check 2 (with lock)
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;                           // Fast path — no lock needed
    }
}
