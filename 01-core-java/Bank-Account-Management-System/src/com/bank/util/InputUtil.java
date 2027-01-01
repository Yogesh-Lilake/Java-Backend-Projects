package com.bank.util;

import com.bank.model.AccountType;

import com.bank.exception.InvalidNameException;
import java.math.BigDecimal;
import java.util.Scanner;

/**
 * Provides reusable methods for reading and validating user input.
 *
 * <p>This utility class handles console input for integers, strings, account types, monetary values and account holder names.</p>
 *
 * <p>All methods are static, so objects of this class are not required to use its functionality.</p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class InputUtil {

    /**
     * Reads a positive integer from th user.
     *
     * <p>The method repeatedly asks for input until the user enters a valid integer greater than zero.</p>
     *
     * @param scanner Scanner object used to read console input
     * @param message message displayed before reading input
     *
     * @return the validated positive integers
     */
    public static int readInteger(Scanner scanner, String message) {

        while (true) {
            System.out.print(message);

            try {
                int value = Integer.parseInt(scanner.nextLine().trim());

                if (value <= 0) {
                    System.out.println("Please enter a positive integer");
                    continue;
                }

                return value;
            } catch (NumberFormatException numberFormatException) {
                System.out.println("Invalid input! Enter a integer.");
            }
        }

    }

    /**
     * Reads a non-empty string from the user.
     *
     * <p>Leading and trailing whitespace is removed before validation.</p>
     *
     * @param scanner Scanner object used to read console input
     * @param message message displayed before reading input
     *
     * @return the trimmed string entered by the user
     *
     * @throws IllegalArgumentException if the entered string is empty
     */
    public static String readString(Scanner scanner, String message) {

        System.out.print(message);

        String value = scanner.nextLine().trim();

        if (!value.isBlank()) {
            return value;
        }

        throw new IllegalArgumentException("cannot be empty!");
    }

    /**
     * Reads and validates a bank account type.
     *
     * <p>The available account types are displayed before the user enters a value.</p>
     *
     * <p>The entered value is converted to uppercase and matched against the {@link AccountType} enum constants.</p>
     *
     * @param scanner Scanner object used to read console input
     * @param message message displayed before reading input
     *
     * @return the selected account type
     *
     * @throws IllegalArgumentException if the entered account type does not match an enum constant
     */
    public static AccountType readAccountType(Scanner scanner, String message) {

        System.out.println("Available Accounts types: ");

        for (AccountType accountType : AccountType.values()) {
            System.out.print(accountType + ", ");
        }
        System.out.println();
        System.out.print(message);

        try {
            String value = scanner.nextLine().trim().toUpperCase();

            return AccountType.valueOf(value);
        } catch (IllegalArgumentException illegalArgumentException) {

            throw new IllegalArgumentException("Please enter a valid account type.");
        }

    }

    /**
     * Reads a decimal number from the user.
     *
     * <p>The entered value is converted into a {@link BigDecimal}, which is suitable for representing monetary values without the usual floating-point precision issues.</p>
     *
     * @param scanner Scanner object used to read console input
     * @param message message displayed before reading input
     *
     * @return the entered value as a BigDecimal
     *
     * @throws IllegalArgumentException if the entered value cannot be converted into a BigDecimal
     */
    public static BigDecimal readBigDecimal(Scanner scanner, String message) {

        System.out.print(message);

        try {
            String value = scanner.nextLine().trim();

            return new BigDecimal(value);
        } catch (IllegalArgumentException illegalArgumentException) {

            throw new IllegalArgumentException("Please enter a number.");

        }
    }

    /**
     * Reads and validates an account holder's name.
     *
     * <p>The name must contain English letters only, with single spaces allowed between words.</p>
     *
     * @param scanner Scanner object used to read console input
     * @param message message displayed before reading input
     *
     * @return the validated and trimmed account holder name
     *
     * @throws InvalidNameException if the entered name does not follow the required name format
     */
    public static String readName(Scanner scanner, String message) throws InvalidNameException {
        System.out.print(message);

        String value = scanner.nextLine().trim();

        if (nameValidation(value)) {
            return value;
        }

        throw new InvalidNameException(" only letters and single spaces between name are allowed.");
    }

    /**
     * Checks whether a name follows the required name format.
     *
     * <p>The regular expression allows one or more English letters in each word and exactly one space between words.</p>
     *
     * @param name name that needs to be validated
     *
     * @return {@code true} if the name matches the required format; otherwise {@code false}
     */
    public static boolean nameValidation(String name) {

        String nameRegex = "^[A-Za-z]+( [A-Za-z]+)*$";

        return name != null && name.matches(nameRegex);
    }
}
