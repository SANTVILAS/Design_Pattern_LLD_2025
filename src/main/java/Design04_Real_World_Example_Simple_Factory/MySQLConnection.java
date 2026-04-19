package Design04_Real_World_Example_Simple_Factory;

public class MySQLConnection implements DatabaseConnection{


    @Override
    public void disconnect() {
        System.out.println("Disconnecting from MySQL database...");
    }

    @Override
    public void connect() {
        System.out.println("Connecting to MySQL database...");
    }
}
