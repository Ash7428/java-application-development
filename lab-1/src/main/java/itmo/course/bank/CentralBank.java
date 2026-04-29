package itmo.course.bank;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import itmo.course.account.Account;
import itmo.course.time.TimeService;
import itmo.course.transaction.TransferTransaction;

public class CentralBank {
    private final List<Bank> banks;
    private final TimeService timeService;

    public CentralBank(LocalDate startDate) {
        this.banks = new ArrayList<>();
        this.timeService = new TimeService(startDate);
    }

    public void registerBank(Bank bank) {
        if (bank == null) {
            throw new IllegalArgumentException("Bank cannot be null");
        }

        if (!banks.contains(bank)) {
            banks.add(bank);
        }
    }

    public TransferTransaction transfer(Account fromAccount, Account toAccount, Bank fromBank, double amount) {
        if (fromAccount == null) {
            throw new IllegalArgumentException("From account cannot be null");
        }

        if (toAccount == null) {
            throw new IllegalArgumentException("To account cannot be null");
        }

        if (fromBank == null) {
            throw new IllegalArgumentException("From bank cannot be null");
        }

        TransferTransaction transaction = new TransferTransaction(fromAccount, toAccount, fromBank, amount);
        transaction.execute();

        return transaction;
    }

    public void advanceDays(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Days must be positive");
        }

        for (int i = 0; i < days; i++) {
            timeService.advanceOneDay();

            for (Bank bank : banks) {
                bank.processDay(timeService.getCurrentDate());
            }
        }
    }

    public LocalDate getCurrentDate() {
        return timeService.getCurrentDate();
    }

    public List<Bank> getBanks() {
        return banks;
    }
}