package itmo.course.account;

import java.util.UUID;

import itmo.course.client.Client;

public abstract class Account {
    private final UUID id;
    private final Client owner;
    protected double balance;
    protected double accumulatedInterest;

    public Account(Client owner, double initialBalance) {
        if (owner == null) {
            throw new IllegalArgumentException("Owner cannot be null");
        }

        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }

        this.id = UUID.randomUUID();
        this.owner = owner;
        this.balance = initialBalance;
        this.accumulatedInterest = 0;
    }

    public void deposit(double amount) {
        validatePositiveAmount(amount);
        balance += amount;
    }

    public abstract void withdraw(double amount);

    public abstract void calculateDailyInterest();

    public void applyDailyCommission(){
        //  by defolt no daily comission 
    }

    public void applyMonthlyInterest() {
        balance += accumulatedInterest;
        accumulatedInterest = 0;
    }

    protected void validatePositiveAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    public UUID getId() {
        return id;
    }

    public Client getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public double getAccumulatedInterest() {
        return accumulatedInterest;
    }
}