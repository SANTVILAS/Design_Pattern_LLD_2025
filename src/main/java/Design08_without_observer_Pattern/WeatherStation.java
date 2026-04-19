package Design08_without_observer_Pattern;

public class WeatherStation {
    private float temperature;
    private DisplayDevice displayDevice;


    public WeatherStation(DisplayDevice displayDevice) {
        this.displayDevice = new DisplayDevice();
    }

    public void setTemperature(float temperature) {
        this.temperature = temperature;
        notifyDisplayDevice();
    }

    public void notifyDisplayDevice() {
        displayDevice.showTemperature(temperature);
    }


}
