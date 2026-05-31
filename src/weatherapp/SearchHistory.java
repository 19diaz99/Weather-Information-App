package weatherapp;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class SearchHistory {

    private static final String FILE_NAME = "history.txt";

    public static void saveSearch(String city) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME, true))) {

            writer.println(city + " - " + java.time.LocalDateTime.now());

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    public static List<String> loadHistory() {

        List<String> history = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {
                history.add(line);
            }

        } catch (IOException ignored) {
        }

        return history;
    }
}