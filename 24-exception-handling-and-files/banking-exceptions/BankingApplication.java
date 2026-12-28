import java.util.Scanner;

public class BankingApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount account = new BankAccount("Anuj", 5000.00);

        System.out.println("Account holder: " + account.getAccountHolder());
        System.out.printf("Opening balance: %.2f%n", account.getBalance());
        System.out.print("Enter withdrawal amount: ");

        try {
            double amount = scanner.nextDouble();
            account.withdraw(amount);
            System.out.printf("Withdrawal successful. Balance: %.2f%n", account.getBalance());
        } catch (InsufficientFundsException | IllegalArgumentException e) {
            System.out.println("Transaction failed: " + e.getMessage());
        } catch (java.util.InputMismatchException e) {
            System.out.println("Please enter a valid numeric amount.");
        }

        scanner.close();
    }
}