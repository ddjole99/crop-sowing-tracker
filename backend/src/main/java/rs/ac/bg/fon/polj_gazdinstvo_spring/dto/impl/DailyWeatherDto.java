package rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl;

import java.time.Instant;

public class DailyWeatherDto {
    
    private Instant time;
    private double tempMinC;
    private double tempMaxC;
    private double windSpeed;
    private double precipitationProbability;

    public DailyWeatherDto() {
    }

    public DailyWeatherDto(Instant time, double tempMinC, double tempMaxC, double windSpeed, double precipitationProbability) {
        this.time = time;
        this.tempMinC = tempMinC;
        this.tempMaxC = tempMaxC;
        this.windSpeed = windSpeed;
        this.precipitationProbability = precipitationProbability;
    }

    public Instant getTime() {
        return time;
    }

    public void setTime(Instant time) {
        this.time = time;
    }

    public double getTempMinC() {
        return tempMinC;
    }

    public void setTempMinC(double tempMinC) {
        this.tempMinC = tempMinC;
    }

    public double getTempMaxC() {
        return tempMaxC;
    }

    public void setTempMaxC(double tempMaxC) {
        this.tempMaxC = tempMaxC;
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
