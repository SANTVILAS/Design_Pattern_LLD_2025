package Design_09_Singleton_Design_Pattern;


// Type -1 Lazy Initialization
public class DBConnection_Lazy_Initialization {

    private static DBConnection_Lazy_Initialization conObj;


    private DBConnection_Lazy_Initialization(){

    }

    public static DBConnection_Lazy_Initialization getInstance(){ // Here we have issue like multiple thread trying to access
       //this object 2 object will be created the slution sysnchronization
        if(conObj==null){
            return new DBConnection_Lazy_Initialization();
        }
        return conObj;
    }
}
