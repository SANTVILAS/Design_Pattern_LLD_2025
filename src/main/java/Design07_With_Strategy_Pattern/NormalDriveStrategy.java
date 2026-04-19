package Design07_With_Strategy_Pattern;

public class NormalDriveStrategy implements DriveStrategy{

    @Override
    public void drive() {
        System.out.println("normal drive capability");
    }
}
