class BankAccount {
    protected String accountNumber;
    protected String holderName;
    protected double balance;

    BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    BankAccount(BankAccount other) {
        this(other.accountNumber, other.holderName, other.balance);
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder: " + holderName);
        System.out.printf("Balance: Rs. %.2f%n", balance);
    }
}

class SavingsAccount extends BankAccount {
    private double interestRate;
    private double minimumBalance;

    SavingsAccount(BankAccount existing, double interestRate, double minimumBalance) {
        super(existing); // Copy the existing account details
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return false;
        }
        if (balance - amount < minimumBalance) {
            System.out.println("Withdrawal rejected: minimum balance must be maintained.");
            return false;
        }
        balance -= amount;
        System.out.printf("Withdrawal successful: Rs. %.2f%n", amount);
        return true;
    }

    void creditInterest() {
        double interest = balance * interestRate / 100.0;
        balance += interest;
        System.out.printf("Interest credited: Rs. %.2f%n", interest);
    }

    void displaySavingsDetails() {
        display();
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.printf("Minimum Balance: Rs. %.2f%n", minimumBalance);
    }
}

public class Q2_BankAccountUpgrade {
    public static void main(String[] args) {
        BankAccount oldAccount = new BankAccount("AC1001", "Meena", 10000);
        SavingsAccount savings = new SavingsAccount(oldAccount, 5, 2000);

        System.out.println("Copied savings account:");
        savings.displaySavingsDetails();

        System.out.println("\\nTrying to withdraw Rs. 3000:");
        savings.withdraw(3000);

        System.out.println("\\nTrying to withdraw Rs. 6000:");
        savings.withdraw(6000);

        savings.creditInterest();
        System.out.println("\\nFinal account details:");
        savings.displaySavingsDetails();
    }
}
