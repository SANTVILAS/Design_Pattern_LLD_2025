package Design01_Factory;

public class ShapeFactoryDemo {

    public static void main(String[] args) {

        Shape circle=ShapeFactory.getShape("circle");
        circle.draw();



    }


}
