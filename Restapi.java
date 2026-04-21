import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Restapi {
    public static void main(String[] args) {
        try {
            String apiKey = "753dc8964ea0fa987c22f83e47845df2";

            // User se city input lena
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter city name: ");
            String city = scanner.nextLine().trim();
            scanner.close();

            // City name me spaces ko + se replace karo (e.g. "New Delhi" → "New+Delhi")
            String encodedCity = city.replace(" ", "+");

            String urlStr = "https://api.openweathermap.org/data/2.5/weather?q="
                            + encodedCity + "&appid=" + apiKey + "&units=metric";

            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            int responseCode = conn.getResponseCode();

            // Agar city nahi mili toh error dikhao
            if (responseCode == 404) {
                System.out.println("City not found! Please check the city name.");
                return;
            }

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line);
            }
            br.close();

            String res = response.toString();

            // Extract values
            String temp        = extractBetween(res, "\"temp\":", ",");
            String humidity    = extractBetween(res, "\"humidity\":", ",");
            String description = extractBetween(res, "\"description\":\"", "\"");

            System.out.println("\n--- Weather Report ---");
            System.out.println("City        : " + city);
            System.out.println("Temperature : " + temp + " °C");
            System.out.println("Humidity    : " + humidity + " %");
            System.out.println("Weather     : " + description);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static String extractBetween(String text, String start, String end) {
        try {
            int startIndex = text.indexOf(start);
            if (startIndex == -1) return "N/A";
            startIndex += start.length();
            int endIndex = text.indexOf(end, startIndex);
            if (endIndex == -1) endIndex = text.length();
            return text.substring(startIndex, endIndex).replaceAll("[^0-9.a-zA-Z ]", "");
        } catch (Exception e) {
            return "N/A";
        }
    }
}
