package Design02_Simple_Factory;

public class DeviceFactory {


    public static IDevice createDevice(String deviceType){

        if(deviceType == null){
            return null;
        }

        switch (deviceType.toLowerCase()){
            case "mobile":
                return new Mobile();
            case "laptop":
                return new Laptop();
            case "televison":
                return new Television();
                default:
                throw new IllegalArgumentException("Unknown Device Type" +deviceType);
        }


    }


}
