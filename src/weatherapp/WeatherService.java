package weatherapp;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class WeatherService {

    public static WeatherData getWeather(String city, boolean fahrenheit) throws Exception {

        String geoUrl = "https://geocoding-api.open-meteo.com/v1/search?name=" + city.replace(" ", "%20") + "&count=1";

        JsonObject geoJson = JsonParser.parseString(readUrl(geoUrl)).getAsJsonObject();

        JsonArray results = geoJson.getAsJsonArray("results");

        if (results == null || results.size() == 0) {
            throw new Exception("City not found.");
        }

        JsonObject location = results.get(0).getAsJsonObject();

        double latitude = location.get("latitude").getAsDouble();

        double longitude = location.get("longitude").getAsDouble();

        String cityName = location.get("name").getAsString();

        String tempUnit = fahrenheit ? "&temperature_unit=fahrenheit" : "";

        String weatherUrl = "https://api.open-meteo.com/v1/forecast?" + "latitude=" + latitude + "&longitude="
                + longitude + "&current=temperature_2m," + "relative_humidity_2m," + "wind_speed_10m," + "weather_code"
                + "&daily=temperature_2m_max," + "temperature_2m_min" + "&forecast_days=3" + tempUnit;

        JsonObject weatherJson = JsonParser.parseString(readUrl(weatherUrl)).getAsJsonObject();

        JsonObject current = weatherJson.getAsJsonObject("current");

        double temperature = current.get("temperature_2m").getAsDouble();

        double humidity = current.get("relative_humidity_2m").getAsDouble();

        double windSpeed = current.get("wind_speed_10m").getAsDouble();

        int code = current.get("weather_code").getAsInt();

        String condition = getCondition(code);

        JsonObject daily = weatherJson.getAsJsonObject("daily");

        JsonArray dates = daily.getAsJsonArray("time");

        JsonArray maxTemps = daily.getAsJsonArray("temperature_2m_max");

        JsonArray minTemps = daily.getAsJsonArray("temperature_2m_min");

        List<ForecastDay> forecast = new ArrayList<>();

        for (int i = 0; i < dates.size(); i++) {

            forecast.add(new ForecastDay(dates.get(i).getAsString(), maxTemps.get(i).getAsDouble(),
                    minTemps.get(i).getAsDouble()));
        }

        return new WeatherData(cityName, temperature, humidity, windSpeed, condition, forecast);
    }

    private static String readUrl(String urlString) throws Exception {

        URI uri = URI.create(urlString);
        URL url = uri.toURL();

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("GET");

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));

        StringBuilder response = new StringBuilder();

        String line;

        while ((line = reader.readLine()) != null) {

            response.append(line);
        }

        reader.close();

        return response.toString();
    }

    private static String getCondition(int code) {

        switch (code) {

        case 0:
            return "Clear Sky";

        case 1:
        case 2:
        case 3:
            return "Cloudy";

        case 51:
        case 53:
        case 55:
        case 61:
        case 63:
        case 65:
            return "Rain";

        case 95:
        case 96:
        case 99:
            return "Thunderstorm";

        default:
            return "Unknown";
        }
    }
}