package itmo.course.bank;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import itmo.course.account.Account;
import itmo.course.account.CreditAccount;
import itmo.course.account.DebitAccount;
import itmo.course.account.DepositAccount;
import itmo.course.client.Client;

import itmo.course.notification.Observer;

public class Bank {
    private final String name;
    private final BankConditions conditions;
    private final List<Client> clients;
    private final List<Account> accounts;
    private final List<Observer> subscribers;

    public Bank(String name, BankConditions conditions) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Bank name is required");
        }

        if (conditions == null) {
            throw new IllegalArgumentException("Bank conditions are required");
        }

        this.name = name;
        this.conditions = conditions;
        this.clients = new ArrayList<>();
        this.accounts = new ArrayList<>();
        this.subscribers = new ArrayList<>();
    }

    public void addClient(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Client cannot be null");
        }

        if (!clients.contains(client)) {
            clients.add(client);
        }

    }

    public DebitAccount createDebitAccount(Client client, double initialBalance) {
        addClient(client);

        DebitAccount account = new DebitAccount(
                client,
                initialBalance,
                conditions.getDebitInterestRate()
        );

        accounts.add(account);
        return account;
    }
 
    public DepositAccount createDepositAccount(
            Client client,
            double initialBalance,
            LocalDate startDate,
            int months
    ) {
        addClient(client);

        DepositAccount account = new DepositAccount(
                client,
                initialBalance,
                startDate,
                months
        );

        accounts.add(account);
        return account;
    }

    public CreditAccount createCreditAccount(Client client, double initialBalance) {
        addClient(client);

        CreditAccount account = new CreditAccount(
                client,
                initialBalance,
                conditions.getCreditLimit(),
                conditions.getCreditCommission()
        );

        accounts.add(account);
        return account;
    }
    

    public Account findAccount(UUID accountId) {
        if (accountId == null) {
            throw new IllegalArgumentException("Account id cannot be null");
        }

        for (Account account : accounts) {
            if (account.getId().equals(accountId)) {
                return account;
            }
        }

        throw new IllegalArgumentException("Account not found");
    }

    public void checkSuspiciousClientLimit(Client client, double amount) {
        if (client == null) {
            throw new IllegalArgumentException("Client cannot be null");

        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");

        }

        if (client.isSuspicious() && amount > conditions.getSuspiciousClientLimit()) {
            throw new IllegalArgumentException("Suspicious client cannot operate with amount greater than limit");
        }
    }

    public void processDay(LocalDate currentDate) {
        if (currentDate == null) {
            throw new IllegalArgumentException("Current date cannot be null");

        }

        for (Account account : accounts) {
            account.calculateDailyInterest();
            account.applyDailyCommission();

            if (currentDate.getDayOfMonth() == currentDate.lengthOfMonth()) {
                account.applyMonthlyInterest();
            }
        }
    }

    public void subscribe(Observer observer) {
        if (observer == null) {
            throw new IllegalArgumentException("Observer cannot be null");
        }

        if (!subscribers.contains(observer)) {
        subscribers.add(observer);
        }
    }

    public void unsubscribe(Observer observer) {
        subscribers.remove(observer);
    }

    public void notifySubscribers(String message) {
        for (Observer observer : subscribers) {
            observer.update(message);
        }
    }

    public void changeDebitInterestRate(double newRate) {
        conditions.setDebitInterestRate(newRate);
        notifySubscribers("Debit interest rate changed to " + newRate);
    }


   
  



    public String getName() {
        return name;
    }

    public BankConditions getConditions() {
        return conditions;
    }

    public List<Client> getClients() {
        return clients;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    
    

    

    @Override
    public String toString() {
        return "Bank{" +
                "name='" + name + '\'' +
                ", clientsCount=" + clients.size() +
                ", accountsCount=" + accounts.size() +
                '}';
    }
}