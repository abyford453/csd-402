/*
 * Drew Byford
 * CSD-402 Java for Programmers
 * Module 10 - Division Class
 * December 13, 2026
 *
 * Abstract class containing information shared
 * by domestic and international divisions.
 */

public abstract class Division {

    private String divisionName;
    private int accountNumber;

    public Division(String divisionName, int accountNumber) {

        if (divisionName == null || divisionName.isBlank()) {
            throw new IllegalArgumentException(
                "Division name cannot be empty."
            );
        }

        if (accountNumber <= 0) {
            throw new IllegalArgumentException(
                "Account number must be positive."
            );
        }

        this.divisionName = divisionName;
        this.accountNumber = accountNumber;
    }

    public String getDivisionName() {
        return this.divisionName;
    }

    public int getAccountNumber() {
        return this.accountNumber;
    }

    public abstract void display();
}
