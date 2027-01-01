package com.bank.util;

import com.bank.model.AccountType;
import com.bank.model.BankAccount;
import com.bank.model.Transaction;
import com.bank.model.TransactionType;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

/**
 * Manages file-based storage for bank account and transaction.
 *
 * <p>This class is responsible for creating the data directory and required files, loading saved records and saving account and transaction data.
 * Account holder names, account numbers and selected text fields are Base64-encoded before being written to files.</p>
 *
 * <p>Account records are stored in {@code accounts.txt}, while transaction records are stored in {@code transaction.txt}</p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class FileManager {

    /** Path of the file used to store bank account records. */
    private final Path accountsFilePath;

    /** Path of the file used to store bank transaction records. */
    private final Path transactionFilePath;

    /**
     * Creates a FileManager using the specified data directory.
     *
     * <p>The required file paths are created relative to the supplied directory.</p>
     *
     * <p>The actual directory and files are created when {@link #initializeFiles()} is called.</p>
     *
     * @param dataDirectory name or path of the directory used for storing data
     */
    public FileManager(String dataDirectory) {

        Path directory = Path.of(dataDirectory);

        this.accountsFilePath = directory.resolve("accounts.txt");
        this.transactionFilePath = directory.resolve("transactions.txt");
    }


    /**
     * Initializes the data directory and required data files.
     *
     * <p>If the directory or either file does not exist, it is created.</p>
     *
     * <p>Existing files are not overwritten.</p>
     *
     * @throws IOException if the directory or files cannot be created
     */
    public void initializeFiles() throws IOException {

        Files.createDirectories(accountsFilePath.getParent());

        if (Files.notExists(accountsFilePath)) {
            Files.createFile(accountsFilePath);
        }

        if (Files.notExists(transactionFilePath)) {
            Files.createFile(transactionFilePath);
        }

    }

    /**
     * Loads all saved bank account from the accounts.txt file.
     *
     * <p>Each non-empty line must contain 4 comma-separated fields:
     *      encoded account number,
     *      encoded account holder name,
     *      account type,
     *      account balance
     * </p>
     *
     * @return a list containing all successfully loaded bank accounts
     *
     * @throws IOException if the file cannot be read or contains invalid account data
     */
    public List<BankAccount> loadAccounts() throws IOException {
        initializeFiles();

        List<BankAccount> accounts = new ArrayList<>();

        List<String> lines = Files.readAllLines(accountsFilePath, StandardCharsets.UTF_8);

        int lineNumber = 0;

        for (String line : lines) {
            lineNumber++;

            if (line.isBlank()) {
                continue;
            }

            try {
                String[] fields = line.split(",", -1);

                if (fields.length != 4) {
                    throw new IllegalArgumentException("Invalid account record! Expected 4 fields");
                }

                String accountNumber = decode(fields[0]);
                String holderName = decode(fields[1]);

                AccountType accountType = AccountType.valueOf(fields[2]);

                BigDecimal balance = new BigDecimal(fields[3]);

                accounts.add(new BankAccount(
                        accountNumber,
                        holderName,
                        accountType,
                        balance
                ));
            } catch (RuntimeException e) {
                throw new IOException("Invalid account data at line! " + lineNumber + ": " + e.getMessage());
            }
        }

        return accounts;
    }

    /**
    * Loads all saved bank transactions from the transaction.txt file.
    *
    * <p>Each non-empty line must contain 7 comma-separated fields:
     *      encoded transaction ID,
     *      transaction type,
     *      encoded sender account number,
     *      encoded receiver account number,
     *      amount,
     *      timestamp,
     *      encoded description
     * </p>
    *
    * @return a list containing all successfully loaded bank transactions
    *
    * @throws IOException if the file cannot be read or contains invalid transaction data
    */
    public List<Transaction> loadTransactions() throws IOException {

        initializeFiles();

        List<Transaction> transactions = new ArrayList<>();

        List<String> lines = Files.readAllLines(transactionFilePath, StandardCharsets.UTF_8);

        int lineNumber = 0;

        for (String line : lines) {
            lineNumber++;

            if (line.isBlank()) {
                continue;
            }

            try {

                String[] fields = line.split(",", -1);

                if (fields.length != 7) {
                    throw new IllegalArgumentException("Invalid transaction record! Expected 7 fields");
                }

                String transactionID = decode(fields[0]);
                TransactionType transactionType = TransactionType.valueOf(fields[1]);
                String fromAccountNumber = decode(fields[2]);
                String toAccountNumber = decode(fields[3]);
                BigDecimal balance = new BigDecimal(fields[4]);
                LocalDateTime timestamp = LocalDateTime.parse(fields[5]);
                String description = decode(fields[6]);

                transactions.add(new Transaction(
                        transactionID,
                        transactionType,
                        fromAccountNumber,
                        toAccountNumber,
                        balance,
                        timestamp,
                        description
                ));

            } catch (RuntimeException e) {
                throw new IOException("Invalid transaction data at line! " + lineNumber + ": " + e.getMessage());
            }
        }

        return transactions;

    }

    /**
     * Saves all supplied accounts and transactions to their respective files.
     *
     * <p>The method first writes the records to temporary files. </p>
     *
     * <p>It then replaces the existing data files with the temporary files. </p>
     *
     * <p>If an atomic move is not supported by the file system, a regular replacement move is used instead. </p>
     *
     * @param accounts list of the bank accounts to save
     * @param transactions list of the transaction to save
     *
     * @throws IOException if the data cannot be written or the files cannot be replaced
     */
    public void saveAll(List<BankAccount> accounts, List<Transaction> transactions) throws IOException {

        initializeFiles();

        Path accountsTemp = accountsFilePath.resolveSibling("accounts.tmp");

        Path transactionsTemp = transactionFilePath.resolveSibling("transcations.tmp");

        try {
            List<String> accountLines = new ArrayList<>();

            for (BankAccount account : accounts) {

                accountLines.add(
                        encode(account.getAccountNumber()) + "," +
                        encode(account.getAccountHolderName()) + "," +
                        account.getAccountType() + "," +
                        account.getBalance().toPlainString()
                );
            }

            List<String> transactionLines = new ArrayList<>();

            for (Transaction transaction : transactions) {

                transactionLines.add(
                        encode(transaction.getTransactionID()) + "," +
                        transaction.getTransactionType() + "," +
                        encode(transaction.getFromAccountNumber()) + "," +
                        encode(transaction.getToAccountNumber()) + "," +
                        transaction.getAmount().toPlainString() + "," +
                        transaction.getTimestamp() + "," +
                        encode(transaction.getDescription())
                );
            }

            Files.write(
                   accountsTemp,
                   accountLines,
                   StandardCharsets.UTF_8
            );

            Files.write(
                    transactionsTemp,
                    transactionLines,
                    StandardCharsets.UTF_8
            );

            replaceFile(accountsTemp, accountsFilePath);
            replaceFile(transactionsTemp, transactionFilePath);
        } catch (Exception e) {
            throw new IOException("Unable to save accounts and transactions!", e);
        } finally {
            Files.deleteIfExists(accountsTemp);
            Files.deleteIfExists(transactionsTemp);
        }
    }

    /**
     * Replaces the destination file with the source file.
     *
     * <p>The method first attempts an atomic move. </p>
     *
     * <p>If the file system does not support atomic moves, it falls back to a regular move with replacement enabled. </p>
     *
     * @param source temporary file containing the new data
     * @param destination existing file that should be replaced
     *
     * @throws IOException if the file cannot be moved or replaced
     */
    private void replaceFile(Path source, Path destination) throws IOException {
        try {
            Files.move(
                    source,
                    destination,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE
            );
        } catch (AtomicMoveNotSupportedException exception) {
            Files.move(
                    source,
                    destination,
                    StandardCopyOption.REPLACE_EXISTING
            );
        }
    }

    /**
     * Encodes the supplied text using Base64 and UTF-8.
     *
     * @param value text that needs to be encoded
     *
     * @return Base64-encoded representation of the supplied text
     */
    private String encode(String value) {
        return Base64.getEncoder().encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Decodes the supplied text using Base64 and UTF-8.
     *
     * @param value Base64encoded text that needs to be decoded
     *
     * @return decoded text
     *
     * @throws IllegalArgumentException if the supplied value is not valid Base64 data
     */
    private String decode(String value) {
        return new String(
                Base64.getDecoder().decode(value),
                StandardCharsets.UTF_8
        );
    }
}
