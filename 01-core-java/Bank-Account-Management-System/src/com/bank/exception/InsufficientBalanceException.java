package com.bank.exception;

/**
 * Exception thrown when an account does not have sufficient funds to complete a requested transaction.
 *
 * <p>This exception is used during withdrawals and money transfers when the requested amount is greater than the available balance.</p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class InsufficientBalanceException extends Exception {

    /**
     * Constructs an InsufficientBalanceException with the specified detail message.
     *
     * @param message description explaining why the available balance is insufficient
     */
    public InsufficientBalanceException(String message) {
        super(message);
    }

}
