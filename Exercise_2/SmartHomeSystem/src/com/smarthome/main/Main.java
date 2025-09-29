package com.smarthome.main;

import com.smarthome.hub.SmartHomeHub;
import com.smarthome.util.exceptions.DeviceNotFoundException;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SmartHomeHub hub = new SmartHomeHub();
        hub.addDevice("light", new HashMap<>());
        hub.addDevice("thermostat", new HashMap<>());
        System.out.println("System initialized. Light (ID 1), Thermostat (ID 2).");

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                System.out.print("Enter your choice: > ");
                try {
                    int choice = scanner.nextInt();
                    scanner.nextLine();

                    switch (choice) {
                        case 1 -> addDevice(scanner, hub);
                        case 2 -> removeDevice(scanner, hub);
                        case 3 -> turnOnDevice(scanner, hub);
                        case 4 -> turnOffDevice(scanner, hub);
                        case 5 -> setThermostatTemperature(scanner, hub);
                        case 6 -> System.out.println("\n--- Status Report ---\n" + hub.getStatusReport());
                        case 7 -> addSchedule(scanner, hub);
                        case 8 -> System.out.println("\n--- Scheduled Tasks ---\n" + hub.getScheduledTasksReport());
                        case 9 -> addTrigger(scanner, hub);
                        case 10 -> System.out.println("\n--- Automated Triggers ---\n" + hub.getAutomatedTriggersReport());
                        case 11 -> {
                            running = false;
                            System.out.println("\nExiting Smart Home System. Goodbye!");
                        }
                        default -> System.out.println("Invalid choice. Please try again.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a whole number.");
                    scanner.nextLine();
                    // FIX for Ln 46, Col 23
                    e.printStackTrace();
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== Smart Home System V2 Menu =====");
        System.out.println("1. Add Device");
        System.out.println("2. Remove Device");
        System.out.println("3. Turn On Device");
        System.out.println("4. Turn Off Device");
        System.out.println("5. Set Thermostat Temperature");
        System.out.println("6. Get Status Report");
        System.out.println("7. Add Schedule");
        System.out.println("8. View Schedules");
        System.out.println("9. Add Automation Trigger");
        System.out.println("10. View Triggers");
        System.out.println("11. Exit");
        System.out.println("===================================");
    }
    
    private static void addDevice(Scanner scanner, SmartHomeHub hub) {
        System.out.print("Enter device type (light, thermostat, door): ");
        hub.addDevice(scanner.nextLine(), new HashMap<>());
    }

    private static void removeDevice(Scanner scanner, SmartHomeHub hub) {
        try {
            System.out.print("Enter device ID to remove: ");
            hub.removeDevice(scanner.nextInt());
        } catch (DeviceNotFoundException | InputMismatchException e) {
            System.out.println("Error: " + e.getMessage());
            // FIX for Ln 79, Col 15
            e.printStackTrace();
        } finally {
            scanner.nextLine();
        }
    }
    
    private static void turnOnDevice(Scanner scanner, SmartHomeHub hub) {
        try {
            System.out.print("Enter device ID to turn ON: ");
            hub.turnOnDevice(scanner.nextInt());
        } catch (DeviceNotFoundException | InputMismatchException e) {
            System.out.println("Error: " + e.getMessage());
            // FIX for Ln 91, Col 15
            e.printStackTrace();
        } finally {
            scanner.nextLine();
        }
    }

    private static void turnOffDevice(Scanner scanner, SmartHomeHub hub) {
        try {
            System.out.print("Enter device ID to turn OFF: ");
            hub.turnOffDevice(scanner.nextInt());
        } catch (DeviceNotFoundException | InputMismatchException e) {
            System.out.println("Error: " + e.getMessage());
            // FIX for Ln 103, Col 15
            e.printStackTrace();
        } finally {
            scanner.nextLine();
        }
    }

    private static void setThermostatTemperature(Scanner scanner, SmartHomeHub hub) {
        try {
            System.out.print("Enter thermostat device ID: ");
            int id = scanner.nextInt();
            System.out.print("Enter new temperature: ");
            int temp = scanner.nextInt();
            hub.setThermostatTemperature(id, temp);
        } catch (DeviceNotFoundException | IllegalArgumentException | InputMismatchException e) {
            System.out.println("Error: " + e.getMessage());
            // FIX for Ln 118, Col 15
            e.printStackTrace();
        } finally {
            scanner.nextLine();
        }
    }

    private static void addSchedule(Scanner scanner, SmartHomeHub hub) {
        try {
            System.out.print("Enter device ID for schedule: ");
            int deviceId = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter time for schedule (HH:MM): ");
            String time = scanner.nextLine();
            System.out.print("Enter action (e.g., Turn On): ");
            String action = scanner.nextLine();
            hub.addSchedule(deviceId, time, action);
            System.out.println("Schedule added.");
        } catch (InputMismatchException e) {
            System.out.println("Invalid ID. Please enter a whole number.");
            scanner.nextLine();
            // FIX for Ln 138, Col 15
            e.printStackTrace();
        }
    }

    private static void addTrigger(Scanner scanner, SmartHomeHub hub) {
        System.out.print("Enter trigger condition (e.g., temperature > 75): ");
        String condition = scanner.nextLine();
        System.out.print("Enter trigger action (e.g., turnOff(1)): ");
        String action = scanner.nextLine();
        hub.addTrigger(condition, action);
        System.out.println("Trigger added.");
    }
}

