/*
 * Drew Byford
 * CSD-402 Java for Programmers
 * Module 10 - UseDivision
 * December 13, 2026
 *
 * Tests the domestic and international division
 * classes by creating and displaying four divisions.
 */

public class UseDivision {

    public static void main(String[] args) {

        InternationalDivision international1 =
            new InternationalDivision(
                "Canadian Operations", 1001, "Canada", "English"
            );

        InternationalDivision international2 =
            new InternationalDivision(
                "Mexico Operations", 1002, "Mexico", "Spanish"
            );

        DomesticDivision domestic1 =
            new DomesticDivision(
                "Southern Operations", 2001, "Arkansas"
            );

        DomesticDivision domestic2 =
            new DomesticDivision(
                "Gulf Coast Operations", 2002, "Texas"
            );

        System.out.println("Company Divisions");
        System.out.println("-------------------------");

        international1.display();
        System.out.println();

        international2.display();
        System.out.println();

        domestic1.display();
        System.out.println();

        domestic2.display();
    }
}
