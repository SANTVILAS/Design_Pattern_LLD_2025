package Design04_Real_World_Example_Simple_Factory;

public class DatabaseDemo {

    public static void main(String[] args) {

       DatabaseConnection mysqlConn= DatabaseFactory.createConenction("mysql");
        DatabaseConnection postgresConn= DatabaseFactory.createConenction("oracle");
        DatabaseConnection oracleConn= DatabaseFactory.createConenction("postgres");

        oracleConn.connect();
        oracleConn.connect();
        oracleConn.connect();



        // Clean up
        mysqlConn.disconnect();
        postgresConn.disconnect();
        oracleConn.disconnect();

        // Demonstrate error handling
        try {
            DatabaseConnection unknownConn = DatabaseFactory.createConenction("mongodb");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }


    }
}
