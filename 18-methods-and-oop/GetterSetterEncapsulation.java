import java.util.Scanner;

class BankAccount {
    private String accountHolder;
    private double balance;

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative.");
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class GetterSetterEncapsulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount();

        System.out.print("Enter account holder name: ");
        account.setAccountHolder(sc.nextLine());

        System.out.print("Enter opening balance: ");
        account.setBalance(sc.nextDouble());

        System.out.println("\nAccount details:");
        System.out.println("Account holder: " + account.getAccountHolder());
        System.out.println("Balance: " + account.getBalance());

        sc.close();
    }
}