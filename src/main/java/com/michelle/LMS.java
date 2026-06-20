package com.michelle;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Michelle Cruz
 * Software Development I - CEN 3024C
 * June 18, 2026
 * LMS.java
 *
 * This class manages all patron records for the Library Management System.
 * It stores patron objects in an ArrayList and provides methods to add, remove,
 * find, display, and load patrons from a text file.
 */

public class LMS {
    private ArrayList<Patron> patrons;

    public LMS() {
        patrons = new ArrayList<>();
    }

    /**
     * method: addPatron
     * parameters: Patron patron
     * return: boolean
     * purpose: This method adds a patron to the LMS, only if the patron ID does not already exist
     */
    public boolean addPatron(Patron patron) {
        if (findPatron(patron.getPatronID()) != null) {
            return false;
        }

        patrons.add(patron);
        return true;
    }

    /**
     * method: removePatron
     * parameters: int patronID
     * return: boolean
     * purpose: This method removes a patron from the LMS utilizing their patron ID
     */
    public boolean removePatron(int patronID) {
        Patron patron = findPatron(patronID);

        if (patron != null) {
            patrons.remove(patron);
            return true;
        }

        return false;
    }

    /**
     * method: findPatron
     * parameters: int patronID
     * return: Patron
     * purpose: This method searches the LMS list for a patron with the matching ID number to prevent duplicates.
     */
    public Patron findPatron(int patronID) {
        for (Patron patron : patrons) {
            if (patron.getPatronID() == patronID) {
                return patron;
            }
        }

        return null;
    }

    /**
     * method: displayPatrons
     * parameters: none
     * return: void
     * purpose: This method displays all patron records currently stored in the LMS
     */
    public void displayPatrons() {
        if (patrons.isEmpty()) {
            System.out.println("No patrons are currently stored in the LMS.");
        } else {
            System.out.println("\nCurrent LMS Patron List:");
            for (Patron patron : patrons) {
                System.out.println(patron);
            }
        }
    }

    /**
     * method: loadPatronsFromFile
     * parameters: String fileName
     * return: void
     * purpose: This method reads patron data from a text file and adds each valid patron to the LMS
     */
    public void loadPatronsFromFile(String fileName) {
        try {
            File file = new File(fileName);
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split("-");

                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String address = parts[2];
                    double fineAmount = Double.parseDouble(parts[3]);

                    Patron patron = new Patron(id, name, address, fineAmount);
                    addPatron(patron);
                } else {
                    System.out.println("Invalid file format: " + line);
                }
            }

            fileScanner.close();
            displayPatrons();
            System.out.println("\n*** File loaded successfully. ***");


        } catch (FileNotFoundException e) {
            System.out.println("File was not found.");
        } catch (NumberFormatException e) {
            System.out.println("File contains invalid number data.");
        }
    }
}



