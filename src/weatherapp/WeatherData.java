package weatherapp;

import java.util.List;

public class WeatherData {

    private String city;
    private double temperature;
    private double humidity;
    private double windSpeed;
    private String condition;

    private List<ForecastDay> forecast;

    public WeatherData(String city, double temperature, double humidity, double windSpeed, String condition,
            List<ForecastDay> forecast) {

        this.city = city;
        this.temperature = temperature;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.condition = condition;
        this.forecast = forecast;
    }

    public String getCity() {
        return city;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getHumidity() {
        return humidity;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public String getCondition() {
        return condition;
    }

    public List<ForecastDay> getForecast() {
        return forecast;
    }
}