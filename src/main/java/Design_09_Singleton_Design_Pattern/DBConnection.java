package Design_09_Singleton_Design_Pattern;


//Type -1,Basic Singleton (Single Threaded)

//Eager Initialization
public class DBConnection {

    private static DBConnection conObj =new DBConnection();  //That is Eager Initialization

    private DBConnection(){

    }

    public static DBConnection getInstance(){
        return conObj;

    }

    public static void main(String[] args) {
        Design_09_Singleton_Design_Pattern.DBConnection connObject =DBConnection.getInstance();
        System.out.println(connObject);

    }

}
