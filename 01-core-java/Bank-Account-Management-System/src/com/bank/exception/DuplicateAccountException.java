package com.bank.exception;

/**
 * Exception thrown when an account creation request results in an account number that already exists.
 *
 * <p>This exception helps maintain unique account numbers within the banking system.</p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class DuplicateAccountException extends Exception {

    /**
     * Constructs a DuplicateAccountException with the specified detail message.
     *
     * @param message description explaining why the account is considered duplicate
     */
    public DuplicateAccountException(String message) {
        super(message);
    }

}
