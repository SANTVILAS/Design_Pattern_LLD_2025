package Design_09_Singleton_Design_Pattern;

public class Test {
        //1 private Static variable

    private static Test t = new Test(); ;

    //2 Private constructorNo one can call new from outside

     private Test(){
         System.out.println("Constructor creatin...");
     }

     //3.public factory method or Public static methodOnly way to access the instance

    public Test getRef(){
       return t;
    }

    public static void main(String[] args) {

        System.out.println(A.getRef());
        System.out.println(A.getRef());
        System.out.println(A.getRef());
    }
}
