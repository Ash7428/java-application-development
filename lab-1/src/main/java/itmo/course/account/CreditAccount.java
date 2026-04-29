package itmo.course.account;

import itmo.course.client.Client;

public class CreditAccount extends Account {
    private final double creditLimit;
    private final double commission;

    public CreditAccount(Client owner, double initialBalance, double creditLimit, double commission) {
        super(owner, initialBalance);

        if (creditLimit <= 0) {
            throw new IllegalArgumentException("Credit limit must be positive");
        }

        if (commission < 0) {
            throw new IllegalArgumentException("Commission cannot be negative");
        }

        this.creditLimit = creditLimit;
        this.commission = commission;
    }

    @Override
    public void withdraw(double amount) {
        validatePositiveAmount(amount);

        if (balance - amount < -creditLimit) {
            throw new IllegalArgumentException("Credit limit exceeded");
        }

        balance -= amount;
    }

    @Override
    public void calculateDailyInterest() {
        // Credit account has no interest on balance
    }

    @Override
    public void applyDailyCommission() {
        if (balance < 0) {
            balance -= commission;
        }
    }

    public double getCreditLimit() {
        return creditLimit;
    }

    public double getCommission() {
        return commission;
    }
}