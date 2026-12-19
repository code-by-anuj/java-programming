import java.util.Scanner;

public class StringImmutability {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String original = sc.nextLine();

        String modified = original.concat(" Java");

        System.out.println("Original string: " + original);
        System.out.println("New string: " + modified);

        sc.close();
    }
}
