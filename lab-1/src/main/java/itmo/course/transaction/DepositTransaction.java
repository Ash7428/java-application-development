package itmo.course.transaction;

import itmo.course.account.Account;

public class DepositTransaction implements Transaction {
    private final Account account;
    private final double amount;
    private boolean executed;
    private boolean cancelled;

    public DepositTransaction(Account account, double amount) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        this.account = account;
        this.amount = amount;
    }

    @Override
    public void execute() {
        if (executed) {
            throw new IllegalStateException("Transaction already executed");
        }

        account.deposit(amount);
        executed = true;
    }

    @Override
    public void undo() {
        if (!executed) {
            throw new IllegalStateException("Transaction was not executed");
        }

        if (cancelled) {
            throw new IllegalStateException("Transaction already cancelled");
        }

        account.withdraw(amount);
        cancelled = true;
    }

    @Override
    public boolean isExecuted() {
        return executed;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }
}