package Design00_SOLID_Principal.Dependancy_Inversion;

interface OrderInterface {

    void placeOrder();
}


class OnlineOrder1 implements OrderInterface {

    @Override
    public void placeOrder() {
        System.out.println("Online Order...");
    }

}

class OnlineOrder2 implements OrderInterface {

    @Override
    public void placeOrder() {
        System.out.println("Offline Order...");
    }

}


class UserO{

    private OrderInterface order;

    public UserO(OrderInterface order){
        this.order =order;
    }



    public void buyProduct(){
        order.placeOrder();
    }

}

/*Notice

User does NOT know

OnlineOrder

        OfflineOrder

It only knows

        Order*/

public class Test_With_DI {
    public static void main(String[] args) {

        OrderInterface order = new OnlineOrder1();
        UserO user = new UserO(order);

        user.buyProduct();
    }

///*
//    Dependency Graph
//    Before DIP
//    User
//            |
//                    |
//                    ▼
//    OnlineOrder
//
//    High-Level Module depends on Low-Level Module.
//
//    After DIP
//    User
//               |
//                       ▼
//    Order
//            ▲   ▲
//                    |   |
//    OnlineOrder   OfflineOrder
//
//    Now both depend on the interface.
//
//    Why Constructor Injection Helps
//
//    Instead of
//
//    private OnlineOrder order = new OnlineOrder();
//
//    We write
//
//    private Order order;
//
//    public User(Order order) {
//        this.order = order;
//    }
//
//    Now User doesn't create objects.
//
//    Someone else supplies the object.
//
//    This is called
//
//    Dependency Injection.
//
//    Spring does this automatically.
//
//    @Service
//    public class User {
//
//        private final Order order;
//
//        public User(Order order) {
//            this.order = order;
//        }
//    }
//
//    Spring decides whether to inject
//
//            OnlineOrder
//
//    or
//
//            OfflineOrder
//
//    using annotations like @Primary, @Qualifier, or configuration.*/

}
