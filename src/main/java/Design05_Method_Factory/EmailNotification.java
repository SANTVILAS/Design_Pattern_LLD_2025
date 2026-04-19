package Design05_Method_Factory;

public class EmailNotification implements Notification{

    @Override
    public void notifyUser() {
        System.out.println("Sending an Email Notification");
    }
}
