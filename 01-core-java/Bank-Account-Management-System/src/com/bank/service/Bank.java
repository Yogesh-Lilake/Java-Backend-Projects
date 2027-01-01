package com.bank.service;

import com.bank.exception.*;
import com.bank.model.AccountType;
import com.bank.model.BankAccount;
import com.bank.model.Transaction;
import com.bank.model.TransactionType;
import com.bank.util.FileManager;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Provides the main banking business logic and manages bank accounts and financial transactions.
 *
 * <p>This class handles:
 *      account creation,
 *      account lookup,
 *      deposits,
 *      withdrawals,
 *      money transfers,
 *      balance inquiries,
 *      account details,
 *      transaction history
 * </p>
 *
 * <p>Account information is maintained in a {@link HashMap}, while transaction records are maintained in an {@link ArrayList}.</p>
 *
 * <p>The {@link FileManager} is used to load and persist data.</p>
 *
 * <p>Public banking operations that modify or access shared state are synchronized to prevent concurrent access to the in-memory banking data through this instance.</p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class Bank {

    /** Stores bank accounts using account numbers as keys. */
    private final Map<String, BankAccount> accountMap;

    /** Stores all banking transactions. */
    private final ArrayList<Transaction> transactionsList;

    /** Handles loading and saving bank data to files. */
    private final FileManager fileManager;

    /** Stores the next account number to be assigned. */
    private long nextAccountNumber;

    /**
     * Creates a Bank instance and loads previously saved banking data.
     *
     * <p>Initializes the account map and transaction list, loads existing records, and determines the next available account number.</p>
     *
     * @param fileManager FileManager instance used for data persistence
     *
     * @throws IOException if saved banking data cannot be loaded or contains duplicate account numbers
     */
    public Bank(FileManager fileManager) throws IOException {

        this.fileManager = fileManager;

        this.accountMap = new HashMap<>();
        this.transactionsList = new ArrayList<>();

        loadData();
        initializeAccountNumber();
    }

    /**
     * Loads saved accounts and transactions into memory.
     *
     * <p>Account numbers are used as unique keys in the account map.</p>
     *
     * <p>If a duplicate account number is found, loading is stopped.</p>
     *
     * @throws IOException if data cannot be loaded or duplicate account numbers are found
     */
    private void loadData() throws IOException {

        List<BankAccount> savedAccounts = fileManager.loadAccounts();

        List<Transaction> savedTransactions = fileManager.loadTransactions();

        for (BankAccount account : savedAccounts) {
            if (accountMap.putIfAbsent(
                    account.getAccountNumber(), account
            ) != null) {
                throw new IOException("Duplicate account number!");
            }
        }

        transactionsList.addAll(savedTransactions);
    }

    /**
     * Determines the next account number using the existing accounts.
     *
     * <p>The account numbering starts from 1000. The highest existing numeric account number is identified, and the next number is assigned by incrementing it.</p>
     *
     * <p>Account numbers that cannot be parsed as long values are ignored while determining the next number.</p>
     *
     * @throws IOException if the method cannot initialize account numbering
     */
    private void initializeAccountNumber() throws IOException {

        nextAccountNumber = 1000;

        for (String accountNumber : accountMap.keySet()) {

            try {
                long number = Long.parseLong(accountNumber);

                nextAccountNumber = Math.max(nextAccountNumber, number);
            } catch (NumberFormatException ignored) {

            }

        }

        nextAccountNumber++;
    }

    /**
     * Creates a new bank account.
     *
     * <p>Validates the account holder name, account type, and initial balance. </p>
     * <p>A unique account number is generated and assigned to the new account.</p>
     *
     * <p>If saving the new account fails, the account is removed from the in-memory map to roll back the operation.</p>
     *
     * @param holderName name of the account holder
     * @param accountType type of bank account to create
     * @param initialBalance initial amount deposited into the account
     *
     * @return the newly created bank account
     *
     * @throws InvalidNameException if the account holder name is invalid
     * @throws DuplicateAccountException if the generated account number already exists
     * @throws IOException if account data cannot be saved
     * @throws IllegalArgumentException if the account type or initial balance is invalid
     */
    public synchronized BankAccount createAccount(String holderName, AccountType accountType, BigDecimal initialBalance) throws InvalidNameException, DuplicateAccountException, IOException {

        if (holderName == null || holderName.isBlank()) {
            throw new IllegalArgumentException("Account holder name cannot be null or empty");
        }

        if (!isValidName(holderName)) {

            throw new InvalidNameException(
                    "Account holder name must contain only letters and single spaces."
            );
        }

        if (accountType == null) {
            throw new IllegalArgumentException("Account type cannot be null");
        }

        if (initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Initial balance cannot be null or less than zero");
        }

        String accountNumber = String.valueOf(nextAccountNumber);

        if (accountMap.containsKey(accountNumber)) {
            throw new DuplicateAccountException("Account already exists!");
        }

        BankAccount account = new BankAccount(accountNumber, holderName, accountType, initialBalance);

        accountMap.put(accountNumber, account);

        try {
            saveData();
            nextAccountNumber++;

            return account;
        } catch (IOException exception) {
            accountMap.remove(accountNumber);
            throw exception;
        }

    }

    /**
     * Finds a bank account using its account number.
     *
     * @param accountNumber account number of the account to find
     *
     * @return the matching bank account
     *
     * @throws AccountNotFoundException if no account exists with the supplied account number
     */
    public synchronized BankAccount findAccount(String accountNumber) throws AccountNotFoundException {

        BankAccount account = accountMap.get(accountNumber);

        if (account == null) {
            throw new AccountNotFoundException("Account not found! " + accountNumber);
        }

        return account;
    }

    /**
     * Deposits money into the specified bank account.
     *
     * <p>Validates the amount, updates the account balance, creates a deposit transaction, and saves the updated data.</p>
     *
     * <p>If saving fails, the deposit is rolled back and the transaction is removed from the in-memory transaction list.</p>
     *
     * @param accountNumber account number receiving the deposit
     * @param amount amount to deposit
     *
     * @return the created deposit transaction
     *
     * @throws AccountNotFoundException if the specified account does not exist
     * @throws InvalidAmountException if the amount is null, zero, or negative
     * @throws IOException if the updated banking data cannot be saved
     */
    public synchronized Transaction deposit(String accountNumber, BigDecimal amount) throws AccountNotFoundException, InvalidAmountException, IOException {

        BankAccount account = findAccount(accountNumber);

        validateAmount(amount);

        account.deposit(amount);

        Transaction transaction = new Transaction(
                generateTransactionID(),
                TransactionType.DEPOSIT,
                "",
                accountNumber,
                amount,
                LocalDateTime.now(),
                "Money deposited"
        );

        transactionsList.add(transaction);

        try {
            saveData();
            return transaction;
        } catch (IOException exception) {
            // Rollback the in-memory operation
            try {
                account.withdraw(amount);
            } catch (Exception rollbackException) {
                exception.addSuppressed(rollbackException);
            }

            transactionsList.remove(transaction);
            throw exception;
        }
    }

    /**
     * Withdraws money from the specified bank account.
     *
     * <p>Validates the amount and checks whether the account has sufficient balance before completing the withdrawal.</p>
     *
     * <p>If saving fails, the withdrawn amount is deposited back into the account and the transaction is removed from memory.</p>
     *
     * @param accountNumber account number from which money is withdrawn
     * @param amount amount to withdraw
     *
     * @return the created withdrawal transaction
     *
     * @throws AccountNotFoundException if the specified account does not exist
     * @throws InvalidAmountException if the amount is null, zero, or negative
     * @throws InsufficientBalanceException if the account has insufficient funds
     * @throws IOException if the updated banking data cannot be saved
     */
    public synchronized Transaction withdraw(String accountNumber, BigDecimal amount) throws AccountNotFoundException, InvalidAmountException, InsufficientBalanceException, IOException {

        BankAccount account = findAccount(accountNumber);

        validateAmount(amount);

        account.withdraw(amount);

        Transaction transaction = new Transaction(
                generateTransactionID(),
                TransactionType.WITHDRAW,
                accountNumber,
                "",
                amount,
                LocalDateTime.now(),
                "Money withdraw"
        );

        transactionsList.add(transaction);

        try {
            saveData();
            return transaction;
        } catch (IOException exception) {

            // Rollback the in-memory operation
            try {
                account.deposit(amount);
            } catch (Exception rollbackException) {
                exception.addSuppressed(rollbackException);
            }

            transactionsList.remove(transaction);
            throw exception;
        }
    }

    /**
     * Transfers money from one bank account to another.
     *
     * <p>Checks that the sender and receiver are different accounts, verifies that both accounts exist, validates the amount, and checks the sender's available balance.</p>
     *
     * <p>After the transfer, a single transaction record is created containing both the sender and receiver account numbers.</p>
     *
     * <p>If saving fails, both account balances are restored and the transaction is removed from the in-memory transaction list.</p>
     *
     * @param senderAccountNumber account number sending the money
     * @param receiverAccountNumber account number receiving the money
     * @param amount amount to transfer
     *
     * @return the created transfer transaction
     *
     * @throws AccountNotFoundException if either account does not exist
     * @throws InvalidAmountException if the amount is null, zero, or negative
     * @throws InvalidTransferException if the sender and receiver are the same
     * @throws InsufficientBalanceException if the sender has insufficient funds
     * @throws IOException if the updated banking data cannot be saved
     */
    public synchronized Transaction transfer(String senderAccountNumber, String receiverAccountNumber, BigDecimal amount) throws AccountNotFoundException, InvalidAmountException, InvalidTransferException, InsufficientBalanceException, IOException {

        if (senderAccountNumber.equals(receiverAccountNumber)) {
            throw new InvalidTransferException("Sender account and receiver account must be different!");
        }

        BankAccount sender = findAccount(senderAccountNumber);
        BankAccount receiver = findAccount(receiverAccountNumber);

        validateAmount(amount);

        // Validate before modifying either account
        if (sender.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException("Insufficient balance in sender account.");
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        Transaction transaction = new Transaction(
                generateTransactionID(),
                TransactionType.TRANSFER,
                senderAccountNumber,
                receiverAccountNumber,
                amount,
                LocalDateTime.now(),
                "Money transferred"
        );

        transactionsList.add(transaction);

        try {
             saveData();
             return transaction;
        } catch (IOException exception) {

            // Rollback the in-memory operation
            try {
                sender.deposit(amount);
                receiver.withdraw(amount);
            } catch (Exception rollbackeException) {
                exception.addSuppressed(rollbackeException);
            }

            transactionsList.remove(transaction);
            throw exception;
        }
    }

    /**
     * Retrieves the current balance of a bank account.
     *
     * @param accountNumber account number whose balance is requested
     *
     * @return current account balance
     *
     * @throws AccountNotFoundException if the specified account does not exist
     */
    public synchronized BigDecimal checkBalance(String accountNumber) throws AccountNotFoundException {

        BankAccount account = findAccount(accountNumber);

        return account.getBalance();

    }

    /**
     * Retrieves the details of a bank account.
     *
     * @param accountNumber account number whose details are requested
     *
     * @return the matching BankAccount object
     *
     * @throws AccountNotFoundException if the specified account does not exist
     */
    public synchronized BankAccount getAccountDetails(String accountNumber) throws AccountNotFoundException {

        return findAccount(accountNumber);
    }

    /**
     * Retrieves all bank accounts currently stored in memory.
     *
     * <p>A new list is returned so that callers cannot directly modify the internal account map through the returned collection.</p>
     *
     * @return a new list containing all bank accounts
     */
    public synchronized List<BankAccount> getAllAccounts() {
        return new ArrayList<>(accountMap.values());
    }

    /**
     * Retrieves the transaction history for a specified bank account.
     *
     * <p>Transactions are included when the specified account is either the sender or the receiver. The returned history is sorted by transaction timestamp in ascending order.</p>
     *
     * @param accountNumber account number whose transaction history is requested
     *
     * @return a list of transactions associated with the account
     *
     * @throws AccountNotFoundException if the specified account does not exist
     */
    public synchronized List<Transaction> getTransactionsHistory(String accountNumber) throws AccountNotFoundException {

        findAccount(accountNumber);

        List<Transaction> history = new ArrayList<>();

        for (Transaction transaction : transactionsList) {

            boolean isSender = transaction.getFromAccountNumber().equals(accountNumber);

            boolean isReceiver = transaction.getToAccountNumber().equals(accountNumber);

            if (isSender || isReceiver) {
                history.add(transaction);
            }
        }

        history.sort(Comparator.comparing(Transaction::getTimestamp));

        return history;
    }

    /**
     * Validates an account holder's name using the required name format.
     *
     * <p>The name must contain English letters only, with single spaces allowed between words.</p>
     *
     * @param name account holder name to validate
     *
     * @return {@code true} if the name follows the required format; otherwise {@code false}
     */
    private boolean isValidName(String name) {

        String nameRegex = "^[A-Za-z]+( [A-Za-z]+)*$";

        return name != null && name.matches(nameRegex);
    }

    /**
     * Saves the current account and transaction data.
     *
     * <p>The internal collections are copied into new lists before being passed to the FileManager.</p>
     *
     * @throws IOException if the banking data cannot be saved
     */
    private void saveData() throws IOException {

        fileManager.saveAll(
                new ArrayList<>(accountMap.values()),
                new ArrayList<>(transactionsList)
        );
    }

    /**
     * Validates a monetary amount.
     *
     * @param amount amount that needs to be validated
     *
     * @throws InvalidAmountException if the amount is null, zero, or negative
     */
    private void validateAmount(BigDecimal amount) throws InvalidAmountException {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero!");
        }
    }

    /**
     * Generates a unique transaction identifier using a UUID.
     *
     * @return a transaction ID prefixed with {@code TID-}
     */
    private String generateTransactionID() {
        return "TID-" + UUID.randomUUID();
    }
}
