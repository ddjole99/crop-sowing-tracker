package rs.ac.bg.fon.polj_gazdinstvo_spring.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.WeatherDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.service.weather.WeatherProvider;


@Service
public class WeatherService {
    
    private final WeatherProvider provider;

    public WeatherService(WeatherProvider provider) {
        this.provider = provider;
    }
    
    @Cacheable(value = "weather", key = "T(String).format('%.3f,%.3f', #lat, #lon)")
    public WeatherDto getWeather(double lat, double lon) {
        return provider.getWeather(lat, lon);
    }
}
