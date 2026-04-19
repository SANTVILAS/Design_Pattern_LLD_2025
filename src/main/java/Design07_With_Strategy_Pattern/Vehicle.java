package Design07_With_Strategy_Pattern;

public class Vehicle {

    DriveStrategy driveObject;

    Vehicle(DriveStrategy driveObj) {
        this.driveObject = driveObj;
    }

    public void drive(){
      driveObject.drive();
    }
}
