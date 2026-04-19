package Design05_Method_Factory;

public class Main {

    public static void main(String[] args) {


        // Create Email Notification

        NotificationFactory factory = new EmailNotificationFactory();
        Notification email=factory.createNotification();
        email.notifyUser();

       NotificationFactory factory2= new SMSNotificationFactory();
        Notification sms = factory2.createNotification();
        sms.notify();

    }
}
