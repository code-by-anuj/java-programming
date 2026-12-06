import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double p = sc.nextDouble();

        System.out.print("Enter interest rate: ");
        double r = sc.nextDouble();

        System.out.print("Enter time in years: ");
        double t = sc.nextDouble();

        double si = (p * r * t) / 100;
        double total = p + si;

        System.out.println("Simple Interest = " + si);
        System.out.println("Total Amount = " + total);

        sc.close();
    }
}
