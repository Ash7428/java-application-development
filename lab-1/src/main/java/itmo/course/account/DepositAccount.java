package itmo.course.account;

import java.time.LocalDate;

import itmo.course.client.Client;

public class DepositAccount extends Account {
    private final LocalDate endDate;
    private final double interestRate;

    public DepositAccount(Client owner, double initialBalance, LocalDate startDate, int months) {
        super(owner, initialBalance);

        if (startDate == null) {
            throw new IllegalArgumentException("Start date cannot be null");
        }

        if (months <= 0) {
            throw new IllegalArgumentException("Deposit period must be positive");
        }

        this.endDate = startDate.plusMonths(months);
        this.interestRate = calculateInterestRate(initialBalance);
    }

    private double calculateInterestRate(double initialBalance) {
        if (initialBalance < 50000) {
            return 3.0;
        }

        if (initialBalance <= 100000) {
            return 3.5;
        }

        return 4.0;
    }

    @Override
    public void withdraw(double amount) {
        throw new IllegalStateException("Cannot withdraw from deposit account before end date");
    }

    public void withdraw(double amount, LocalDate currentDate) {
        validatePositiveAmount(amount);

        if (currentDate.isBefore(endDate)) {
            throw new IllegalStateException("Cannot withdraw from deposit account before end date");
        }

        if (balance - amount < 0) {
            throw new IllegalArgumentException("Not enough money on deposit account");
        }

        balance -= amount;
    }

    @Override
    public void calculateDailyInterest() {
        accumulatedInterest += balance * interestRate / 100 / 365;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public double getInterestRate() {
        return interestRate;
    }
}