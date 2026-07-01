/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/

import java.util.Scanner;
import java.util.Properties;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Example 1: Printing to console
        System.out.println("=== Java System Class Demo ===");

        // Example 2: Reading input
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Hello, " + name + "!");

        // Example 3: Measuring execution time
        long startTime = System.nanoTime();
        // Simulate some work
        for (int i = 0; i < 1_000_000; i++) {
            Math.sqrt(i);
        }
        long endTime = System.nanoTime();
        System.out.println("Execution time: " + (endTime - startTime) + " nanoseconds");

        // Example 4: Accessing system properties
        System.out.println("\n=== System Properties ===");
        Properties props = System.getProperties();
        props.forEach((key, value) -> {
            System.out.println(key + ": " + value);
        });

        // Example 5: Environment variables
        System.out.println("\n=== Environment Variables ===");
        System.getenv().forEach((key, value) -> {
            System.out.println(key + ": " + value);
        });

        // Example 6: Exiting the program
        System.out.println("\nExiting program...");
        scanner.close();
        System.exit(0); // Exit with status code 0 (normal termination)
    }
}