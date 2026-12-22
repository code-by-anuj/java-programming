import java.util.Scanner;

public class RecursiveGcd {
    static long gcd(long a, long b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = Math.abs((long) sc.nextInt());
        long b = Math.abs((long) sc.nextInt());
        System.out.println("GCD: " + gcd(a, b));
        sc.close();
    }
}