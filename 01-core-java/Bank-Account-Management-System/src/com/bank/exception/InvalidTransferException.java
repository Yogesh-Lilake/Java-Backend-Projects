package com.bank.exception;

/**
 * Exception thrown when a money transfer request is invalid.
 *
 * <p>This exception is used when a transfer violates the banking rules, such as attempting to transfer money between the same sender and receiver account.</p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class InvalidTransferException extends Exception {

    /**
     * Constructs an InvalidTransferException with the specified detail message.
     *
     * @param message description explaining why the transfer is invalid
     */
    public InvalidTransferException(String message) {
        super(message);
    }
}
