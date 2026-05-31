package weatherapp;

public class WeatherIconManager {

    public static String getIcon(String condition) {

        if (condition == null) {
            return "❓";
        }

        condition = condition.toLowerCase();

        if (condition.contains("rain")) {
            return "🌧";
        }

        if (condition.contains("cloud")) {
            return "☁";
        }

        if (condition.contains("storm") || condition.contains("thunder")) {
            return "⛈";
        }

        if (condition.contains("snow")) {
            return "❄";
        }

        if (condition.contains("mist") || condition.contains("fog")) {
            return "🌫";
        }

        return "☀";
    }
}