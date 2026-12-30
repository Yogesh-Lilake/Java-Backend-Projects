package com.studentmanagement.util;

import java.util.Scanner;

/**
 * Provides reusable utility methods for reading and validating user input.
 *
 * <p>without creating an InputUtil object.</p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class InputUtil {

    /**
     * Reads a positive integer from the user.
     *
     * @param sc Scanner object used to read input
     * @param message prompt message displayed to the user
     * @return valid positive integer
     */
    public static int readInt(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            try {
                int value = Integer.parseInt(sc.nextLine().trim());

                if (value <= 0) {
                    System.out.println("Please enter a positive number.");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Enter an integer.");
            }
        }
    }

    /**
     * Reads a finite decimal number from the user.
     *
     * @param sc Scanner object used to read input
     * @param message prompt message displayed to the user
     * @return valid finite decimal number
     */
    public static double readDouble(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            try {
                double value = Double.parseDouble(sc.nextLine().trim());

                if (!Double.isFinite(value)) {
                    System.out.println("Please enter a valid number.");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Enter a number.");
            }
        }
    }

    /**
     * Reads and validates student marks.
     *
     * @param sc Scanner object used to read input
     * @param message prompt message displayed to the user
     * @return valid marks between 0 and 100
     */
    public static double readMarks(Scanner sc, String message) {

        while (true) {

            double marks = readDouble(sc, message);

            if (marks >= 0 && marks <= 100) {
                return marks;
            }

            System.out.println("Marks must be between 0 and 100.");
        }
    }

    /**
     * Reads a non-empty string from the user.
     *
     * @param sc Scanner object used to read input
     * @param message prompt message displayed to the user
     * @return non-empty trimmed string
     */
    public static String readString(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty.");
        }
    }

    /**
     * Read and validates a student's name.
     *
     * @param sc Scanner object used to read input
     * @param message prompt message displayed to the user
     * @return A valid student name containing only letters and single spaces.
     */
    public static String readName(Scanner sc, String message) {

        while (true) {
            System.out.println(message);

            String name = sc.nextLine().trim();

            if (nameValidation(name)) {
                return name;
            }

            System.out.println("Invalid name! Name must contain only letters and spaces.");
        }
    }

    /**
     * Validates a student name using a basic regular expression.
     *
     * @param name used to read input
     * @return true if valid name; otherwise false
     */
    public static boolean nameValidation(String name) {
        String nameRegex = "^[A-Za-z]+( [A-Za-z]+)*$";

        if (name.matches(nameRegex)) {
            return true;
        }

        return false;
    }

    /**
     * Reads and validates an email address using a basic regular expression.
     *
     * <p>and domain extension.</p>
     *
     * @param sc Scanner object used to read input
     * @param message prompt message displayed to the user
     * @return email address matching the basic validation pattern
     */
    public static String readEmail(Scanner sc, String message) {

        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        while (true) {

            System.out.print(message);

            String email = sc.nextLine().trim();

            if (email.isEmpty()) {
                System.out.println("Email cannot be empty!");
            } else if (!email.matches(emailRegex)) {
                System.out.println("Invalid email format! Please try again.");
            } else {
                return email;
            }
        }
    }
}