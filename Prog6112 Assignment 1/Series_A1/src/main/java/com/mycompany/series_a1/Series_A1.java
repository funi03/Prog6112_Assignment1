/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.series_a1;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class Series_A1 {
    private final Series_Model[] Series = new Series_Model[100]; // Fixed array
    private int count = 0; // track how many series are stored
    private final Scanner scan = new Scanner(System.in);
    private boolean running = true;

    // Start the application
    public void start() {
        System.out.println("LATEST SERIES = 2025");
        System.out.println("---------------------------------------------------------------------");

        while (true) {
            System.out.print("Enter 1 to launch menu or any other key to exit: ");
            String gate = scan.nextLine().trim();

            if (gate.equals("1")) {
                break;
            } else {
                System.out.println("Invalid input. Please enter '1' to launch the menu or any other key to exit.");
            }
        }

        while (running) {
            showMenu();
            System.out.print("Choose an option: ");
            String choice = scan.nextLine().trim();

            switch (choice) {
                case "1" -> captureSeries();
                case "2" -> searchSeries();
                case "3" -> updateSeries();
                case "4" -> deleteSeries();
                case "5" -> seriesReport();
                case "6" -> exitSeriesApplication();
                default -> System.out.println("Invalid option. Please select 1, 2, 3, 4, 5 or 6.");
            }

            if (running) {
                System.out.print("Press <Enter> to return to menu...");
                scan.nextLine();
            }
        }
    }

    private void showMenu() {
        System.out.println("Choose an option from the following menu:");
        System.out.println("(1) Capture a new series");
        System.out.println("(2) Search for a series");
        System.out.println("(3) Update a series");
        System.out.println("(4) Delete a series");
        System.out.println("(5) View series report");
        System.out.println("(6) Exit");
    }

    // Add a new series
    public void captureSeries() {
        System.out.println("CAPTURE A NEW SERIES");

        if (count >= Series.length) {
            System.out.println("Series storage is full. Cannot add more.");
            return;
        }

        String id;
        while (true) {
            System.out.print("Enter the series ID: ");
            id = scan.nextLine().trim();
            if (id.isEmpty()) {
                System.out.println("ID cannot be empty.");
                continue;
            }
            if (findIndexById(id) != -1) {
                System.out.println("A series with ID " + id + " already exists.");
                continue;
            }
            break;
        }

        String name;
        while (true) {
            System.out.print("Enter the series name: ");
            name = scan.nextLine().trim();
            if (!name.isEmpty()) break;
            System.out.println("Name cannot be empty.");
        }

        Integer age;
        while (true) {
            System.out.print("Enter the series age restriction (2–18): ");
            String input = scan.nextLine().trim();
            try {
                age = Integer.valueOf(input);
                if (age >= 2 && age <= 18) break;
                System.out.println("Age must be between 2 and 18.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        Integer episodes;
        while (true) {
            System.out.print("Enter the number of episodes: ");
            String input = scan.nextLine().trim();
            try {
                episodes = Integer.valueOf(input);
                if (episodes > 0) break;
                System.out.println("Episodes must be greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        Series[count++] = new Series_Model(name, String.valueOf(age), String.valueOf(episodes), id);
        System.out.println("The series was captured successfully!");
    }

    // Search for a series
    public void searchSeries() {
        System.out.println("SEARCH FOR A SERIES");

        System.out.print("Enter the series ID to search: ");
        String id = scan.nextLine().trim();

        int index = findIndexById(id);
        if (index == -1) {
            System.out.println("Series with Series ID " + id + " NOT found.");
            return;
        }
        printSeries(Series[index]);
    }

    // Update a series
    public void updateSeries() {
        System.out.println("UPDATE A SERIES");

        System.out.print("Enter the series ID to update: ");
        String id = scan.nextLine().trim();

        int index = findIndexById(id);
        if (index == -1) {
            System.out.println("Series with Series ID: " + id + " NOT found.");
            return;
        }

        Series_Model s = Series[index];
        System.out.println("Current details:");
        printSeries(s);

        System.out.print("Enter new series name (leave blank to keep current): ");
        String newName = scan.nextLine().trim();
        if (!newName.isEmpty()) s.SeriesName = newName;

        System.out.print("Enter new age restriction 2–18 (leave blank to keep current): ");
        String ageStr = scan.nextLine().trim();
        if (!ageStr.isEmpty()) {
            try {
                int age = Integer.parseInt(ageStr);
                if (age >= 2 && age <= 18) {
                    s.SeriesAgeRestriction = String.valueOf(age);
                } else {
                    System.out.println("Invalid age, keeping previous value.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, keeping previous value.");
            }
        }

        System.out.print("Enter new number of episodes (leave blank to keep current): ");
        String epsStr = scan.nextLine().trim();
        if (!epsStr.isEmpty()) {
            try {
                int eps = Integer.parseInt(epsStr);
                if (eps > 0) {
                    s.SeriesEpisodes = String.valueOf(eps);
                } else {
                    System.out.println("Invalid number of episodes, keeping previous value.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, keeping previous value.");
            }
        }

        System.out.println("The series was updated successfully!");
        printSeries(s);
    }

    //Delete a series
    public void deleteSeries() {
        System.out.println("DELETE A SERIES");

        System.out.print("Enter the series ID to delete: ");
        String id = scan.nextLine().trim();

        int index = findIndexById(id);
        if (index == -1) {
            System.out.println("Series with Series ID: " + id + " NOT found.");
            return;
        }

        printSeries(Series[index]);

        System.out.print("Are you sure you want to delete this series? (Y/N): ");
        String confirm = scan.nextLine().trim();
        if (confirm.equalsIgnoreCase("Y")) {
            for (int i = index; i < count - 1; i++) {
                Series[i] = Series[i + 1];
            }
            Series[--count] = null;
            System.out.println("Series with Series ID " + id + " has been deleted");
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    //  Show all series
    public void seriesReport() {
        System.out.println("==== SERIES REPORT ====");

        if (count == 0) {
            System.out.println("No series captured yet.");
            return;
        }

        for (int i = 0; i < count; i++) {
            printSeries(Series[i]);
            System.out.println("--------------------------");
        }
    }

    //  Exit
    public void exitSeriesApplication() {
        System.out.println("Exiting application. Goodbye!");
        running = false;
    }

    

    public static void main(String[] args) {
          Series_A1 seriesApp = new Series_A1();
        seriesApp.start();
    }

   
    private int findIndexById(String id) {
        for (int i = 0; i < count; i++) {
            if (Series[i].SeriesID.equals(id)) return i;
        }
        return -1;
    }

    private void printSeries(Series_Model s) {
        System.out.println("Series ID: " + s.SeriesID);
        System.out.println("Series Name: " + s.SeriesName);
        System.out.println("Series Age Restriction: " + s.SeriesAgeRestriction);
        System.out.println("Series Episodes: " + s.SeriesEpisodes);
    
    }
}
