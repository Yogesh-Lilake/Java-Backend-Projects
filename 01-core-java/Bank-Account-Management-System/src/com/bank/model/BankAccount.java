package com.bank.model;

import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidAmountException;

import java.math.BigDecimal;

/**
 * Represents a bank account containing:
 *      account holder information,
 *      account type,
 *      account number,
 *      current balance.
 *
 * <p>money while maintaining account balance validation.</p>
 *
 * <p>accurate monetary calculations.</p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class BankAccount {

    /** Unique identifier assigned to the bank account. */
    private final String accountNumber;

    /** Name of the person who owns the account. */
    private final String accountHolderName;

    /** Type of bank account, such as SAVINGS or CURRENT.*/
    private final AccountType accountType;

    /** Current available balance in the account.*/
    private BigDecimal balance;

    /**
     * Creates a new bank account with the specified account details and initial balance.
     *
     * @param accountNumber unique account number
     * @param accountHolderName name of the account holder
     * @param accountType type of bank account
     * @param initialBalance starting balance of the account
     *
     * @throws IllegalArgumentException if the account number or holder name is null or blank, account type is null, or initial balance is null, zero or negative.
     */
    public BankAccount(String accountNumber, String accountHolderName, AccountType accountType, BigDecimal initialBalance) {

        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty!");
        }

        if (accountHolderName == null || accountHolderName.isBlank()) {
            throw new IllegalArgumentException("Account holder name cannot be empty!");
        }

        if (accountType == null) {
            throw new IllegalArgumentException("Invalid account type!");
        }

        if (initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Initial balance cannot be zero or negative!");
        }

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName.trim();
        this.accountType = accountType;
        this.balance = initialBalance;

    }

    /**
     * Returns the unique account number.
     *
     * @return account number
     */
    public String getAccountNumber() {
        return accountNumber;
    }

    /**
     * Returns the account holder's name.
     *
     * @return account holder name
     */
    public String getAccountHolderName() {
        return accountHolderName;
    }

    /**
     * Returns the account type of bank.
     *
     * @return account type
     */
    public AccountType getAccountType() {
        return accountType;
    }

    /**
     * Returns the current available account balance.
     *
     * @return current account balance
     */
    public BigDecimal getBalance() {
        return balance;
    }

    /**
     * Deposit the specified amount into bank account.
     *
     * <p>only if the amount is valid.</p>
     *
     * @param amount amount to deposit
     * @throws InvalidAmountException if the amount is null, zero or negative
     */
    public void deposit(BigDecimal amount) throws InvalidAmountException {

        validateAmount(amount);

        balance = balance.add(amount);
    }

    /**
     * Withdraw the specified amount into bank account.
     *
     * <p>only if the amount is valid.</p>
     *
     * @param amount amount to withdraw
     * @throws InvalidAmountException if the amount is null, zero or negative
     * @throws InsufficientBalanceException if the account balance less than the withdrawal amount
     */
    public void withdraw(BigDecimal amount) throws InvalidAmountException, InsufficientBalanceException {

        validateAmount(amount);

        if (balance.compareTo(amount) < 0) {
            throw new InsufficientBalanceException("Insufficient balance!");
        }

        balance = balance.subtract(amount);
    }

    /**
     * Validates whether the specified transaction amount is positive.
     *
     * @param amount amount to validate
     * @throws InvalidAmountException if the amount is null, zero or negative
     */
    private void validateAmount(BigDecimal amount) throws InvalidAmountException {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero!");
        }
    }

    /**
     * Returns a formatted string containing the bank account details.
     *
     * @return formatted account information
     */
    @Override
    public String toString() {
        return "Account Details: " + "\n" +
                "Account Number: " + accountNumber + "\n" +
                "Account Holder: " + accountHolderName + "\n" +
                "Account Type: " + accountType + "\n" +
                "Balance: " + balance;
    }
}
