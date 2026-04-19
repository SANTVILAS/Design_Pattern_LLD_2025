package Design04_Real_World_Example_Simple_Factory;

public class PostgreSQLConnection implements DatabaseConnection{


    @Override
    public void disconnect() {
        System.out.println("Disconnecting from PostgreSQL database...");
    }

    @Override
    public void connect() {
        System.out.println("Connecting to PostgreSQL database...");
    }
}
