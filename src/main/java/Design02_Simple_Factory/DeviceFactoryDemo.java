package Design02_Simple_Factory;

public class DeviceFactoryDemo {

    public static void main(String[] args) {

      IDevice mobileDevice=DeviceFactory.createDevice("mobile");
        mobileDevice.start();


        IDevice laptopDevice=DeviceFactory.createDevice("laptop");
        laptopDevice.start();


    }
}
