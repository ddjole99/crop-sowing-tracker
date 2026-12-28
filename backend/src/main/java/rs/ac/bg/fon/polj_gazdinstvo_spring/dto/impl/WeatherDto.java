package rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl;

import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.Dto;
import java.time.Instant;
import java.util.List;
public class WeatherDto implements Dto{
    
    private String source;
    private Instant fetchedAt;
    private double lat;
    private double lon;
    
    private List<HourlyWeatherDto> hourly24h;
    private List<HourlyWeatherDto> forecast5d3h;
   // private List<DailyWeatherDto> daily7d;

    public WeatherDto() {
    }
     
    public WeatherDto(String source, Instant fetchedAt, double lat, double lon, List<HourlyWeatherDto> hourly24h, List<HourlyWeatherDto> forecast5d3h) {
        this.source = source;
        this.fetchedAt = fetchedAt;
        this.lat = lat;
        this.lon = lon;
        this.hourly24h = hourly24h;
        this.forecast5d3h=forecast5d3h;
       // this.daily7d = daily7d;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public Instant getFetchedAt() {
        return fetchedAt;
    }

    public void setFetchedAt(Instant fetchedAt) {
        this.fetchedAt = fetchedAt;
    }

    public double getLat() {
        return lat;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public double getLon() {
        return lon;
    }

    public void setLon(double lon) {
        this.lon = lon;
    }

    public List<HourlyWeatherDto> getHourly24h() {
        return hourly24h;
    }

    public void setHourly24h(List<HourlyWeatherDto> hourly24h) {
        this.hourly24h = hourly24h;
    }

    public List<HourlyWeatherDto> getForecast5d3h() {
        return forecast5d3h;
    }

    public void setForecast5d3h(List<HourlyWeatherDto> forecast5d3h) {
        this.forecast5d3h = forecast5d3h;
    }

    
    
    
}
