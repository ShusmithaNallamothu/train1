package problem;

public class CurrentAccount extends BankAccount {

    private double minimumBalance = 1000;

    public CurrentAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    void calculateInterest() {
        System.out.println("Current Account has no interest.");
    }
}
