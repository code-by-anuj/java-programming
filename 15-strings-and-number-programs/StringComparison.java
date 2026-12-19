import java.util.Scanner;

public class StringComparison {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String a = new String(sc.nextLine());

        System.out.print("Enter second string: ");
        String b = new String(sc.nextLine());

        System.out.println("Using ==: " + (a == b));
        System.out.println("Using equals(): " + a.equals(b));

        String c = a;
        System.out.println("Same reference using ==: " + (a == c));

        sc.close();
    }
}
