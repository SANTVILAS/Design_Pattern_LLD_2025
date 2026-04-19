package Design07_With_Strategy_Pattern;

public class SportsDriveStrategy implements DriveStrategy{

    @Override
    public void drive() {
        System.out.println("sports drive capability");
    }
}
