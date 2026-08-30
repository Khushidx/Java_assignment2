package constructorstatic.problem1;

public class BankAccountMain {

    public static void main(String[] args) {

        // Set bank name
        BankAccount.setBankName("HDFC Bank");

        // Create account using parameterized constructor
        BankAccount account1 = new BankAccount(
                "ACC101",
                "Cookie",
                5000.0
        );

        // Create account using no-argument constructor
        BankAccount account2 = new BankAccount();

        // Deposit money
        account1.deposit(2000);

        // Withdraw money
        account1.withdraw(1000);

        System.out.println();

        // Print Account 1 details
        System.out.println("===== ACCOUNT 1 DETAILS =====");
        account1.printAccountDetails();

        System.out.println();

        // Print Account 2 details
        System.out.println("===== ACCOUNT 2 DETAILS =====");
        account2.printAccountDetails();
    }
}