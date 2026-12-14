/*
 * Drew Byford
 * CSD-402 Java for Programmers
 * Module 10 - International Division
 * December 13, 2026
 *
 * Represents a division located outside the
 * United States.
 */

public class InternationalDivision extends Division {

    private String country;
    private String language;

    public InternationalDivision(String divisionName,
            int accountNumber, String country, String language) {

        super(divisionName, accountNumber);

        if (country == null || country.isBlank()) {
            throw new IllegalArgumentException(
                "Country cannot be empty."
            );
        }

        if (language == null || language.isBlank()) {
            throw new IllegalArgumentException(
                "Language cannot be empty."
            );
        }

        this.country = country;
        this.language = language;
    }

    @Override
    public void display() {
        System.out.println("International Division");
        System.out.println("Division Name: " + getDivisionName());
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Country: " + this.country);
        System.out.println("Language: " + this.language);
    }
}
