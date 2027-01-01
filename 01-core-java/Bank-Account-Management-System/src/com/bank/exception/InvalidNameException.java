package com.bank.exception;

/**
 * Exception thrown when an account holder's name does not follow
 * the required naming format.
 *
 * <p>The name validation in this project allows English letters and single spaces between words.</p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class InvalidNameException extends Exception {

    /**
     * Constructs an InvalidNameException with the specified detail message.
     *
     * @param message description explaining why the name is invalid
     */
    public InvalidNameException(String message) {
        super(message);
    }
}
