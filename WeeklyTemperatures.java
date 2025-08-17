package temperature;

import java.util.ArrayList;
import java.util.Scanner;

public class WeeklyTemperatures {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ArrayLists for days and temperatures
        ArrayList<String> days = new ArrayList<>();
        ArrayList<Double> temperatures = new ArrayList<>();

        // Add days of the week
        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");
        days.add("Sunday");

        // Prompt user for daily temperatures
        System.out.println("Enter the average temperature for each day:");
        for (int i = 0; i < days.size(); i++) {
            System.out.print(days.get(i) + ": ");
            double temp = scanner.nextDouble();
            temperatures.add(temp);
        }

        // Clear buffer
        scanner.nextLine();

        // Prompt user for input (day or week)
        System.out.print("\nEnter a day of the week (e.g., Monday) or type 'week': ");
        String input = scanner.nextLine();

        if (input.equalsIgnoreCase("week")) {
            double total = 0;
            System.out.println("\nWeekly Temperatures:");
            for (int i = 0; i < days.size(); i++) {
                System.out.println(days.get(i) + ": " + temperatures.get(i) + "°F");
                total += temperatures.get(i);
            }
            double average = total / days.size();
            System.out.println("Weekly Average Temperature: " + average + "°F");
        } else {
            boolean found = false;
            for (int i = 0; i < days.size(); i++) {
                if (days.get(i).equalsIgnoreCase(input)) {
                    System.out.println(days.get(i) + ": " + temperatures.get(i) + "°F");
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("Invalid input. Please enter a valid day or 'week'.");
            }
        }

        scanner.close();
    }
}