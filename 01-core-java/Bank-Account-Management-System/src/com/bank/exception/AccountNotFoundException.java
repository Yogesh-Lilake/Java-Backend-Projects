package com.bank.exception;

/**
 * Exception thrown when the requested bank account cannot be found.
 *
 * <p>This exception is used when an operation attempts to access an account number that does not exist in the banking system.</p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class AccountNotFoundException extends Exception {

    /**
     * Constructs an AccountNotFoundException with the specified detail message.
     *
     * @param message description explaining which account could not be found
     */
    public AccountNotFoundException(String message) {
        super(message);
    }
}
