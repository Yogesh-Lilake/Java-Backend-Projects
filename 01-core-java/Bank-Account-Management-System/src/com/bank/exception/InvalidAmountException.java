package com.bank.exception;

/**
 * Exception thrown when a monetary amount is invalid.
 *
 * <p>This exception is used when an amount is null, zero, or negative during banking operations such as deposits, withdrawals, or transfers.</p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class InvalidAmountException extends Exception {

    /**
     * Constructs an InvalidAmountException with the specified detail message.
     *
     * @param message description explaining why the amount is invalid
     */
    public InvalidAmountException(String message) {
        super(message);
    }
}
