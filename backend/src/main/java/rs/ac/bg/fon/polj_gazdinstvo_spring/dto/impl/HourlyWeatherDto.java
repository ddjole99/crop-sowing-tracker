package rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl;

import java.time.Instant;

public class HourlyWeatherDto {
    
    private Instant time;
    private double tempC;
    private double windSpeed;
    private double precipitationProbability;

    public HourlyWeatherDto() {
    }

    public HourlyWeatherDto(Instant time, double tempC, double windSpeed, double precipitationProbability) {
        this.time = time;
        this.tempC = tempC;
        this.windSpeed = windSpeed;
        this.precipitationProbability = precipitationProbability;
    }

    public Instant getTime() {
        return time;
    }

    public void setTime(Instant time) {
        this.time = time;
    }

    public double getTempC() {
        return tempC;
    }

    public void setTempC(double tempC) {
        this.tempC = tempC;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }

    public double getPrecipitationProbability() {
        return precipitationProbability;
    }

    public void setPrecipitationProbability(double precipitationProbability) {
        this.precipitationProbability = precipitationProbability;
    }
    
    
}
