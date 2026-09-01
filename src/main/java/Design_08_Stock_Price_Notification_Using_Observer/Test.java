package Design_08_Stock_Price_Notification_Using_Observer;



//Every observer must implement this interface:

import java.util.ArrayList;
import java.util.List;


interface StockObserver{
    void update(String stockSymbol, double price);
}

class EmailAlertObserver implements StockObserver{

    private String email;

    public EmailAlertObserver(String email){
        this.email =email;
    }

    @Override
    public void update(String stockSymbol, double price) {
        System.out.println("Email to " + email + ": " +
                stockSymbol + " is now Rs. " + price);
        // Send actual email via SMTP
    }
}


class SmsAlertObserver implements StockObserver{

    private String phoneNumber;

    public SmsAlertObserver(String phoneNumber){
        this.phoneNumber=phoneNumber;
    }

    @Override
    public void update(String stockSymbol, double price) {
        System.out.println("SMS to " + phoneNumber + ": " +
                stockSymbol + " price: Rs. " + price);
        // Send actual SMS via Twilio/AWS SNS
    }
}

class MobileAppObserver implements StockObserver{


    private String userId;

    public MobileAppObserver(String userId) {
        this.userId = userId;
    }

    @Override
    public void update(String stockSymbol, double price) {
        System.out.println("Push notification to user " + userId +
                ": " + stockSymbol + " updated to Rs. " + price);
        // Send push notification via Firebase
    }
}


//The subject maintains a list of observers and notifies them:

class Stock{
    private String symbol;
    private double price;

    private List<StockObserver> observers = new ArrayList<>();

    public Stock(String symbol, double initialPrice) {
        this.symbol = symbol;
        this.price = initialPrice;
    }

    // Subscribe an observer
    public void subscribe(StockObserver observer) {
        observers.add(observer);
        System.out.println("Observer subscribed. Total: " + observers.size());
    }

    // Unsubscribe an observer
    public void unsubscribe(StockObserver observer) {
        observers.remove(observer);
        System.out.println("Observer unsubscribed. Total: " + observers.size());
    }

    // Notify all observers
    private void notifyObservers() {
        for (StockObserver observer : observers) {
            observer.update(symbol, price);
        }
    }

    // When price changes, notify everyone
    public void setPrice(double newPrice) {
        System.out.println("\n" + symbol + " price changing: " +
                price + " -> " + newPrice);
        this.price = newPrice;
        notifyObservers();  // Automatic notification!
    }

    public double getPrice() {
        return price;
    }

}

public class Test {

    public static void main(String[] args) {

        // Create the subject (stock)
        Stock reliance = new Stock("RELIANCE", 2500.00);

        // Create observers
        StockObserver emailAlert = new EmailAlertObserver("user@email.com");
        StockObserver smsAlert = new SmsAlertObserver("+91-9876543210");
        StockObserver appAlert = new MobileAppObserver("user-123");

        // Subscribe observers
        reliance.subscribe(emailAlert);
        reliance.subscribe(smsAlert);
        reliance.subscribe(appAlert);

        // Price changes - ALL observers notified automatically!
        reliance.setPrice(2550.00);

        // User disables SMS alerts
        reliance.unsubscribe(smsAlert);

        // Next price change - only email and app notified
        reliance.setPrice(2600.00);

    }
}
