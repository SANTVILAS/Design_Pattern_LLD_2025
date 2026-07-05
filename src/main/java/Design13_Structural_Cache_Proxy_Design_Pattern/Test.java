package Design13_Structural_Cache_Proxy_Design_Pattern;

import java.util.HashMap;
import java.util.Map;

// Subject Interface
interface WeatherService {
    String getWeather(String city);
}

// Real Service
class RealWeatherService implements WeatherService {

    @Override
    public String getWeather(String city) {
        System.out.println("Calling Weather API...");

        // Simulate an expensive API call
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return city + " : 25°C, Sunny";
    }
}

// Proxy
class CachingWeatherProxy implements WeatherService {

    private final WeatherService realService;
    private final Map<String, String> cache = new HashMap<>();

    public CachingWeatherProxy(WeatherService realService) {
        this.realService = realService;
    }

    @Override
    public String getWeather(String city) {

        // Check cache
        if (cache.containsKey(city)) {
            System.out.println("Cache HIT for " + city);
            return cache.get(city);
        }

        // Cache miss
        System.out.println("Cache MISS for " + city);

        String result = realService.getWeather(city);

        // Store in cache
        cache.put(city, result);

        return result;
    }
}

public class Test {

    public static void main(String[] args) {

        WeatherService weatherService =
                new CachingWeatherProxy(new RealWeatherService());

        System.out.println(weatherService.getWeather("Pune"));
        System.out.println();

        System.out.println(weatherService.getWeather("Pune"));
        System.out.println();

        System.out.println(weatherService.getWeather("Mumbai"));
        System.out.println();

        System.out.println(weatherService.getWeather("Mumbai"));
    }
}