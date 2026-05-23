package design01_Notification;
// Email
public class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("📧 Sending EMAIL: " + message);
    }

    @Override
    public String getType() { return "EMAIL"; }
}




