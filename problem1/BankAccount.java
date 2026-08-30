package constructorstatic.problem1;

public class BankAccount {

    // Instance variables
    String accountNumber;
    String accountHolder;
    double balance;

    // Static variable
    static String bankName = "Default Bank";

    // Parameterized constructor
    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // No-argument constructor
    public BankAccount() {
        accountNumber = "Unknown";
        accountHolder = "Unknown";
        balance = 0.0;
    }

    // Deposit method
    public void deposit(double amount) {
        balance = balance + amount;
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Insufficient funds.");
        }
    }

    // Print account details
    public void printAccountDetails() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }

    // Static method
    public static void setBankName(String name) {
        bankName = name;
    }
}