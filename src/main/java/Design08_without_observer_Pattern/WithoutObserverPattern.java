package Design08_without_observer_Pattern;

public class WithoutObserverPattern {

    public static void main(String[] args) {


        DisplayDevice device = new DisplayDevice();
        WeatherStation station = new WeatherStation(device);

        station.setTemperature(25.5f);
        station.setTemperature(26);
    }
}
