package problem;

public class SavingsAccount extends BankAccount {

    private double interestRate = 0.04; // 4%

    public SavingsAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    void calculateInterest() {
        double interest = balance * interestRate;
        System.out.println("Savings Account Interest: " + interest);
    }
}

