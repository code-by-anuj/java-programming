import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double p = sc.nextDouble();

        System.out.print("Enter interest rate: ");
        double r = sc.nextDouble();

        System.out.print("Enter time in years: ");
        int t = sc.nextInt();

        double amount = p;

        for (int i = 1; i <= t; i++) {
            amount = amount + (amount * r / 100);
        }

        double ci = amount - p;

        System.out.println("Compound Interest = " + ci);
        System.out.println("Total Amount = " + amount);

        sc.close();
    }
}
