package design01_Notification;

// Push
public class PushNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("🔔 Sending PUSH: " + message);
    }

    @Override
    public String getType() { return "PUSH"; }
}