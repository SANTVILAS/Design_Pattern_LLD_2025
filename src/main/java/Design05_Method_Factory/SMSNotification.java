package Design05_Method_Factory;

public class SMSNotification implements Notification{


    @Override
    public void notifyUser() {
        System.out.println("Sending an SMS Notification");
    }
}
