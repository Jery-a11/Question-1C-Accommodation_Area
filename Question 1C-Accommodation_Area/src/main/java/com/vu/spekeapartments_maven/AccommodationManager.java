/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.vu.spekeapartments_maven;
import java.util.Scanner;

/**
 *
 * @author ADIMIIN
 */
public class AccommodationManager {
    private GymArea gym;
    private SwimmingArea swimmingPool;
    private Object activeArea;
    private String activeAreaType;
    
    public AccommodationManager() {
        this.gym = new GymArea();
        this.swimmingPool = new SwimmingArea();
        this.activeArea = gym;
        this.activeAreaType = "G";
        System.out.println("Speke Apartments Accommodation System Initialized!");
    }
    
    public void displayMenu() {
        System.out.println("\n==================================================");
        System.out.println("    SPEKE APARTMENTS - ACCOMMODATION MANAGER");
        System.out.println("==================================================");
        System.out.println("Current Active Area: " + getActiveAreaName());
        System.out.println("--------------------------------------------------");
        System.out.println("S -- Select active area (G = Gym, P = Swimming)");
        System.out.println("W -- Add occupants to active area");
        System.out.println("X -- Remove occupants from active area");
        System.out.println("Y -- Switch ON a light in active area");
        System.out.println("Z -- Switch OFF a light in active area");
        System.out.println("R -- Report status of active area");
        System.out.println("Q -- Quit the program");
        System.out.println("--------------------------------------------------");
        System.out.print("Enter your choice: ");
    }
    
    public void run() {
        Scanner scanner = new Scanner(System.in);
        String choice;
        
        System.out.println("Welcome to Speke Apartments Accommodation System!");
        System.out.println("Kampala - Estates Manager Control Panel");
        
        do {
            displayMenu();
            choice = scanner.nextLine().trim().toUpperCase();
            
            switch (choice) {
                case "S": selectActiveArea(scanner); break;
                case "W": addOccupants(scanner); break;
                case "X": removeOccupants(scanner); break;
                case "Y": switchLight(scanner, true); break;
                case "Z": switchLight(scanner, false); break;
                case "R": reportStatus(); break;
                case "Q": 
                    System.out.println("Thank you for using Speke Apartments System!");
                    System.out.println("Goodbye!");
                    break;
                default: System.out.println("❌ Invalid option! Please choose S, W, X, Y, Z, R, or Q.");
            }
        } while (!choice.equals("Q"));
        
        scanner.close();
    }
    
    private String getActiveAreaName() {
        return activeAreaType.equals("G") ? "Gym Area" : "Swimming Area";
    }
    
    private void selectActiveArea(Scanner scanner) {
        System.out.print("Enter area selection (G for Gym, P for Swimming Pool): ");
        String areaChoice = scanner.nextLine().trim().toUpperCase();
        
        if (areaChoice.equals("G")) {
            activeArea = gym;
            activeAreaType = "G";
            System.out.println("✅ Gym Area is now active");
        } else if (areaChoice.equals("P")) {
            activeArea = swimmingPool;
            activeAreaType = "P";
            System.out.println("✅ Swimming Area is now active");
        } else {
            System.out.println("❌ Invalid area selection! Please enter G or P.");
        }
    }
    
    private void addOccupants(Scanner scanner) {
        try {
            System.out.print("Enter number of occupants to add: ");
            int n = Integer.parseInt(scanner.nextLine());
            if (n < 0) throw new NumberFormatException();
            
            if (activeAreaType.equals("G")) {
                ((GymArea) activeArea).addOccupants(n);
            } else {
                ((SwimmingArea) activeArea).addOccupants(n);
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Error: Please enter a valid positive integer!");
        }
    }
    
    private void removeOccupants(Scanner scanner) {
        try {
            System.out.print("Enter number of occupants to remove: ");
            int n = Integer.parseInt(scanner.nextLine());
            if (n < 0) throw new NumberFormatException();
            
            if (activeAreaType.equals("G")) {
                ((GymArea) activeArea).removeOccupants(n);
            } else {
                ((SwimmingArea) activeArea).removeOccupants(n);
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Error: Please enter a valid positive integer!");
        }
    }
    
    private void switchLight(Scanner scanner, boolean turnOn) {
        try {
            String action = turnOn ? "ON" : "OFF";
            System.out.print("Enter light number to turn " + action + " (1, 2, or 3): ");
            int lightNum = Integer.parseInt(scanner.nextLine());
            
            if (lightNum >= 1 && lightNum <= 3) {
                if (activeAreaType.equals("G")) {
                    ((GymArea) activeArea).switchLight(lightNum, turnOn);
                } else {
                    ((SwimmingArea) activeArea).switchLight(lightNum, turnOn);
                }
            } else {
                System.out.println("❌ Error: Light number must be 1, 2, or 3!");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Error: Please enter a valid number (1, 2, or 3)!");
        }
    }
    
    private void reportStatus() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           CURRENT STATUS REPORT");
        System.out.println("=".repeat(50));
        
        if (activeAreaType.equals("G")) {
            System.out.println(((GymArea) activeArea).getStatus());
        } else {
            System.out.println(((SwimmingArea) activeArea).getStatus());
        }
        
        System.out.println("=".repeat(50));
    }
    
    public static void main(String[] args) {
        AccommodationManager manager = new AccommodationManager();
        manager.run();
    }
}
  