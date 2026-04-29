package itmo.course.transaction;

import itmo.course.account.Account;
import itmo.course.bank.Bank;
import itmo.course.client.Client;

public class WithdrawTransaction implements Transaction {
    private final Account account;
    private final Bank bank;
    private final double amount;

    private boolean executed;
    private boolean cancelled;

    public WithdrawTransaction(Account account, Bank bank, double amount) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }

        if (bank == null) {
            throw new IllegalArgumentException("Bank cannot be null");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        this.account = account;
        this.bank = bank;
        this.amount = amount;
    }

    @Override
    public void execute() {
        if (executed) {
            throw new IllegalStateException("Transaction already executed");
        }

        Client client = account.getOwner();

        // проверка на сомнительного клиента
        bank.checkSuspiciousClientLimit(client, amount);

        account.withdraw(amount);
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

        account.deposit(amount);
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