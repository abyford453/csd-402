/*
 * Drew Byford
 * CSD-402 Java for Programmers
 * Module 10 - Domestic Division
 * December 13, 2026
 *
 * Represents a division located within the
 * United States.
 */

public class DomesticDivision extends Division {

    private String state;

    public DomesticDivision(String divisionName,
            int accountNumber, String state) {

        super(divisionName, accountNumber);

        if (state == null || state.isBlank()) {
            throw new IllegalArgumentException(
                "State cannot be empty."
            );
        }

        this.state = state;
    }

    @Override
    public void display() {
        System.out.println("Domestic Division");
        System.out.println("Division Name: " + getDivisionName());
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("State: " + this.state);
    }
}
