package rs.ac.bg.fon.polj_gazdinstvo_spring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.WeatherDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.service.WeatherService;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {
    
    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }
    
    @GetMapping
    public WeatherDto getWeather(@RequestParam double lat, @RequestParam double lon){
        return weatherService.getWeather(lat, lon);
    }
}
