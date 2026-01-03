package problem;

public class Main {
    public static void main(String[] args) {

        // Polymorphism
        BankAccount acc1 = new SavingsAccount(101, "Shusmitha", 5000);
        BankAccount acc2 = new CurrentAccount(102, "Satya", 3000);

        acc1.deposit(1000);
        acc1.withdraw(2000);
        acc1.calculateInterest();

        System.out.println();

        acc2.deposit(1000);
        acc2.withdraw(1000);
        acc2.calculateInterest();
    }
}

