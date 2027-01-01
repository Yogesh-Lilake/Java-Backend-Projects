package com.bank.model;

/**
 * Defines the available types of banking transactions supported by the Bank Account Management System.
 *
 * <p>and helps identify the operation performed on a bank account.</p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public enum TransactionType {

    /** Represents a money deposit into a bank account.*/
    DEPOSIT,

    /** Represents a money withdrawn from a bank account.*/
    WITHDRAW,

    /** Represents money transferred between two bank accounts.*/
    TRANSFER
}
