package itmo.course.account;

import itmo.course.client.Client;

public class DebitAccount extends Account {
    private final double interestRate;

    public DebitAccount(Client owner, double initialBalance, double interestRate) {
        super(owner, initialBalance);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) {
        validatePositiveAmount(amount);

        if (balance - amount < 0) {
            throw new IllegalArgumentException("Debit account cannot go below zero");
        }

        balance -= amount;
    }

    @Override
    public void calculateDailyInterest() {
        accumulatedInterest += balance * interestRate / 100 / 365;
    }

    public double getInterestRate() {
        return interestRate;
    }
}