/*
package Questions.Design01_Parking_Lot_HungryCoder;

*/
/*Functional Requirements

Park a vehicle and issue a ticket
Unpark a vehicle and calculate fee
Support multiple vehicle types
Support multiple parking spot sizes
Track available spots per floor
Handle multiple entry/exit points
Calculate parking fee based on duration


Non-Functional Requirements


Handle concurrent parking requests
Efficient spot allocation (O(1) or O(log n))
Scalable to multiple floors
Thread-safe operations
Extensible for new vehicle types*//*



//Only one parking lot instance should exist in the system.

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

enum VehicleType {
    BIKE, CAR, TRUCK
}

enum SpotType {
    COMPACT,    // For bikes
    REGULAR,    // For cars
    LARGE       // For trucks
}

enum TicketStatus {
    ACTIVE, PAID, LOST
}

abstract class Vehicle {
    private String licensePlate;
    private VehicleType type;

    public Vehicle(String licensePlate, VehicleType type) {
        this.licensePlate = licensePlate;
        this.type = type;
    }

    public String getLicensePlate() { return licensePlate; }
    public VehicleType getType() { return type; }
}

class Car extends Vehicle {
    public Car(String licensePlate) {
        super(licensePlate, VehicleType.CAR);
    }
}

class Bike extends Vehicle {
    public Bike(String licensePlate) {
        super(licensePlate, VehicleType.BIKE);
    }
}

class Truck extends Vehicle {
    public Truck(String licensePlate) {
        super(licensePlate, VehicleType.TRUCK);
    }
}


public class Ticket {
    private String ticketId;
    private Vehicle vehicle;
    private ParkingSpot spot;
    private LocalDateTime entryTime;
    private TicketStatus status;

    public Ticket(Vehicle vehicle, ParkingSpot spot) {
        this.ticketId = generateTicketId();
        this.vehicle = vehicle;
        this.spot = spot;
        this.entryTime = LocalDateTime.now();
        this.status = TicketStatus.ACTIVE;
    }

    private String generateTicketId() {
        return "TKT-" + System.currentTimeMillis();
    }

    public long getParkedHours() {
        return ChronoUnit.HOURS.between(entryTime, LocalDateTime.now()) + 1;
    }

    // Getters and setters
    public String getTicketId() { return ticketId; }
    public Vehicle getVehicle() { return vehicle; }
    public ParkingSpot getSpot() { return spot; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public void setStatus(TicketStatus status) { this.status = status; }
}

class Payment {
    private String paymentId;
    private Ticket ticket;
    private double amount;
    private LocalDateTime paymentTime;

    public Payment(Ticket ticket, double amount) {
        this.paymentId = "PAY-" + System.currentTimeMillis();
        this.ticket = ticket;
        this.amount = amount;
        this.paymentTime = LocalDateTime.now();
    }

    public double getAmount() { return amount; }
    public String getPaymentId() { return paymentId; }
}




*/
/*ParkingLot Singleton
- floors: List<ParkingFloor>
- entryGates: List<Gate>
+ parkVehicle(v): Ticket
+ unparkVehicle(t): Payment*//*


class ParkingLot{

    public static ParkingLot instance;
    private List<ParkingFloor> floors;


    private ParkingLot(){
       this.floors = new ArrayList<>();
    }

    public static synchronized ParkingLot getInstance(){

        if(instance == null){
            instance = new ParkingLot();
        }
        return instance;
    }

}

// Factory design Pattern
// Create vehicle objects without exposing creation logic.


class VehicleFactory {
    public static Vehicle createVehicle(VehicleType type, String licensePlate) {
        switch (type) {
            case CAR:
                return new Car(licensePlate);
            case BIKE:
                return new Bike(licensePlate);
            case TRUCK:
                return new Truck(licensePlate);
            default:
                throw new IllegalArgumentException("Unknown vehicle type");
        }
    }
}


//Different pricing algorithms can be swapped at runtime.
// Strategy Pattern - PricingStrategy




interface PricingStrategy {
    double calculateFee(Ticket ticket);
}


class FlatRatePricing implements PricingStrategy {
    private double flatRate = 100.0;

    @Override
    public double calculateFee(Ticket ticket) {
        return flatRate;
    }
}

class ParkingSpot {
    private String spotId;
    private SpotType spotType;
    private Vehicle currentVehicle;
    private boolean isAvailable;

    public ParkingSpot(String spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
        this.isAvailable = true;
    }

    public synchronized boolean park(Vehicle vehicle) {
        if (!isAvailable || !canFitVehicle(vehicle.getType())) {
            return false;
        }
        this.currentVehicle = vehicle;
        this.isAvailable = false;
        return true;
    }

    public synchronized Vehicle unpark() {
        Vehicle vehicle = this.currentVehicle;
        this.currentVehicle = null;
        this.isAvailable = true;
        return vehicle;
    }

    public boolean canFitVehicle(VehicleType vehicleType) {
        switch (vehicleType) {
            case BIKE:
                return spotType == SpotType.COMPACT ||
                        spotType == SpotType.REGULAR ||
                        spotType == SpotType.LARGE;
            case CAR:
                return spotType == SpotType.REGULAR ||
                        spotType == SpotType.LARGE;
            case TRUCK:
                return spotType == SpotType.LARGE;
            default:
                return false;
        }
    }

    // Getters
    public boolean isAvailable() { return isAvailable; }
    public String getSpotId() { return spotId; }
    public SpotType getSpotType() { return spotType; }
}


class ParkingFloor {
    private int floorNumber;
    private List<ParkingSpot> spots;

    public ParkingFloor(int floorNumber, int compactSpots,
                        int regularSpots, int largeSpots) {
        this.floorNumber = floorNumber;
        this.spots = new ArrayList<>();
        initializeSpots(compactSpots, regularSpots, largeSpots);
    }

    private void initializeSpots(int compact, int regular, int large) {
        int spotNum = 1;
        for (int i = 0; i < compact; i++) {
            spots.add(new ParkingSpot(floorNumber + "-C" + spotNum++, SpotType.COMPACT));
        }
        spotNum = 1;
        for (int i = 0; i < regular; i++) {
            spots.add(new ParkingSpot(floorNumber + "-R" + spotNum++, SpotType.REGULAR));
        }
        spotNum = 1;
        for (int i = 0; i < large; i++) {
            spots.add(new ParkingSpot(floorNumber + "-L" + spotNum++, SpotType.LARGE));
        }
    }

    public ParkingSpot findAvailableSpot(VehicleType vehicleType) {
        for (ParkingSpot spot : spots) {
            if (spot.isAvailable() && spot.canFitVehicle(vehicleType)) {
                return spot;
            }
        }
        return null;
    }

    public int getAvailableSpotCount(SpotType spotType) {
        return (int) spots.stream()
                .filter(s -> s.isAvailable() && s.getSpotType() == spotType)
                .count();
    }
}

class ParkingLot {
    private static ParkingLot instance;
    private String name;
    private List<ParkingFloor> floors;
    private PricingStrategy pricingStrategy;
    private Map<String, Ticket> activeTickets;

    private ParkingLot(String name) {
        this.name = name;
        this.floors = new ArrayList<>();
        this.activeTickets = new ConcurrentHashMap<>();
        this.pricingStrategy = new HourlyPricing();
    }

    public static synchronized ParkingLot getInstance(String name) {
        if (instance == null) {
            instance = new ParkingLot(name);
        }
        return instance;
    }

    public void addFloor(ParkingFloor floor) {
        floors.add(floor);
    }

    public void setPricingStrategy(PricingStrategy strategy) {
        this.pricingStrategy = strategy;
    }

    public synchronized Ticket parkVehicle(Vehicle vehicle) {
        // Find available spot across all floors
        ParkingSpot spot = findAvailableSpot(vehicle.getType());

        if (spot == null) {
            throw new ParkingFullException("No available spot for " + vehicle.getType());
        }

        // Park the vehicle
        spot.park(vehicle);

        // Generate ticket
        Ticket ticket = new Ticket(vehicle, spot);
        activeTickets.put(ticket.getTicketId(), ticket);

        return ticket;
    }

    public Payment unparkVehicle(String ticketId) {
        Ticket ticket = activeTickets.get(ticketId);

        if (ticket == null) {
            throw new InvalidTicketException("Ticket not found: " + ticketId);
        }

        // Calculate fee
        double fee = pricingStrategy.calculateFee(ticket);

        // Unpark vehicle
        ticket.getSpot().unpark();
        ticket.setStatus(TicketStatus.PAID);
        activeTickets.remove(ticketId);

        return new Payment(ticket, fee);
    }

    private ParkingSpot findAvailableSpot(VehicleType vehicleType) {
        for (ParkingFloor floor : floors) {
            ParkingSpot spot = floor.findAvailableSpot(vehicleType);
            if (spot != null) {
                return spot;
            }
        }
        return null;
    }

    public int getTotalAvailableSpots() {
        int count = 0;
        for (ParkingFloor floor : floors) {
            count += floor.getAvailableSpotCount(SpotType.COMPACT);
            count += floor.getAvailableSpotCount(SpotType.REGULAR);
            count += floor.getAvailableSpotCount(SpotType.LARGE);
        }
        return count;
    }
}*/
