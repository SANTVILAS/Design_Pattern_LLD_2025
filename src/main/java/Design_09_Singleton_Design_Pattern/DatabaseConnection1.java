package Design_09_Singleton_Design_Pattern;
//Type-5 Best Approach

//refernce==>Javatechie, clude
public class DatabaseConnection1 {

    private DatabaseConnection1() {}

    // Inner static helper class — loaded only when getInstance() is called
    private static class SingletonHelper {
        private static final DatabaseConnection1 INSTANCE = new DatabaseConnection1();
    }

    public static DatabaseConnection1 getInstance() {
        return SingletonHelper.INSTANCE;   // JVM guarantees thread safety!
    }
}