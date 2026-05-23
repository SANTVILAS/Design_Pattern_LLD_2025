package design01_Notification;

public class Main {
    public static void main(String[] args) {

        String userPreference = "SMS"; // comes from DB / config / request

        // Client doesn't know WHICH class is created
        Notification notification = NotificationFactory.create(userPreference);
        notification.send("Your OTP is 4521");

        // Output: 📱 Sending SMS: Your OTP is 4521
    }
}