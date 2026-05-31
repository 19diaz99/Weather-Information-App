package weatherapp;

/**
 * Represents one day of forecast data.
 */
public class ForecastDay {

    private String date;
    private double maxTemp;
    private double minTemp;

    public ForecastDay(String date, double maxTemp, double minTemp) {

        this.date = date;
        this.maxTemp = maxTemp;
        this.minTemp = minTemp;
    }

    public String getDate() {
        return date;
    }

    public double getMaxTemp() {
        return maxTemp;
    }

    public double getMinTemp() {
        return minTemp;
    }
}