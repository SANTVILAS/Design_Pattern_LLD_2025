package Design_09_Singleton_Design_Pattern;


//Type-3 Synchronization
public class DBConnection_Synchronization {

    private static DBConnection_Synchronization conObj;


    private DBConnection_Synchronization(){

    }

   synchronized public static DBConnection_Synchronization getInstance(){
        if(conObj==null){
            return new DBConnection_Synchronization();
        }
        return conObj;
    }
}
