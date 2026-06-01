Weather Information App Project

Author: Pedro Diaz
Course: CS 1103 Programming 2
Institution: University of the People
Instructor: Alejandro Lara
Date: May 30, 2026

OVERVIEW
--------
This application retrieves real-time weather data from the
Open-Meteo API and displays it through a Java Swing GUI.

FEATURES
--------
• Real-time weather retrieval
• Current temperature display
• Humidity display
• Wind speed display
• Weather condition display
• 3-day forecast
• Weather icons
• Celsius/Fahrenheit conversion
• Search history tracking
• Dynamic day/night backgrounds
• Error handling for invalid cities

REQUIREMENTS
------------
• Java JDK 17 or newer (Java SE 25.0.2 used)
• Eclipse IDE (recommended)
• Internet connection
• Gson library (gson-2.13.1.jar)

API USED
--------
Open-Meteo API
https://open-meteo.com

CLASSES
-------
WeatherAppGUI.java
    Main graphical user interface.

WeatherService.java
    Retrieves and processes weather data.

WeatherData.java
    Stores weather information.

ForecastDay.java
    Stores daily forecast information.

SearchHistory.java
    Saves and loads user search history.

WeatherIconManager.java
    Provides weather condition icons.

HOW TO RUN
----------
1. Open Eclipse.
2. Create a Java Project named WeatherInformationApp.
3. Add gson-2.13.1.jar to the build path.
4. Add all source files to the weatherapp package.
5. Run WeatherAppGUI.java.
6. Enter a city name.
7. Select Celsius or Fahrenheit.
8. Click Get Weather.

IMPLEMENTATION DETAILS
----------------------
The application uses Java Swing for the graphical user
interface and Open-Meteo's REST API for weather data.
JSON responses are parsed using Google's Gson library.
Weather searches are stored locally in history.txt using
Java file I/O classes.

## License

**This project was developed for educational purposes as part of the CS 1103 Programming 2 coursework at the University of the People.

**Technical Notes: Running Java JDK 25.0.2 LTS JRE within the Eclipse IDE [Version: 2026-03 (4.39.0), Build ID: 20260305-0817]. Also, compiler compliance level is set to Java 17 syntax. Workspace encoding is UTF-8 by default.
