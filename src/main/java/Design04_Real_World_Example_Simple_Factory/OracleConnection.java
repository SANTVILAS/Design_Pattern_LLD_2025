package Design04_Real_World_Example_Simple_Factory;

public class OracleConnection implements DatabaseConnection{


    @Override
    public void connect() {
        System.out.println("Connecting to Oracle database...");
    }

    @Override
    public void disconnect() {
        System.out.println("Disconnecting from Oracle database...");
    }
}
