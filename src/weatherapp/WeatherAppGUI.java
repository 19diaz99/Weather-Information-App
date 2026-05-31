package weatherapp;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class WeatherAppGUI extends JFrame {

    private JTextField cityField;
    private JComboBox<String> unitBox;
    private JTextArea weatherArea;
    private JLabel iconLabel;

    public WeatherAppGUI() {

        setTitle("Weather Information App");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buildGUI();

        setVisible(true);
    }

    private void buildGUI() {

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();

        topPanel.add(new JLabel("City:"));

        cityField = new JTextField(15);
        topPanel.add(cityField);

        unitBox = new JComboBox<>(new String[] { "Celsius", "Fahrenheit" });
        topPanel.add(unitBox);

        JButton searchButton = new JButton("Get Weather");

        topPanel.add(searchButton);

        add(topPanel, BorderLayout.NORTH);

        weatherArea = new JTextArea();
        weatherArea.setEditable(false);

        add(new JScrollPane(weatherArea), BorderLayout.CENTER);

        iconLabel = new JLabel("☀");
        iconLabel.setFont(new Font("SansSerif", Font.PLAIN, 48));

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(iconLabel);

        add(bottomPanel, BorderLayout.SOUTH);

        searchButton.addActionListener(e -> searchWeather());
    }

    private void searchWeather() {

        try {

            String city = cityField.getText().trim();

            if (city.isEmpty()) {

                JOptionPane.showMessageDialog(this, "Please enter a city.");

                return;
            }

            boolean fahrenheit = unitBox.getSelectedItem().equals("Fahrenheit");

            WeatherData weather = WeatherService.getWeather(city, fahrenheit);

            StringBuilder display = new StringBuilder();

            display.append("City: ").append(weather.getCity()).append("\n\n");

            display.append("Temperature: ").append(weather.getTemperature()).append(fahrenheit ? " °F\n" : " °C\n");

            display.append("Humidity: ").append(weather.getHumidity()).append("%\n");

            display.append("Wind Speed: ").append(weather.getWindSpeed()).append("\n");

            display.append("Condition: ").append(weather.getCondition()).append("\n\n");

            display.append("3-Day Forecast\n");
            display.append("-----------------------------\n");

            for (ForecastDay day : weather.getForecast()) {

                display.append(day.getDate()).append(" | High: ").append(day.getMaxTemp()).append(" | Low: ")
                        .append(day.getMinTemp()).append("\n");
            }

            weatherArea.setText(display.toString());

            iconLabel.setText(WeatherIconManager.getIcon(weather.getCondition()));

            SearchHistory.saveSearch(weather.getCity());

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, "Error retrieving weather:\n" + ex.getMessage());
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(WeatherAppGUI::new);
    }
}