/*
 * Drew Byford
 * CSD-402 Java for Programmers
 * Module 9 - Exception Handling
 * December 3, 2026
 *
 * Displays an ArrayList and allows the user to
 * select an element using exception handling.
 */

import java.util.ArrayList;
import java.util.Scanner;

public class ByfordExceptionTest {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<String> items = new ArrayList<>();

        items.add("Computer");
        items.add("Monitor");
        items.add("Keyboard");
        items.add("Mouse");
        items.add("Printer");
        items.add("Router");
        items.add("Switch");
        items.add("Server");
        items.add("Scanner");
        items.add("Laptop");

        System.out.println("Computer Equipment");
        System.out.println("------------------");

        int number = 1;

        // Display each item using a for-each loop.
        for (String item : items) {
            System.out.println(number + ". " + item);
            number++;
        }

        System.out.print("\nWhich item would you like to see again? ");

        try {
            String choice = input.nextLine();

            // Convert the input and use autoboxing.
            Integer selection = Integer.parseInt(choice.trim());

            // Auto-unboxing converts Integer back to int.
            int index = selection - 1;

            System.out.println("Selected item: " + items.get(index));

        } catch (IndexOutOfBoundsException | NumberFormatException e) {
            System.out.println("Exception thrown: Out of Bounds");
        }

        input.close();
    }
}
