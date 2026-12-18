import java.util.Scanner;

public class ToLowercase {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            result.append(Character.toLowerCase(str.charAt(i)));
        }

        System.out.println("Lowercase string: " + result);

        sc.close();
    }
}
