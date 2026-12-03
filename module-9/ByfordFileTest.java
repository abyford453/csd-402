/*
 * Drew Byford
 * CSD-402 Java for Programmers
 * Module 9 - File Operations
 * December 3, 2026
 *
 * Creates or opens a file, adds ten random integers,
 * and reads the contents back to the user.
 */

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class ByfordFileTest {

    public static void main(String[] args) {

        File file = new File("data.file");
        Random random = new Random();

        try {
            if (file.createNewFile()) {
                System.out.println("New file created.");
            } else {
                System.out.println("Existing file found.");
            }

            // Append ten random numbers to the file.
            try (PrintWriter output =
                    new PrintWriter(new FileWriter(file, true))) {

                if (file.length() > 0) {
                    output.print(" ");
                }

                for (int i = 0; i < 10; i++) {
                    int number = random.nextInt(100) + 1;

                    if (i > 0) {
                        output.print(" ");
                    }

                    output.print(number);
                }

                if (output.checkError()) {
                    throw new IOException("Unable to write to file.");
                }
            }

            System.out.println("Ten random numbers added.");
            System.out.println("\nContents of data.file:");

            // Reopen the file and display its contents.
            try (Scanner input = new Scanner(file)) {

                while (input.hasNextInt()) {
                    System.out.print(input.nextInt() + " ");
                }

                System.out.println();
            }

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
