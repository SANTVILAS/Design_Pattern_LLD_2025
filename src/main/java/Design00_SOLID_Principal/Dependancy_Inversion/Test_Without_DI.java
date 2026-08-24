package Design00_SOLID_Principal.Dependancy_Inversion;


//User and Order


class OnlineOrder{

    public void placeOrder(){
        System.out.println("Online Order Placed...");
    }
}

class OfflineOrder{

    public void placeOrder(){
        System.out.println("Offline Order Placed...");
    }
}

class User{

    private OnlineOrder order =new OnlineOrder();

    public void buyProduct(){

        order.placeOrder();
    }
}


/*Suppose tomorrow the requirement changes.

Instead of online order

User
   |
           ▼
OfflineOrder*/

//you must change user class
/*class User{

    private OnlineOrder order =new OnlineOrder();

    public void buyProduct(){

        order.placeOrder();
    }
}*/


/*
Modify User.

Every new order type requires changing User.

        This violates

Open/Closed Principle
and
Dependency Inversion Principle
*/

/*Real Life Problem

Suppose your application supports

OnlineOrder

        OfflineOrder

PhoneOrder

        StorePickupOrder

ExpressOrder

Your User class becomes

if(type.equals("ONLINE")) {
        new OnlineOrder();
}
        else if(type.equals("OFFLINE")) {
        new OfflineOrder();
}
        else if(type.equals("PHONE")) {
        new PhoneOrder();
}

Every new order type

↓

Modify User

↓

Retest User

↓

Redeploy

Very bad design.

        Why?

Because User knows every concrete implementation.

User

↓

OnlineOrder
        OfflineOrder
PhoneOrder
        ExpressOrder

The high-level business logic is tightly coupled with implementation classes.*/

public class Test_Without_DI {




}
