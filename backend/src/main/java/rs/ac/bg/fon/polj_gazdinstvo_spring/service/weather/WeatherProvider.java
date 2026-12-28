package rs.ac.bg.fon.polj_gazdinstvo_spring.service.weather;

import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.WeatherDto;


public interface WeatherProvider {
    
    WeatherDto getWeather(double lat, double lon);
}
