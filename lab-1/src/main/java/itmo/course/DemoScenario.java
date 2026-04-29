package itmo.course;

import java.time.LocalDate;

import itmo.course.account.CreditAccount;
import itmo.course.account.DebitAccount;
import itmo.course.bank.Bank;
import itmo.course.bank.BankConditions;
import itmo.course.bank.CentralBank;
import itmo.course.client.Client;
import itmo.course.client.ClientBuilder;
import itmo.course.transaction.TransferTransaction;
import itmo.course.transaction.WithdrawTransaction;

public class DemoScenario {
    public static void main(String[] args) {
        CentralBank centralBank = new CentralBank(LocalDate.of(2026, 4, 28));

        BankConditions conditions = new BankConditions(3.65, 50000, 100000, 500);
        Bank bank = new Bank("ITMO Bank", conditions);
        centralBank.registerBank(bank);

        Client anna = new ClientBuilder()
                .setFirstName("Anna")
                .setLastName("Ivanova")
                .setAddress("SPb")
                .setPassportNumber("123456")
                .build();

        Client petr = new ClientBuilder()
                .setFirstName("Petr")
                .setLastName("Petrov")
                .setAddress("Moscow")
                .setPassportNumber("777")
                .build();

        DebitAccount annaDebit = bank.createDebitAccount(anna, 100000);
        DebitAccount petrDebit = bank.createDebitAccount(petr, 10000);
        CreditAccount annaCredit = bank.createCreditAccount(anna, 0);

        System.out.println("=== Initial state ===");
        System.out.println("Anna debit: " + annaDebit.getBalance());
        System.out.println("Petr debit: " + petrDebit.getBalance());
        System.out.println("Anna credit: " + annaCredit.getBalance());

        WithdrawTransaction withdraw = new WithdrawTransaction(annaDebit, bank, 2000);
        withdraw.execute();

        TransferTransaction transfer = new TransferTransaction(annaDebit, petrDebit, bank, 10000);
        transfer.execute();

        System.out.println("\n=== After withdraw and transfer ===");
        System.out.println("Anna debit: " + annaDebit.getBalance());
        System.out.println("Petr debit: " + petrDebit.getBalance());

        transfer.undo();

        System.out.println("\n=== After transfer undo ===");
        System.out.println("Anna debit: " + annaDebit.getBalance());
        System.out.println("Petr debit: " + petrDebit.getBalance());

        annaCredit.withdraw(10000);
        centralBank.advanceDays(1);

        System.out.println("\n=== After 1 day ===");
        System.out.println("Current date: " + centralBank.getCurrentDate());
        System.out.println("Anna debit accumulated interest: " + annaDebit.getAccumulatedInterest());
        System.out.println("Anna credit balance after commission: " + annaCredit.getBalance());

        try {
            transfer.undo();
        } catch (Exception exception) {
            System.out.println("\nSecond undo failed as expected: " + exception.getMessage());
        }

        Client suspicious = new ClientBuilder()
                .setFirstName("Suspicious")
                .setLastName("Client")
                .build();

        DebitAccount suspiciousAccount = bank.createDebitAccount(suspicious, 100000);

        try {
            WithdrawTransaction suspiciousWithdraw = new WithdrawTransaction(suspiciousAccount, bank, 60000);
            suspiciousWithdraw.execute();
        } catch (Exception exception) {
            System.out.println("\nSuspicious client withdraw failed as expected: " + exception.getMessage());
        }

        System.out.println("\n=== Demo finished ===");
    }
}
