package main;

import main.model.TimeCapsule;
import main.service.CapsuleManager;
import main.service.FileHandler;
import main.exception.CapsuleLockedException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FileHandler fileHandler = new FileHandler();
        CapsuleManager manager = new CapsuleManager();
        Scanner scanner = new Scanner(System.in);

        // The exact format users must type: Year-Month-Day Hour:Minute
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        // 1. LOAD DATA ON STARTUP
        ArrayList<TimeCapsule> existingData = fileHandler.loadData();
        if (!existingData.isEmpty()) {
            manager.loadExistingCapsules(existingData);
            System.out.println("Loaded " + existingData.size() + " existing capsules.\n");
        }

        boolean running = true;
        while (running) {
            System.out.println("--- CHRONOVAULT ---");
            System.out.println("1. Create Capsule");
            System.out.println("2. View All Capsules");
            System.out.println("3. Open Capsule");
            System.out.println("4. Exit");
            System.out.print("Choice: ");

            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    System.out.print("Enter Creator Name: ");
                    String creator = scanner.nextLine();

                    System.out.print("Enter Secret Message: ");
                    String message = scanner.nextLine();

                    System.out.print("Enter Category (e.g., Personal, Funny): ");
                    String category = scanner.nextLine();

                    System.out.print("Enter Unlock Date & Time (Format: yyyy-MM-dd HH:mm): ");
                    String dateStr = scanner.nextLine();

                    try {
                        LocalDateTime unlockDate = LocalDateTime.parse(dateStr, dtf);
                        manager.addCapsule(creator, message, unlockDate, category);
                        System.out.println("\nSuccess! Capsule sealed.\n");
                    } catch (DateTimeParseException e) {
                        System.out.println("\nERROR: Wrong date format! Use exactly: yyyy-MM-dd HH:mm\n");
                    }
                    break;

                case "2":
                    System.out.println("\n--- YOUR CAPSULES ---");
                    if (manager.getAllCapsules().isEmpty()) {
                        System.out.println("No capsules found. Create one first!\n");
                    } else {
                        for (TimeCapsule tc : manager.getAllCapsules()) {
                            System.out.printf("ID: %d | Creator: %s | Category: %s | Unlocks: %s%n",
                                    tc.getId(), tc.getCreatorName(), tc.getCategory(), tc.getUnlockDateTime());
                        }
                        System.out.println();
                    }
                    break;

                case "3":
                    System.out.print("Enter Capsule ID: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine());
                        String secret = manager.openCapsule(id);
                        System.out.println("\nCapsule Opened! Message: " + secret + "\n");
                    } catch (CapsuleLockedException e) {
                        System.out.println("\nSECURITY ALERT: " + e.getMessage() + "\n");
                    } catch (NumberFormatException e) {
                        System.out.println("\nInvalid ID. Please enter a number.\n");
                    }
                    break;

                case "4":
                    fileHandler.saveData(manager.getAllCapsules());
                    System.out.println("Capsules saved to file. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("\nInvalid choice. Pick 1-4.\n");
                    break;
            }
        }
        scanner.close();
    }
}