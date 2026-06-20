package com.michelle;

/**
 * Michelle Cruz
 * Software Development I - CEN 3024C
 * June 18, 2026
 * Patron.java
 *
 * This class stores information for one library patron at a time in the LMS. The information includes:
 * patron ID, name, address, and overdue fine amount.
 */
public class Patron {
    private int patronID;
    private String name;
    private String address;
    private double fineAmount;

    public Patron(int patronID, String name, String address, double fineAmount) {
        this.patronID = patronID;
        this.name = name;
        this.address = address;
        this.fineAmount = fineAmount;
    }

    public int getPatronID() {
        return patronID;
    }

    public void setPatronID(int patronID) {
        this.patronID = patronID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getFineAmount() {
        return fineAmount;
    }

    public void setFineAmount(double fineAmount) {
        this.fineAmount = fineAmount;
    }

    /**
     * method: toString
     * parameters: none
     * return: String
     * purpose: This method returns a formatted string showing all patron information required for a single patron
     */

    @Override
    public String toString() {
        return "Patron ID: " + patronID +
                "\nName: " + name +
                "\nAddress: " + address +
                "\nOverdue Fine: $" + String.format("%.2f", fineAmount) +
                "\n--------------------------------";
    }
}
