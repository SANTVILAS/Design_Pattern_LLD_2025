package Design_08_Observer_Order_Management_System;


//https://www.geeksforgeeks.org/system-design/observer-pattern-set-1-introduction/


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/*
 Standalone Observer pattern example for an Order Management System.

  - OrderEventPublisher: Subject/Publisher that maintains registered observers
    and notifies them when an order is created.
  - OrderObserver: Observer interface implemented by concrete observers
    (Email, SMS, Inventory, Audit).
  - OrderService: High-level service that creates an order and delegates
    notification to the publisher.

  This file is written as a single, runnable example (no Spring). It is easy
  to extract each class into separate files if you prefer one top-level
  public class per file.
*/

// Simple Order model
class Order {
    private final String orderId;

    public Order(String orderId) {
        this.orderId = Objects.requireNonNull(orderId, "orderId");
    }

    public String getOrderId() {
        return orderId;
    }

    @Override
    public String toString() {
        return "Order{" + "orderId='" + orderId + '\'' + '}';
    }
}

// Observer interface
interface OrderObserver {
    void update(Order order);
}

// Concrete observers
class EmailObserver implements OrderObserver {
    @Override
    public void update(Order order) {
        System.out.println("[EmailObserver] Email sent for order: " + order.getOrderId());
    }
}

class SmsObserver implements OrderObserver {
    @Override
    public void update(Order order) {
        System.out.println("[SmsObserver] SMS sent for order: " + order.getOrderId());
    }
}

class InventoryObserver implements OrderObserver {
    @Override
    public void update(Order order) {
        System.out.println("[InventoryObserver] Inventory updated for order: " + order.getOrderId());
    }
}

class AuditObserver implements OrderObserver {
    @Override
    public void update(Order order) {
        System.out.println("[AuditObserver] Audit log created for order: " + order.getOrderId());
    }
}

// Subject / Publisher
class OrderEventPublisher {
    private final List<OrderObserver> observers = new ArrayList<>();

    // Register an observer
    public void registerObserver(OrderObserver observer) {
        observers.add(observer);
    }

    // Remove an observer
    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    // Notify all observers about the new order
    public void notifyObservers(Order order) {
        // iterate over a copy to allow observers to unregister during notification
        new ArrayList<>(observers).forEach(observer -> observer.update(order));
    }
}

// OrderService uses the publisher to notify observers after creating an order
class OrderService {
    private final OrderEventPublisher publisher;

    public OrderService(OrderEventPublisher publisher) {
        this.publisher = publisher;
    }

    public void createOrder(Order order) {
        // Persisting order is simulated by a print statement
        System.out.println("[OrderService] Order saved: " + order.getOrderId());

        // Notify observers about the new order
        publisher.notifyObservers(order);
    }
}

// Simple test / demo harness
class TestHarness {
    public static void runDemo() {
        OrderEventPublisher publisher = new OrderEventPublisher();

        // Create observers
        EmailObserver emailObserver = new EmailObserver();
        SmsObserver smsObserver = new SmsObserver();
        InventoryObserver inventoryObserver = new InventoryObserver();
        AuditObserver auditObserver = new AuditObserver();

        // Register observers with the publisher
        publisher.registerObserver(emailObserver);
        publisher.registerObserver(smsObserver);
        publisher.registerObserver(inventoryObserver);
        publisher.registerObserver(auditObserver);

        // Create OrderService
        OrderService orderService = new OrderService(publisher);

        // Create and persist an order
        Order order1 = new Order("ORD-1001");
        orderService.createOrder(order1);

        System.out.println();

        // Demonstrate removing an observer (e.g., SMS temporarily disabled)
        System.out.println("[Main] Removing SmsObserver and creating another order...");
        publisher.removeObserver(smsObserver);

        Order order2 = new Order("ORD-1002");
        orderService.createOrder(order2);
    }
}

// Main entry point kept as a separate public class for easy execution
public class Test {
    public static void main(String[] args) {
        System.out.println("Starting Order Observer demo\n");
        TestHarness.runDemo();
        System.out.println("\nDemo finished");
    }
}


     /*   Observer Pattern Mapping to Kafka
        Observer Pattern	Kafka
Subject (Publisher)	Kafka Producer
        Observer	Kafka Consumer
        Notification	Kafka Message/Event
        Subscribe	Consumer subscribes to Topic
notifyObservers()	Producer publishes event
        Observers List	Consumer Group*/


/*
@Service
public class OrderService {

    @Autowired
    private KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

    public void createOrder(Order order) {

        // Save Order

        OrderCreatedEvent event =
                new OrderCreatedEvent(order.getId(),
                        order.getCustomerEmail());

        kafkaTemplate.send("order-created-topic", event);

        System.out.println("Order Event Published");
    }
}



        Here:

        kafkaTemplate.send(...)

        acts like:

        notifyObservers()
        Step 2: Email Consumer (Observer 1)
        @Component
        public class EmailNotificationConsumer {

            @KafkaListener(
                    topics = "order-created-topic",
                    groupId = "email-group")
            public void consume(OrderCreatedEvent event) {

                System.out.println(
                        "Sending Email for Order : "
                                + event.getOrderId());
            }
        }
        Step 3: SMS Consumer (Observer 2)
        @Component
        public class SmsNotificationConsumer {

            @KafkaListener(
                    topics = "order-created-topic",
                    groupId = "sms-group")
            public void consume(OrderCreatedEvent event) {

                System.out.println(
                        "Sending SMS for Order : "
                                + event.getOrderId());
            }
        }
        Step 4: Audit Consumer (Observer 3)
        @Component
        public class AuditConsumer {

            @KafkaListener(
                    topics = "order-created-topic",
                    groupId = "audit-group")
            public void consume(OrderCreatedEvent event) {

                System.out.println(
                        "Audit Logged : "
                                + event.getOrderId());
            }
        }
        Flow
        Order Created
                       |
        v
        Kafka Producer
                       |
        v
        order-created-topic
                       |
                               --------------------------------
                               |              |              |
        v              v              v
        Email Consumer   SMS Consumer   Audit Consumer*/
