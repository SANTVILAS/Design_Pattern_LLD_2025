package Design11_Behavioural_Decorator;


interface Coffee{
    String getDescription();
    int getCost();
}


// That is base class
class SimpleCoffee implements Coffee{


    @Override
    public String getDescription() {
        return "Simple Coffee";
    }

    @Override
    public int getCost() {
        return 50;
    }


}



abstract class CoffeeDecorator implements Coffee{

    protected  Coffee coffee;

    public CoffeeDecorator(Coffee coffee){
        this.coffee =coffee;
    }

}

//that is decorator class

class MilkDecorator extends CoffeeDecorator {

    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Milk";
    }

    @Override
    public int getCost() {
        return coffee.getCost() + 20;
    }
}


class SugarDecorator extends CoffeeDecorator {

    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Sugar";
    }

    @Override
    public int getCost() {
        return coffee.getCost() + 10;
    }
}

public class Test {

    public static void main(String[] args) {

        Coffee coffee = new SimpleCoffee();

        // Add Milk
        coffee = new MilkDecorator(coffee);

        // Add Sugar
        coffee = new SugarDecorator(coffee);

        System.out.println(coffee.getDescription());

        System.out.println(coffee.getCost());
    }
}
