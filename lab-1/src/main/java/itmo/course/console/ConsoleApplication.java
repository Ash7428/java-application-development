package itmo.course.console;

import itmo.course.account.Account;
import itmo.course.bank.Bank;
import itmo.course.bank.BankConditions;
import itmo.course.bank.CentralBank;
import itmo.course.client.Client;
import itmo.course.transaction.DepositTransaction;
import itmo.course.transaction.Transaction;
import itmo.course.transaction.TransferTransaction;
import itmo.course.transaction.WithdrawTransaction;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleApplication {
    private final Scanner scanner;
    private final CentralBank centralBank;
    private final List<Bank> banks;
    private final List<Client> clients;
    private final List<Account> accounts;
    private final List<Transaction> transactions;

    public ConsoleApplication() {
        this.scanner = new Scanner(System.in);
        this.centralBank = new CentralBank(LocalDate.now());
        this.banks = new ArrayList<>();
        this.clients = new ArrayList<>();
        this.accounts = new ArrayList<>();
        this.transactions = new ArrayList<>();
    }

    public void run() {
        boolean running = true;

        while (running) {
            printMenu();

            try {
                int command = readInt("Choose command: ");

                switch (command) {
                    case 1:
                        createBank();
                        break;
                    case 2:
                        createClient();
                        break;
                    case 3:
                        openAccount();
                        break;
                    case 4:
                        depositMoney();
                        break;
                    case 5:
                        withdrawMoney();
                        break;
                    case 6:
                        transferMoney();
                        break;
                    case 7:
                        cancelTransaction();
                        break;
                    case 8:
                        advanceTime();
                        break;
                    case 9:
                        showData();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Exit");
                        break;
                    default:
                        System.out.println("Unknown command");
                }
            } catch (Exception exception) {
                System.out.println("Error: " + exception.getMessage());
            }
        }
    }

    private void createBank() {
        String name = readString("Bank name: ");

        double debitInterestRate = readDouble("Debit interest rate: ");
        double suspiciousClientLimit = readDouble("Suspicious client limit: ");
        double creditLimit = readDouble("Credit limit: ");
        double creditCommission = readDouble("Credit commission: ");

        BankConditions conditions = new BankConditions(
                debitInterestRate,
                suspiciousClientLimit,
                creditLimit,
                creditCommission
        );

        Bank bank = new Bank(name, conditions);

        banks.add(bank);
        centralBank.registerBank(bank);

        System.out.println("Bank created: " + bank);
    }

    private void createClient() {
        String firstName = readString("First name: ");
        String lastName = readString("Last name: ");
        String address = readString("Address (optional): ");
        String passport = readString("Passport (optional): ");

        Client client = new Client(firstName, lastName, address, passport);

        clients.add(client);

        System.out.println("Client created: " + client);
    }

    private void openAccount() {
        if (banks.isEmpty()) {
            System.out.println("Create bank first");
            return;
        }

        if (clients.isEmpty()) {
            System.out.println("Create client first");
            return;
        }

        Bank bank = chooseBank();
        Client client = chooseClient();

        System.out.println("Choose account type:");
        System.out.println("1. Debit account");
        System.out.println("2. Deposit account");
        System.out.println("3. Credit account");

        int type = readInt("Account type: ");
        double initialBalance = readDouble("Initial balance: ");

        Account account;

        switch (type) {
            case 1:
                account = bank.createDebitAccount(client, initialBalance);
                break;
            case 2:
                int months = readInt("Deposit period in months: ");
                account = bank.createDepositAccount(
                        client,
                        initialBalance,
                        centralBank.getCurrentDate(),
                        months
                );
                break;
            case 3:
                account = bank.createCreditAccount(client, initialBalance);
                break;
            default:
                System.out.println("Unknown account type");
                return;
        }

        accounts.add(account);

        System.out.println("Account opened:");
        System.out.println("ID: " + account.getId());
        System.out.println("Balance: " + account.getBalance());
    }

    private void depositMoney() {
        if (accounts.isEmpty()) {
            System.out.println("Open account first");
            return;
        }

        Account account = chooseAccount();
        double amount = readDouble("Deposit amount: ");

        DepositTransaction transaction = new DepositTransaction(account, amount);
        transaction.execute();

        transactions.add(transaction);

        System.out.println("Money deposited");
        System.out.println("New balance: " + account.getBalance());
        System.out.println("Transaction number: " + (transactions.size() - 1));
    }

    private void withdrawMoney() {
        if (banks.isEmpty()) {
            System.out.println("Create bank first");
            return;
        }

        if (accounts.isEmpty()) {
            System.out.println("Open account first");
            return;
        }

        Bank bank = chooseBank();
        Account account = chooseAccount();
        double amount = readDouble("Withdraw amount: ");

        WithdrawTransaction transaction = new WithdrawTransaction(account, bank, amount);
        transaction.execute();

        transactions.add(transaction);

        System.out.println("Money withdrawn");
        System.out.println("New balance: " + account.getBalance());
        System.out.println("Transaction number: " + (transactions.size() - 1));
    }

    private void transferMoney() {
        if (banks.isEmpty()) {
            System.out.println("Create bank first");
            return;
        }

        if (accounts.size() < 2) {
            System.out.println("Open at least two accounts first");
            return;
        }

        Bank bank = chooseBank();

        System.out.println("Choose source account:");
        Account fromAccount = chooseAccount();

        System.out.println("Choose target account:");
        Account toAccount = chooseAccount();

        double amount = readDouble("Transfer amount: ");

        TransferTransaction transaction = new TransferTransaction(fromAccount, toAccount, bank, amount);
        transaction.execute();

        transactions.add(transaction);

        System.out.println("Money transferred");
        System.out.println("Source balance: " + fromAccount.getBalance());
        System.out.println("Target balance: " + toAccount.getBalance());
        System.out.println("Transaction number: " + (transactions.size() - 1));
    }

    private void cancelTransaction() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions to cancel");
            return;
        }

        showTransactions();

        int index = readInt("Transaction number to cancel: ");

        if (index < 0 || index >= transactions.size()) {
            System.out.println("Invalid transaction number");
            return;
        }

        Transaction transaction = transactions.get(index);
        transaction.undo();

        System.out.println("Transaction cancelled");
    }

    private void advanceTime() {
        int days = readInt("Days to advance: ");

        centralBank.advanceDays(days);

        System.out.println("Current date: " + centralBank.getCurrentDate());
        System.out.println("Time advanced by " + days + " days");
    }

    private void showData() {
        System.out.println("\nCurrent date: " + centralBank.getCurrentDate());

        System.out.println("\n--- Banks ---");
        for (int i = 0; i < banks.size(); i++) {
            System.out.println(i + ". " + banks.get(i));
        }

        System.out.println("\n--- Clients ---");
        for (int i = 0; i < clients.size(); i++) {
            System.out.println(i + ". " + clients.get(i));
        }

        System.out.println("\n--- Accounts ---");
        for (int i = 0; i < accounts.size(); i++) {
            Account account = accounts.get(i);

            System.out.println(
                    i + ". " +
                            account.getClass().getSimpleName() +
                            ", id=" + account.getId() +
                            ", owner=" + account.getOwner().getFirstName() + " " + account.getOwner().getLastName() +
                            ", balance=" + account.getBalance() +
                            ", accumulatedInterest=" + account.getAccumulatedInterest()
            );
        }

        showTransactions();
    }

    private void showTransactions() {
        System.out.println("\n--- Transactions ---");
        for (int i = 0; i < transactions.size(); i++) {
            Transaction transaction = transactions.get(i);

            System.out.println(
                    i + ". " +
                            transaction.getClass().getSimpleName() +
                            ", executed=" + transaction.isExecuted() +
                            ", cancelled=" + transaction.isCancelled()
            );
        }
    }

    private Bank chooseBank() {
        System.out.println("Choose bank:");

        for (int i = 0; i < banks.size(); i++) {
            System.out.println(i + ". " + banks.get(i).getName());
        }

        int index = readInt("Bank number: ");

        if (index < 0 || index >= banks.size()) {
            throw new IllegalArgumentException("Invalid bank number");
        }

        return banks.get(index);
    }

    private Client chooseClient() {
        System.out.println("Choose client:");

        for (int i = 0; i < clients.size(); i++) {
            System.out.println(i + ". " + clients.get(i));
        }

        int index = readInt("Client number: ");

        if (index < 0 || index >= clients.size()) {
            throw new IllegalArgumentException("Invalid client number");
        }

        return clients.get(index);
    }

    private Account chooseAccount() {
        System.out.println("Choose account:");

        for (int i = 0; i < accounts.size(); i++) {
            Account account = accounts.get(i);

            System.out.println(
                    i + ". " +
                            account.getClass().getSimpleName() +
                            ", id=" + account.getId() +
                            ", balance=" + account.getBalance()
            );
        }

        int index = readInt("Account number: ");

        if (index < 0 || index >= accounts.size()) {
            throw new IllegalArgumentException("Invalid account number");
        }

        return accounts.get(index);
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== Banking System ===");
        System.out.println("1. Create bank");
        System.out.println("2. Create client");
        System.out.println("3. Open account");
        System.out.println("4. Deposit money");
        System.out.println("5. Withdraw money");
        System.out.println("6. Transfer money");
        System.out.println("7. Cancel transaction");
        System.out.println("8. Advance time");
        System.out.println("9. Show data");
        System.out.println("0. Exit");
    }

    private String readString(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    private int readInt(String message) {
        System.out.print(message);

        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Enter a number: ");
        }

        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private double readDouble(String message) {
        System.out.print(message);

        while (!scanner.hasNextDouble()) {
            scanner.nextLine();
            System.out.print("Enter a number: ");
        }

        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}