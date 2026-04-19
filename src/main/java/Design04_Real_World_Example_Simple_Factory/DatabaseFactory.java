package Design04_Real_World_Example_Simple_Factory;

public class DatabaseFactory {


    public static DatabaseConnection createConenction(String dbType){

        if (dbType == null || dbType.isEmpty()) {
            throw new IllegalArgumentException("Database type cannot be null or empty");
        }

     switch (dbType.toLowerCase()){

         case "mysql":
             return new MySQLConnection();
         case "postgresSql":
         case "postgres":
             return new PostgreSQLConnection();
         case "Oracle":
             return new OracleConnection();
         default:
             throw new IllegalArgumentException("\"Unsupported database type: \" + dbType");
     }

    }

}
