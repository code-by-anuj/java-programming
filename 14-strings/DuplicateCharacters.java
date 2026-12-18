import java.util.Scanner;

public class DuplicateCharacters {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (str.indexOf(ch) != i) {
                continue;
            }

            for (int j = i + 1; j < str.length(); j++) {
                if (ch == str.charAt(j)) {
                    if (!found) {
                        System.out.print("Duplicate characters: ");
                    }

                    System.out.print("'" + ch + "' ");
                    found = true;
                    break;
                }
            }
        }

        if (!found) {
            System.out.println("No duplicate characters");
        } else {
            System.out.println();
        }

        sc.close();
    }
}
