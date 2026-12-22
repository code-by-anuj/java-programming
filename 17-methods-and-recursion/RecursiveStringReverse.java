import java.util.Scanner;

public class RecursiveStringReverse {
    static String reverse(String value) {
        if (value.length() <= 1) return value;
        return reverse(value.substring(1)) + value.charAt(0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String value = sc.nextLine();
        System.out.println("Reversed string: " + reverse(value));
        sc.close();
    }
}