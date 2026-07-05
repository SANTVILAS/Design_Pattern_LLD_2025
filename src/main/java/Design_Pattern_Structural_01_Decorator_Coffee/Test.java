package Design_Pattern_Structural_01_Decorator_Coffee;




//Step 1: Define Component Interface
// Common interface for both coffee and decorators

interface Coffee {
    double getCost();
    String getDescription();
}


//Step 2: Create Concrete Component (Base Implementation)
//The concrete component provides the basic functionality without any decorations:

// Basic coffee implementation - the core object we'll decorate
class SimpleCoffee implements Coffee {
    @Override
    public double getCost() {
        return 2.00; // Base coffee price
    }

    @Override
    public String getDescription() {
        return "Simple coffee"; // Base description
    }
}

// You can have multiple concrete components
class Espresso implements Coffee {
    @Override
    public double getCost() {
        return 1.50;
    }

    @Override
    public String getDescription() {
        return "Espresso";
    }
}

class Decaf implements Coffee {
    @Override
    public double getCost() {
        return 1.75;
    }

    @Override
    public String getDescription() {
        return "Decaf coffee";
    }
}


//Step 3: Create Base Decorator Class
//The base decorator implements the component interface and maintains a reference to a component:

// Abstract base decorator - all concrete decorators extend this
abstract class CoffeeDecorator implements Coffee {
    protected Coffee decoratedCoffee; // Reference to wrapped component

    // Constructor requires a component to wrap
    public CoffeeDecorator(Coffee coffee) {
        if (coffee == null) {
            throw new IllegalArgumentException("Coffee cannot be null");
        }
        this.decoratedCoffee = coffee;
    }

    // Default behavior: delegate to wrapped component
    @Override
    public double getCost() {
        return decoratedCoffee.getCost();
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription();
    }

    // Helper method to get the wrapped component (optional)
    protected Coffee getDecoratedCoffee() {
        return decoratedCoffee;
    }
}


//Step 4: Implement Concrete Decorators
//Each concrete decorator adds specific functionality while maintaining the interface:

// Milk decorator - adds milk functionality
class MilkDecorator extends CoffeeDecorator {
    private static final double MILK_COST = 0.50;

    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + MILK_COST; // Add milk cost to existing cost
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", milk"; // Append to existing description
    }

    // Decorator-specific method (optional)
    public String getMilkType() {
        return "Whole milk";
    }
}

// Sugar decorator - adds sugar functionality
class SugarDecorator extends CoffeeDecorator {
    private static final double SUGAR_COST = 0.25;
    private int packets;

    public SugarDecorator(Coffee coffee) {
        this(coffee, 1); // Default to 1 packet
    }

    public SugarDecorator(Coffee coffee, int packets) {
        super(coffee);
        this.packets = Math.max(1, packets); // At least 1 packet
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + (SUGAR_COST * packets);
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", " + packets + " sugar packet(s)";
    }

    public int getSugarPackets() {
        return packets;
    }
}

// Whipped cream decorator - adds whipped cream functionality
class WhipDecorator extends CoffeeDecorator {
    private static final double WHIP_COST = 0.75;

    public WhipDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + WHIP_COST;
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", whipped cream";
    }

    public boolean hasExtraWhip() {
        return true; // This decorator always adds whip
    }
}

// Size decorator - demonstrates modifying behavior differently
class SizeDecorator extends CoffeeDecorator {
    public enum Size {
        SMALL(0.0, "Small"),
        MEDIUM(0.5, "Medium"),
        LARGE(1.0, "Large"),
        EXTRA_LARGE(1.5, "Extra Large");

        private final double multiplier;
        private final String displayName;

        Size(double multiplier, String displayName) {
            this.multiplier = multiplier;
            this.displayName = displayName;
        }

        public double getMultiplier() { return multiplier; }
        public String getDisplayName() { return displayName; }
    }

    private Size size;

    public SizeDecorator(Coffee coffee, Size size) {
        super(coffee);
        this.size = size;
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + size.getMultiplier();
    }

    @Override
    public String getDescription() {
        return size.getDisplayName() + " " + decoratedCoffee.getDescription();
    }

    public Size getSize() {
        return size;
    }
}




public class Test {


}
