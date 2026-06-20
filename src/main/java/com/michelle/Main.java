package com.michelle;

import java.util.Scanner;

/**
 * Michelle Cruz
 * Software Development I - CEN 3024C
 * June 18, 2026
 * Main.java
 *
 * This class runs the Library Management System program. It allows the user
 * to load patron records from a text file, add patrons, remove patrons,
 * display all patrons, and exit the program.
 */

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static LMS lms = new LMS();

    /**
     * method: main
     * parameters: String[] args
     * return: void
     * purpose: This method starts the program, loads patron data from a file, displays the data,
     * and keeps the menu running until the user exits
     */
    public static void main(String[] args) {
        System.out.println("Library Management System");

        System.out.print("Enter the location of the patron text file: ");
        String fileName = scanner.nextLine();

        lms.loadPatronsFromFile(fileName);

        int choice;

        do {
            displayMenu();
            choice = scanner.nextInt();
            scanner.nextLine();

            processMenuChoice(choice);

        } while (choice != 4);

        System.out.println("Exiting Library Management System.");
    }

    /**
     * method: displayMenu
     * parameters: none
     * return: void
     * purpose: This method displays the menu options for the user
     */
    public static void displayMenu() {
        System.out.println("\nMenu Options:");
        System.out.println("1. Add new patron");
        System.out.println("2. Remove patron");
        System.out.println("3. Display all patrons");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    /**
     * method: processMenuChoice
     * parameters: int choice
     * return: void
     * purpose: This method runs the correct LMS action based on the user's menu choice
     */
    public static void processMenuChoice(int choice) {
        switch (choice) {
            case 1:
                addPatronManually();
                break;

            case 2:
                removePatronMenu();
                break;

            case 3:
                lms.displayPatrons();
                System.out.println("\n*** Patron list displayed. ***");
                break;

            case 4:
                System.out.println("Program terminated.");
                break;

            default:
                System.out.println("Invalid choice. Please enter a number from 1 to 4.");
        }
    }

    /**
     * method: addPatronManually
     * parameters: none
     * return: void
     * purpose: This method collects patron information from the user and adds the patron to the LMS
     */
    public static void addPatronManually() {

        System.out.print("Enter 7-digit patron ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (String.valueOf(id).length() != 7) {
            System.out.println("Invalid ID. Patron ID must be 7 digits.");
            return;
        }

        if (lms.findPatron(id) !=null) {
            System.out.println("*** A patron with that ID already exists.***");
            return;
        }

        System.out.print("Enter patron name: ");
        String name = scanner.nextLine();

        System.out.print("Enter patron address: ");
        String address = scanner.nextLine();

        System.out.print("Enter overdue fine amount: ");
        double fineAmount = scanner.nextDouble();
        scanner.nextLine();

        if (fineAmount < 0 || fineAmount > 250) {
            System.out.println("Invalid fine amount. Fine must be between $0 and $250.");
            return;
        }

        Patron patron = new Patron(id, name, address, fineAmount);

        boolean added = lms.addPatron(patron);

        lms.displayPatrons();

        if (added) {
            System.out.println("\n*** Patron added successfully. ***");
        } else {
            System.out.println("\n*** A patron with that ID already exists. ***");
        }
    }
    /**
     * method: removePatronMenu
     * parameters: none
     * return: void
     * purpose: This method asks the user for a patron ID and removes that patron from the LMS
     */

    public static void removePatronMenu() {
        System.out.print("Enter patron ID to remove: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean removed = lms.removePatron(id);

        lms.displayPatrons();

        if (removed) {
            System.out.println("\n*** Patron removed successfully. ***");
        } else {
            System.out.println("\n*** No patron found with that ID. ***");
        }

    }
}
