package Design_08_without_observer_pattern;


class DisplayDevice{
    public void showTemp(float temp){
        System.out.println("current Temp is : "+temp);
    }

}

class WeatherStation {

    private float temperature;
    private DisplayDevice displayDevice;


    public WeatherStation(DisplayDevice displayDevice) {
        this.displayDevice = displayDevice;
    }

    public void setTemperature(float temperature) {
        this.temperature = temperature;
        notifyDevice();
    }

    public void notifyDevice(){
        displayDevice.showTemp(temperature);
    }

}

public class WithoutObseverPattern{

    public static void main(String[] args) {

     DisplayDevice displayDevice = new DisplayDevice();
     WeatherStation station = new WeatherStation(displayDevice);
     station.setTemperature(30.5f);

        station.setTemperature(50.f);

    }

}
