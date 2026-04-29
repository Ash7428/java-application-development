package itmo.course.bank;

public class BankConditions {
    private double debitInterestRate;
    private double suspiciousClientLimit;
    private double creditLimit;
    private double creditCommission;

    public BankConditions(
            double debitInterestRate,
            double suspiciousClientLimit,
            double creditLimit,
            double creditCommission
    ) {
        this.debitInterestRate = debitInterestRate;
        this.suspiciousClientLimit = suspiciousClientLimit;
        this.creditLimit = creditLimit;
        this.creditCommission = creditCommission;
    }

    public double getDebitInterestRate() {
        return debitInterestRate;
    }

    public double getSuspiciousClientLimit() {
        return suspiciousClientLimit;
    }

    public double getCreditLimit() {
        return creditLimit;
    }

    public double getCreditCommission() {
        return creditCommission;
    }

    public void setDebitInterestRate(double debitInterestRate) {
        this.debitInterestRate = debitInterestRate;
    }

    public void setSuspiciousClientLimit(double suspiciousClientLimit) {
        this.suspiciousClientLimit = suspiciousClientLimit;
    }

    public void setCreditLimit(double creditLimit) {
        this.creditLimit = creditLimit;
    }

    public void setCreditCommission(double creditCommission) {
        this.creditCommission = creditCommission;
    }
}