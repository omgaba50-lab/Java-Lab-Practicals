class BankAccount {
    double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }
}

public class Lab16_TransactionRollbackSimulation {
    static void transfer(BankAccount from, BankAccount to, double amount) {
        double oldFromBalance = from.balance;
        double oldToBalance = to.balance;

        try {
            if (amount <= 0 || from.balance < amount) {
                throw new Exception("Invalid amount or insufficient balance.");
            }

            from.balance = from.balance - amount;
            System.out.println("Amount debited.");

            to.balance = to.balance + amount;
            System.out.println("Amount credited.");

            System.out.println("Transaction completed successfully.");
        } catch (Exception e) {
            // Restore both old balances, similar to rolling back a transaction.
            from.balance = oldFromBalance;
            to.balance = oldToBalance;
            System.out.println("Transaction failed. Rollback performed.");
            System.out.println("Reason: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        BankAccount account1 = new BankAccount(5000);
        BankAccount account2 = new BankAccount(3000);

        System.out.println("Before transfer:");
        System.out.println("Account 1: " + account1.balance);
        System.out.println("Account 2: " + account2.balance);

        transfer(account1, account2, 1000);

        System.out.println("\nAfter transfer:");
        System.out.println("Account 1: " + account1.balance);
        System.out.println("Account 2: " + account2.balance);
    }
}
