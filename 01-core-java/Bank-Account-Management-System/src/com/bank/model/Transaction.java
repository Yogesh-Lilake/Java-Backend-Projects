package com.bank.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Represents a banking transaction performed on one or more accounts.
 *
 * <p>Each transaction maintains its:
 *      unique identifier,
 *      transaction type,
 *      account information,
 *      amount,
 *      timestamp,
 *      description
 * </p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class Transaction {

    /** Unique identifier assigned to the transaction. */
    private final String transactionID;

    /** Type of transaction performed. */
    private final TransactionType transactionType;

    /** Account number from which money is withdrawn or transferred. */
    private final String fromAccountNumber;

    /** Account number to which money is deposited or transferred. */
    private final String toAccountNumber;

    /** Monetary amount involved in the transaction. */
    private final BigDecimal amount;

    /** Date and Time when the transaction was performed. */
    private final LocalDateTime timestamp;

    /** Additional information describing the transaction. */
    private final String description;

    /**
     * Creates a transaction with the specified transaction details.
     *
     * <p>amount, timestamp and account number according to the transaction type.</p>
     *
     * @param transactionID unique transaction identifier
     * @param transactionType type of transaction
     * @param fromAccountNumber sender or source account number
     * @param toAccountNumber receiver or destination account number
     * @param amount transaction amount
     * @param timestamp date and time of the transaction
     * @param description additional transaction information
     *
     * @throws IllegalArgumentException if the transaction ID is null or blank, transaction type is null, amount is null or zero or negative, timestamp is null, or required account information is invalid
     */
    public Transaction(String transactionID, TransactionType transactionType, String fromAccountNumber, String toAccountNumber, BigDecimal amount, LocalDateTime timestamp, String description) {

        if (transactionID == null || transactionID.isBlank()) {
            throw new IllegalArgumentException("Transaction ID cannot be null or empty!");
        }

        if (transactionType == null) {
            throw new IllegalArgumentException("Transaction type cannot be null!");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount cannot be zero or negative!");
        }

        if (timestamp == null) {
            throw new IllegalArgumentException("Timestamp cannot be null!");
        }

        if (transactionType == TransactionType.TRANSFER) {

            if (isBlank(fromAccountNumber) || isBlank(toAccountNumber)) {
                throw new IllegalArgumentException("Transfer requires sender and receiver accounts.");
            }

            if (fromAccountNumber.equals(toAccountNumber)) {
                throw new IllegalArgumentException("Sender and Receiver accounts cannot be the same!");
            }

        } else if (transactionType == TransactionType.DEPOSIT) {

            if (isBlank(toAccountNumber)) {
                throw new IllegalArgumentException("Deposit requires a receiver account!");
            }

        } else if (transactionType == TransactionType.WITHDRAW) {

            if (isBlank(fromAccountNumber)) {
                throw new IllegalArgumentException("Withdraw requires sender account!");
            }

        }

        this.transactionID = transactionID;
        this.transactionType = transactionType;
        this.fromAccountNumber = normalize(fromAccountNumber);
        this.toAccountNumber = normalize(toAccountNumber);
        this.amount = amount;
        this.timestamp = timestamp;
        this.description = description == null ? "" : description;

    }

    /**
     * Checks whether the specified string is null or blank.
     *
     * @param value string value to validate
     * @return true if the value is null or blank; otherwise false
     */
    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    /**
     * Normalizes a null string value to an empty string.
     *
     * @param value string value to normalize
     * @return empty string if the value is null; otherwise the original value
     */
    private String normalize(String value) {
        return value == null ? "" : value;
    }

    /**
     * Returns the unique transaction identifier.
     *
     * @return transaction ID
     */
    public String getTransactionID() {
        return transactionID;
    }

    /**
     * Returns the source or sender account number.
     *
     * @return transaction type
     */
    public TransactionType getTransactionType() {
        return transactionType;
    }

    /**
     * Returns the source or sender account number.
     *
     * @return source account number, or an empty string if not applicable
     */
    public String getFromAccountNumber() {
        return fromAccountNumber;
    }

    /**
     * Returns the destination or receiver account number.
     *
     * @return destination account number, or an empty string if not applicable
     */
    public String getToAccountNumber() {
        return toAccountNumber;
    }

    /**
     * Returns the amount involved in the transaction.
     *
     * @return transaction amount
     */
    public BigDecimal getAmount() {
        return amount;
    }

    /**
     * Returns the date and time when the transaction was performed.
     *
     * @return transaction timestamp
     */
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    /**
     * Returns the transaction description.
     *
     * @return description to account number, or an empty string if not applicable
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns a formatted string containing the transaction details.
     *
     * @return formatted transaction information
     */
    @Override
    public String toString() {
        return "Transaction{" +
                "transactionID=" + transactionID +
                "transactionType='" + transactionType + '\n' +
                "fromAccountNumber='" + fromAccountNumber + '\n' +
                "toAccountNumber='" + toAccountNumber + '\n' +
                "amount='" + amount + '\n' +
                "timestamp=" + timestamp + '\n' +
                "description='" + description +
                '}';
    }
}
