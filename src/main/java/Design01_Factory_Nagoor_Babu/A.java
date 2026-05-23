package Design01_Factory_Nagoor_Babu;


/*Factory Method:
Factory Method is a method,it can be used to return the same class Object where we have declared that method.
Factory Method is an idea provided by a design pattern called as "Factory Method Design Pattern".
NOTE:Design pattern is a System,it will provide problem definition and its solution inorder to solve design problems.*/
public class A {

    private A(){

    }
    public static A getRef(){
        A a = new A();
        return a;
    }

    public void m1(){
        System.out.println("m1() method");
    }

    public static void main(String[] args) {
          A a= A.getRef();
          a.m1();


    }
}


/*
There are two types of Factory Methods
1.Static Factory Method
2.Instance Factory Method
Static Factory Method:
Static Factory Method is a static method returns the same class object.
EX:
Class c=Class.forName(--);
NumberFormat nf=NumberFormat.getInstance(-);
DateFormat df=DateForamt.getInstance(--);
ResourceBundle rb=ResourceBundle.getBundle(--);
Instance Factory Method:
If any non-static method returns the same class object then that method is called as "Instance Factory Method".
EX: Allmost all the String class methods are Instance Factory methods.
String str=new String("DurgaSoftware Solutions");
String str1=str.concat(" Hyderabad");
String str2=str.trim();
String str3=str.toUpperCase();
String str4=str.substring(5,14);*/
