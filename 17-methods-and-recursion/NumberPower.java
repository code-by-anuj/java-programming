import java.util.Scanner;

public class NumberPower {
    static double power(double base, long exponent) {
        if (exponent == 0) return 1;
        double half = power(base, exponent / 2);
        double result = half * half;
        return exponent % 2 == 0 ? result : result * base;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double base = sc.nextDouble();
        int exponent = sc.nextInt();
        if (base == 0 && exponent < 0) {
            System.out.println("Undefined");
        } else {
            double result = power(base, Math.abs((long) exponent));
            if (exponent < 0) result = 1.0 / result;
            System.out.println("Result: " + result);
        }
        sc.close();
    }
}