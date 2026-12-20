import java.util.Scanner;

public class MethodOverloading {
    static long add(int a, int b) {
        return (long) a + b;
    }

    static long add(int a, int b, int c) {
        return (long) a + b + c;
    }

    static double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        System.out.print("Enter two decimal numbers: ");
        double x = sc.nextDouble();
        double y = sc.nextDouble();

        System.out.println("Sum of two integers: " + add(a, b));
        System.out.println("Sum of three integers: " + add(a, b, c));
        System.out.println("Sum of two decimals: " + add(x, y));

        sc.close();
    }
}
