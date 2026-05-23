package design01_Notification;

// SMS
public class SMSNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("📱 Sending SMS: " + message);
    }

    @Override
    public String getType() { return "SMS"; }
}