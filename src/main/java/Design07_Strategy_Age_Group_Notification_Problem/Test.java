package Design07_Strategy_Age_Group_Notification_Problem;

/*Age < 18      -> WhatsApp Notification
Age 18 - 59   -> Email Notification
Age >= 60     -> SMS Notification*/


/*"The strategy implementation requires user-specific information to send" +
        " notifications. For example, Email strategy needs the email address, " +
        "SMS strategy needs the phone number, and future strategies may need" +
        " additional user attributes. Passing the User object " +
        "keeps the strategy flexible and avoids passing multiple parameters" +
        " separately."*/


/*
Strategy Pattern defines multiple notification algorithms (WhatsApp, Email, SMS).
Factory Pattern is used to encapsulate the strategy selection and object creation
logic based on the user's age. This keeps the client code clean, reduces coupling,
and makes it easy to add new notification strategies in the future without modifying
the client code.
*/


/*What Factory does

Factory hides the object creation logic.

NotificationStrategy strategy =
        factory.getStrategy(user.getAge());

Now the client doesn't know:

        new WhatsappNotificationStrategy()
new EmailNotificationStrategy()
new SmsNotificationStrategy()

The client simply asks:

        "Give me the correct notification strategy."

The factory decides.

Flow in your code
User
  |
v
        NotificationStrategyFactory
  |
          |-- age < 18      --> WhatsappNotificationStrategy
  |
          |-- age 18-59     --> EmailNotificationStrategy
  |
          |-- age >= 60     --> SmsNotificationStrategy
  |
v
        NotificationService
  |
v
sendNotification()*/

class User {

    private String name;
    private int age;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}


// Step 2: Strategy Interface

interface NotificationStrategy {

    void sendNotification(User user,
                          String message);
}



//Step 3: Concrete Strategies




class WhatsappNotificationStrategy
        implements NotificationStrategy {

    @Override
    public void sendNotification(User user,
                                 String message) {

        System.out.println(
                "Sending WhatsApp to "
                        + user.getName()
                        + " : "
                        + message);
    }
}


class EmailNotificationStrategy
        implements NotificationStrategy {

    @Override
    public void sendNotification(User user,
                                 String message) {

        System.out.println(
                "Sending Email to "
                        + user.getName()
                        + " : "
                        + message);
    }
}


class SmsNotificationStrategy
        implements NotificationStrategy {

    @Override
    public void sendNotification(User user,
                                 String message) {

        System.out.println(
                "Sending SMS to "
                        + user.getName()
                        + " : "
                        + message);
    }
}


//step -4

class NotificationStrategyFactory {

    public NotificationStrategy getStrategy(int age) {

        if (age < 18) {
            return new WhatsappNotificationStrategy();
        }

        if (age >= 18 && age < 60) {
            return new EmailNotificationStrategy();
        }

        return new SmsNotificationStrategy();
    }
}

//Step 5: Notification Service (Context Class)

class NotificationService {

    private NotificationStrategy strategy;

    public NotificationService(
            NotificationStrategy strategy) {

        this.strategy = strategy;
    }

    // Allow changing the strategy at runtime if needed
    public void setStrategy(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    public void send(User user,
                     String message) {

        strategy.sendNotification(user, message);
    }
}


 // help me to create a test class to test the above code

public class Test {
    public static void main(String[] args) {
        // This main method demonstrates how the Strategy + Factory work together.
        // For each user we:
        //  1) ask the factory for the correct NotificationStrategy based on age
        //  2) create a NotificationService with that strategy
        //  3) send a message
        // We also show boundary cases (age == 18, age == 60) and an invalid/edge age.

        // Create users of different age groups (including boundary cases)
        User user1 = new User("Alice (15)", 15);   // < 18 -> WhatsApp
        User user2 = new User("Bob (30)", 30);     // 18-59 -> Email
        User user3 = new User("Charlie (65)", 65); // >= 60 -> SMS
        User user4 = new User("Denise (18)", 18);  // boundary: 18 -> Email
        User user5 = new User("Eve (60)", 60);     // boundary: 60 -> SMS
        User user6 = new User("Fay (-1)", -1);     // edge/invalid age -> handled as < 18 (WhatsApp)

        // Create factory
        NotificationStrategyFactory factory = new NotificationStrategyFactory();

        // Test User 1 (Age < 18) - Should use WhatsApp
        System.out.println("--- Testing User 1 (Age < 18) ---");
        NotificationStrategy strategy1 = factory.getStrategy(user1.getAge());
        NotificationService service1 = new NotificationService(strategy1);
        service1.send(user1, "Hello Alice! This is a WhatsApp notification.");

        System.out.println();

        // Test User 2 (Age 18-59) - Should use Email
        System.out.println("--- Testing User 2 (Age 18-59) ---");
        NotificationStrategy strategy2 = factory.getStrategy(user2.getAge());
        NotificationService service2 = new NotificationService(strategy2);
        service2.send(user2, "Hello Bob! This is an Email notification.");

        System.out.println();

        // Test User 3 (Age >= 60) - Should use SMS
        System.out.println("--- Testing User 3 (Age >= 60) ---");
        NotificationStrategy strategy3 = factory.getStrategy(user3.getAge());
        NotificationService service3 = new NotificationService(strategy3);
        service3.send(user3, "Hello Charlie! This is an SMS notification.");

        System.out.println();

        // Boundary case: age == 18 -> Email
        System.out.println("--- Testing Boundary: Age == 18 ---");
        NotificationStrategy strat4 = factory.getStrategy(user4.getAge());
        NotificationService service4 = new NotificationService(strat4);
        service4.send(user4, "Hello Denise! Age 18 should receive Email.");

        System.out.println();

        // Boundary case: age == 60 -> SMS
        System.out.println("--- Testing Boundary: Age == 60 ---");
        NotificationStrategy strat5 = factory.getStrategy(user5.getAge());
        NotificationService service5 = new NotificationService(strat5);
        service5.send(user5, "Hello Eve! Age 60 should receive SMS.");

        System.out.println();

        // Edge case: negative age -> treated like < 18 by current factory logic
        System.out.println("--- Testing Edge Case: Negative Age ---");
        NotificationStrategy strat6 = factory.getStrategy(user6.getAge());
        NotificationService service6 = new NotificationService(strat6);
        service6.send(user6, "Hello Fay! Negative age treated as child (WhatsApp).");

        System.out.println();

        // Demonstrate changing strategy at runtime: start with Email for Bob, then switch to SMS
        System.out.println("--- Demonstrate runtime strategy change ---");
        NotificationService dynamicService = new NotificationService(factory.getStrategy(user2.getAge()));
        dynamicService.send(user2, "Initial send using strategy chosen by factory.");
        // Change strategy explicitly to SMS and send again
        dynamicService.setStrategy(new SmsNotificationStrategy());
        dynamicService.send(user2, "After changing strategy at runtime to SMS.");
    }

}
