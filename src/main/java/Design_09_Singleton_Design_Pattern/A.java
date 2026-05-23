package Design_09_Singleton_Design_Pattern;


//Reference

//Nagoor babu notes


public class A {

  // // Rule 2: private static instance
    private static A a= null;

 //Rule 1 :p

    private A(){
        System.out.println("Constructor creation...");
    }

    public static A getRef(){
        if(a==null){
            return a= new A();  //  ealier I did return ==> return new A(); that is worng be careful
        }else{
            return a;
        }
    }



    public static void main(String[] args) {
        A a1= A.getRef();
        A a2= A.getRef();
        A a3= A.getRef();
        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);

    }
}
