
/*
 * Drew Byford
 * CSD-402 Java for Programmers
 * Module 8 - ArrayList Test
 * November 28, 2026
 *
 * Accepts integers from the user and finds the
 * largest value stored in an ArrayList.
 */

import java.util.ArrayList;
import java.util.Scanner;

public class ByfordArrayListTest {

    public static Integer max(ArrayList list) {

        if (list.isEmpty()) {
            return 0;
        }

        Integer largest = (Integer) list.get(0);

        for (int i = 1; i < list.size(); i++) {
            Integer number = (Integer) list.get(i);

            if (number > largest) {
                largest = number;
            }
        }

        return largest;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers. Enter 0 to finish.");

        // Collect numbers until the user enters zero.
        while (true) {
            System.out.print("Enter an integer: ");

            if (!input.hasNext()) {
                break;
            }

            if (!input.hasNextInt()) {
                System.out.println("Invalid input. Enter an integer.");
                input.next();
                continue;
            }

            int number = input.nextInt();
            numbers.add(number);

            if (number == 0) {
                break;
            }
        }

        System.out.println("\nNumbers entered: " + numbers);
        System.out.println("Largest value: " + max(numbers));

        // Test the method with an empty list.
        ArrayList<Integer> emptyList = new ArrayList<>();
        System.out.println("\nEmpty list test: " + max(emptyList));

        // Test the method with negative numbers.
        ArrayList<Integer> negativeList = new ArrayList<>();
        negativeList.add(-10);
        negativeList.add(-3);
        negativeList.add(-25);

        System.out.println("Negative list test: " + max(negativeList));

        input.close();
    }
}
