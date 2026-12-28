package rs.ac.bg.fon.polj_gazdinstvo_spring.service.weather;

import java.time.Instant;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.DailyWeatherDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.HourlyWeatherDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.OpenWeatherForecastResponse;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.WeatherDto;

@Service
public class OpenWeatherProvider implements WeatherProvider {

    private final RestClient restClient;

    @Value("${openweather.api.key}")
    private String apiKey;

    @Value("${openweather.base-url}")
    private String baseUrl; // ostaje https://api.openweathermap.org

    @Value("${openweather.units:metric}")
    private String units;

    public OpenWeatherProvider(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public WeatherDto getWeather(double lat, double lon) {

        OpenWeatherForecastResponse raw = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host("api.openweathermap.org")
                        .path("/data/2.5/forecast")
                        .queryParam("lat", lat)
                        .queryParam("lon", lon)
                        .queryParam("appid", apiKey)
                        .queryParam("units", units)
                        .build())
                .retrieve()
                .body(OpenWeatherForecastResponse.class);

        if (raw == null || raw.getList() == null) {
            throw new RuntimeException("OpenWeather forecast response is null");
        }

        List<HourlyWeatherDto> forecast5d3h = raw.getList().stream()
                .limit(40) 
                .map(i -> new HourlyWeatherDto(
                        Instant.ofEpochSecond(i.getDt()),
                        i.getMain() != null ? i.getMain().getTemp() : 0.0,
                        i.getWind() != null ? i.getWind().getSpeed() : 0.0,
                        i.getPop() == null ? 0.0 : i.getPop()
                ))
                .toList();

        List<HourlyWeatherDto> hourly24h = forecast5d3h.stream()
                .limit(8) 
                .toList();

        return new WeatherDto(
                "openweather-2.5-forecast",
                Instant.now(),
                lat,
                lon,
                hourly24h,
                forecast5d3h
        );
    }
}
