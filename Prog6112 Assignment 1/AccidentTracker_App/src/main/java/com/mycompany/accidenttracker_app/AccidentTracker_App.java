/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.accidenttracker_app;

import java.util.Scanner;

/**33
 *
 * @author RC_Student_lab
 */
public class AccidentTracker_App {
    private static final Accident[]accidents = new Accident[10];
    private static int count = 0;
  
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int choice;
        
       System.out.println(" -----------------------WELCOME TO ACCIDENT TRACKER---------------------------------------");
        
        do {
            System.out.println("\n---Accident Tracker ----");
            System.out.println("Choose an option:");
            System.out.println("1. Add Vehicle Accident");
            System.out.println("2. Add Workplace Accident");
            System.out.println("3. View All Accidents");
            System.out.println("4. View Statistics");
            System.out.println("5. Exit");
            System.out.print("Your choice: ");

            choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1 -> addVehicleAccident(scan);
                case 2 -> addWorkplaceAccident(scan);
                case 3 -> viewAllAccidents();
                case 4 -> showStatistics();
                case 5 -> System.out.println("Goodbye , Thank you!");
                default -> System.out.println("Invalid option. Please try again.");
            }

        } while (choice != 5);
    }

    // Add a vehicle accident
    private static void addVehicleAccident(Scanner scan) {
        if (count >= accidents.length) {
            System.out.println("Maximum number of records reached.");
            return;
        }

        System.out.print("Enter date (eg. 08-08-25): ");
        String date = scan.nextLine();
        System.out.print("Enter time (eg. 15:30): ");
        String time = scan.nextLine();
        System.out.print("Enter location: ");
        String location = scan.nextLine();
        System.out.print("Enter severity (Minor, Moderate, Severe): ");
        String severity = scan.nextLine();
        System.out.print("Enter number of people involved: ");
        int people = scan.nextInt();
        scan.nextLine();
        System.out.print("Enter vehicle type: ");
        String vehicleType = scan.nextLine();
        System.out.print("Was it fatal? (true/false): ");
        boolean isFatal = scan.nextBoolean();
        scan.nextLine();

        accidents[count++] = new VehicleAccident(date, time, location, severity, people, vehicleType, isFatal);
        System.out.println("Vehicle accident recorded successfully.");
    }

    // Add a workplace accident
    private static void addWorkplaceAccident(Scanner scan) {
        if (count >= accidents.length) {
            System.out.println("Maximum number of records reached.");
            return;
        }

        System.out.println("Enter date (eg. 08-08-25): ");
        String date = scan.nextLine();
        System.out.println("Enter time (eg. 15:30): ");
        String time = scan.nextLine();
        System.out.println("Enter location: ");
        String location = scan.nextLine();
        System.out.println("Enter severity (Minor, Moderate, Severe): ");
        String severity = scan.nextLine();
        System.out.println("Enter number of people involved: ");
        int people = scan.nextInt();
        scan.nextLine();
        System.out.println("Enter department: ");
        String department = scan.nextLine();
        System.out.println("Enter injury type: ");
        String injuryType = scan.nextLine();

        accidents[count++] = new WorkplaceAccident(date, time, location, severity, people, department, injuryType);
        System.out.println("Workplace accident recorded successfully.");
    }

    // View all accidents
    private static void viewAllAccidents() {
        if (count == 0) {
            System.out.println("No accident records available.");
            return;
        }
        System.out.println("---All Accident Records---");
        for (int i = 0; i < count; i++) {
            accidents[i].displayinfo();
        }
    }

    // Show statistics
    static void showStatistics() {
        if (count == 0) {
            System.out.println("No data for statistics.");
            return;
        }

        int minor = 0, moderate = 0, severe = 0;
        int totalPeople = 0;

        for (int i = 0; i < count; i++) {
            int people = accidents[i].getpeople();
            String level = accidents[i].getseverity().toLowerCase();
            switch (level) {
                case "minor" -> minor++;
                case "moderate" -> moderate++;
                case "severe" -> severe++;
            }
            totalPeople += people;
        }

        System.out.println("\n--- Accident Statistics ---");
        System.out.println("Total Accidents: " + count);
        System.out.println("Minor: " + minor);
        System.out.println("Moderate: " + moderate);
        System.out.println("Severe: " + severe);
        System.out.println("Total People Involved: " + totalPeople);
    }
}
   
        