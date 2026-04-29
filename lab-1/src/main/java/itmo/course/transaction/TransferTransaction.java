package itmo.course.transaction;

import itmo.course.account.Account;
import itmo.course.bank.Bank;
import itmo.course.client.Client;

public class TransferTransaction implements Transaction {
    private final Account fromAccount;
    private final Account toAccount;
    private final Bank bank;
    private final double amount;

    private boolean executed;
    private boolean cancelled;

    public TransferTransaction(Account fromAccount, Account toAccount, Bank bank, double amount) {
        if (fromAccount == null) {
            throw new IllegalArgumentException("From account cannot be null");
        }

        if (toAccount == null) {
            throw new IllegalArgumentException("To account cannot be null");
        }

        if (bank == null) {
            throw new IllegalArgumentException("Bank cannot be null");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        if (fromAccount == toAccount) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }

        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.bank = bank;
        this.amount = amount;
    }

    @Override
    public void execute() {
        if (executed) {
            throw new IllegalStateException("Transaction already executed");
        }

        Client client = fromAccount.getOwner();

        bank.checkSuspiciousClientLimit(client, amount);

        fromAccount.withdraw(amount);
        toAccount.deposit(amount);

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

        toAccount.withdraw(amount);
        fromAccount.deposit(amount);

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