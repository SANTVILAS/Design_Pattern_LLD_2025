package Design07_Equifax_Payment_Strategy;


interface PaymentStrategy{
    boolean pay(int amount);
    String getPaymentMethod();
}

class CreditCardPayment implements PaymentStrategy{


    @Override
    public boolean pay(int amount) {
        return true;
    }

    public String getPaymentMethod(){

        System.out.println("Credit Card Payment");
        return "Credit Card";
    }
}


class UpiStrategy implements PaymentStrategy{


    @Override
    public boolean pay(int amount) {
        return true;
    }

    public String getPaymentMethod(){

        System.out.println("UPI Payment");
        return "UPI";
    }
}


class NetBanking implements PaymentStrategy{

    @Override
    public boolean pay(int amount) {
        return true;
    }

    public String getPaymentMethod(){

        System.out.println("Net Banking Payment");
        return "Net Banking";
    }
}

class PaymentContext{

    private PaymentStrategy strategy;
    //  // Strategy can be set via constructor
    public PaymentContext(PaymentStrategy strategy){
        this.strategy =strategy;
    }

    //this is very imp line
    // Strategy can be set or changed at runtime
    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean executePayment(int amount){
        if(strategy==null){
            System.out.println("No payment strategy selected");
            return false;
        }
        System.out.println("Using "+strategy.getPaymentMethod());

        return strategy.pay(amount);
    }
}

public class Test {

    public static void main(String[] args) {

        PaymentContext context = new PaymentContext(new CreditCardPayment());
        context.executePayment(1000);

        // Change payment method at runtime
        context.setStrategy(new UpiStrategy());
        context.executePayment(2000);

        //// Change payment method at runtime

        context.setStrategy(new NetBanking());
        context.executePayment(3000);
    }
}
