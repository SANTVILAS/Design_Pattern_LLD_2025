package Design05_Method_Factory;

public class EmailNotificationFactory extends NotificationFactory  {


    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}


class SMSNotificationFactory extends NotificationFactory {
    public Notification createNotification() {
        return new SMSNotification();
    }
}