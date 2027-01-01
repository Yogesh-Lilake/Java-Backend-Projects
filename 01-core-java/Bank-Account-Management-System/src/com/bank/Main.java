package com.bank;

import com.bank.exception.*;
import com.bank.model.AccountType;
import com.bank.model.BankAccount;
import com.bank.model.Transaction;
import com.bank.service.Bank;
import com.bank.util.FileManager;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

import com.bank.util.InputUtil;

/**
 * Entry point of the Bank Account Management System.
 *
 * <p>This class provides the console-based user interface for performing banking operations:
 *      It displays the banking menu,
 *      accepts user input,
 *
 * <p> calls the appropriate methods from the {@link Bank} service, and displays operation results or error messages.</p>
 *
 * <p>The application supports:
 *      account creation,
 *      deposits,
 *      withdrawals,
 *      balance inquiries,
 *      money transfers,
 *      account details,
 *      transaction history
 * </p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class Main {

    /** Scanner used to read input from the console. */
    private static final Scanner scanner = new Scanner(System.in);

    /** Bank service instance used to perform banking operations. */
    private static Bank bank;

    /**
     * Starts the Bank Account Management System.
     *
     * <p>Creates the FileManager and Bank instances, loads saved banking data, displays the application heading, and starts the main menu.</p>
     *
     * @param args command-line arguments supplied when starting the application
     */
    public static void main(String[] args) {

        try {
            FileManager fileManager = new FileManager("data");

            bank = new Bank(fileManager);

            System.out.println("========================================");
            System.out.println("==== BANK ACCOUNT MANAGEMENT SYSTEM ====");
            System.out.println("========================================");
            System.out.println("Bank data loaded successfully.");

            runApplication();

        } catch (IOException exception) {
            System.out.println("Unable to initialize bank data: " + exception.getMessage());
        } finally {
            scanner.close();
        }

        System.out.println("Bank Account Management System\n");
    }

    /**
     * Runs the main application menu.
     *
     * <p>Continuously displays the menu and processes the user's choice until the user selects the exit option.</p>
     *
     * <p>Exceptions raised by banking operations are handled and displayed to the user.</p>
     */
    public static void runApplication() {
        boolean running = true;

        while (running) {

            displayMenu();
            int choice = InputUtil.readInteger(scanner, "Enter your choice: ");

            try {

                switch (choice) {
                    case 1:
                        createAccount();
                        break;

                    case 2:
                        depositMoney();
                        break;

                    case 3:
                        withdrawMoney();
                        break;

                    case 4:
                        checkBalance();
                        break;

                    case 5:
                        transferMoney();
                        break;

                    case 6:
                        viewAccountDetails();
                        break;

                    case 7:
                        viewTransactionHistory();
                        break;

                    case 8:
                        System.out.println("Program exiting....");
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice! Please choose 1 to 8.");
                        break;
                }

            } catch (InvalidNameException e) {
                System.out.println("Invalid name!" + e.getMessage());
            }
            catch (AccountNotFoundException | DuplicateAccountException | InvalidAmountException | InsufficientBalanceException | InvalidTransferException exception) {

                System.out.println("Operation Failed: " + exception.getMessage());

            } catch (IOException exception) {

                System.out.println("Data storage error: " + exception.getMessage());

            } catch (IllegalArgumentException exception) {

                System.out.println("Invalid input: " + exception.getMessage());

            } finally {
                System.out.println();
            }
        }
    }

    /**
     * Displays the available banking operations in the console.
     */
    private static void displayMenu(){
        System.out.println("=======================================");
        System.out.println("============== BANK MENU ==============");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Check Account Balance");
        System.out.println("5. Transfer Money");
        System.out.println("6. View Account Details");
        System.out.println("7. View Transaction History");
        System.out.println("8. Exit");
        System.out.println("=======================================");
    }

    /**
     * Reads account details and creates a new bank account.
     *
     * <p>Accepts the account holder name, account type, and initial balance from the user, then calls the Bank service to create and save the account.</p>
     *
     * @throws DuplicateAccountException if the generated account number already exists
     * @throws IOException if account data cannot be saved
     * @throws InvalidNameException if the account holder name is invalid
     */
    private static void createAccount() throws DuplicateAccountException, IOException, InvalidNameException {

        System.out.println("\n--- Create Bank Account ---");

        String holderName = InputUtil.readName(scanner, "Enter account holder name: ");

        AccountType accountType = InputUtil.readAccountType(scanner, "Enter Account type: ");
        BigDecimal initialBalance = InputUtil.readBigDecimal(scanner, "Enter initial balance: ");

        BankAccount account = bank.createAccount(holderName, accountType, initialBalance);

        System.out.println("\nAccount created successfully.");
        System.out.println(account);
    }

    /**
     * Reads deposit details and deposits money into an existing account.
     *
     * @throws AccountNotFoundException if the specified account does not exist
     * @throws InvalidAmountException if the deposit amount is invalid
     * @throws IOException if the transaction data cannot be saved
     */
    private static void depositMoney() throws AccountNotFoundException, InvalidAmountException, IOException {

        System.out.println("\n--- Deposit Money ---");

        String accountNumber = InputUtil.readString(scanner, "Enter account number: ");
        BigDecimal depositAmount = InputUtil.readBigDecimal(scanner, "Enter deposit amount: ");

        Transaction transaction = bank.deposit(accountNumber, depositAmount);

        System.out.println("\nTransaction deposited successfully.");
        System.out.println(transaction);
    }

    /**
     * Reads withdrawal details and withdraws money from an existing account.
     *
     * @throws AccountNotFoundException if the specified account does not exist
     * @throws InvalidAmountException if the withdrawal amount is invalid
     * @throws InsufficientBalanceException if the account has insufficient funds
     * @throws IOException if the transaction data cannot be saved
     */
    private static void withdrawMoney() throws AccountNotFoundException, InvalidAmountException, InsufficientBalanceException, IOException {

        System.out.println("\n--- Withdraw Money ---");

        String accountNumber = InputUtil.readString(scanner, "Enter account number: ");
        BigDecimal withdrawAmount = InputUtil.readBigDecimal(scanner, "Enter withdrawal amount: ");

        Transaction transaction = bank.withdraw(accountNumber, withdrawAmount);

        System.out.println("\nTransaction withdraw successfully.");
        System.out.println(transaction);

    }

    /**
     * Reads an account number and displays its current balance.
     *
     * @throws AccountNotFoundException if the specified account does not exist
     */
    private static void checkBalance() throws AccountNotFoundException {

        System.out.println("\n--- Check Balance ---");

        String accountNumber = InputUtil.readString(scanner, "Enter account number: ");

        BigDecimal balance = bank.checkBalance(accountNumber);

        System.out.println("Available balance: ₹" + balance);

    }

    /**
     * Reads transfer details and transfers money between two bank accounts.
     *
     * <p>Accepts the sender account number, receiver account number, and transfer amount, then calls the Bank service to perform the transfer.</p>
     *
     * @throws AccountNotFoundException if either account does not exist
     * @throws InvalidAmountException if the transfer amount is invalid
     * @throws InvalidTransferException if the sender and receiver accounts are the same
     * @throws InsufficientBalanceException if the sender has insufficient funds
     * @throws IOException if the transaction data cannot be saved
     */
    private static void transferMoney() throws AccountNotFoundException, InvalidAmountException, InvalidTransferException, InsufficientBalanceException, IOException {

        System.out.println("\n--- Transfer Money ---");

        String senderAccountNumber = InputUtil.readString(scanner, "Enter sender account number: ");
        String receiverAccountNumber = InputUtil.readString(scanner, "Enter receiver account number: ");
        BigDecimal transferAmount = InputUtil.readBigDecimal(scanner, "Enter transfer amount: ");

        Transaction transaction = bank.transfer(senderAccountNumber, receiverAccountNumber, transferAmount);

        System.out.println("\nTransaction transfer successfully.");
        System.out.println(transaction);
    }

    /**
     * Reads an account number and displays the account details.
     *
     * @throws AccountNotFoundException if the specified account does not exist
     */
    private static void viewAccountDetails() throws AccountNotFoundException {

        System.out.println("\n--- View Account Details ---");

        String accountNumber = InputUtil.readString(scanner, "Enter account number: ");

        BankAccount details = bank.getAccountDetails(accountNumber);

        System.out.println(details);

    }

    /**
     * Reads an account number and displays its transaction history.
     *
     * <p>Displays all transactions in which the specified account participated as either the sender or receiver.</p>
     *
     * <p>Transfer transactions are identified as incoming or outgoing.</p>
     *
     * @throws AccountNotFoundException if the specified account does not exist
     */
    private static void viewTransactionHistory() throws AccountNotFoundException {

        System.out.println("\n--- View Transaction History ---");

        String accountNumber = InputUtil.readString(scanner, "Enter account number: ");

        List<Transaction> history = bank.getTransactionsHistory(accountNumber);

        if (history.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction transaction : history) {

            System.out.println("------------------------------");
            System.out.println(transaction);

            if (transaction.getTransactionType().name().equalsIgnoreCase("TRANSFER")) {

                if (transaction.getFromAccountNumber().equals(accountNumber)) {
                    System.out.println("OUTGOING TRANSACTION");
                } else {
                    System.out.println("INCOMING TRANSACTION");
                }

            }

        }

        System.out.println("------------------------------");
    }
}