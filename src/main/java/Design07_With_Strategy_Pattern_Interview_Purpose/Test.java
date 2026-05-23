package Design07_With_Strategy_Pattern_Interview_Purpose;


interface PaymentStrategy {
    void pay(int amount);
}

class CreditCardPayment
        implements PaymentStrategy {

    @Override
    public void pay(int amount) {

        System.out.println(
                "Paid using Credit Card: " + amount
        );
    }
}

class PaypalPayment
        implements PaymentStrategy {

    @Override
    public void pay(int amount) {

        System.out.println(
                "Paid using PayPal: " + amount
        );
    }
}


class UpiPayment
        implements PaymentStrategy {

    @Override
    public void pay(int amount) {

        System.out.println(
                "Paid using UPI: " + amount
        );
    }
}


//here I will create context class

class ShoppingCart {

    private PaymentStrategy strategy;

    public ShoppingCart(PaymentStrategy strategy) {
        this.strategy = strategy;

    }

    public void checkout(int amount) {
        strategy.pay(amount);

    }

}


public class Test {
    public static void main(String[] args) {

        // Credit Card Payment
        PaymentStrategy cc =
                new CreditCardPayment();

        ShoppingCart cart1 =
                new ShoppingCart(cc);

        cart1.checkout(1000);

        // UPI Payment
        PaymentStrategy upi =
                new UpiPayment();

        ShoppingCart cart2 =
                new ShoppingCart(upi);

        cart2.checkout(2000);

        // PayPal Payment
        PaymentStrategy paypal =
                new PaypalPayment();

        ShoppingCart cart3 =
                new ShoppingCart(paypal);

        cart3.checkout(3000);
    }
}
