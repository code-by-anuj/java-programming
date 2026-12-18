import java.util.Scanner;

public class StringPermutations {

    static void permutations(String remaining, String result) {
        if (remaining.isEmpty()) {
            System.out.println(result);
            return;
        }

        for (int i = 0; i < remaining.length(); i++) {
            char ch = remaining.charAt(i);

            if (remaining.indexOf(ch) != i) {
                continue;
            }

            String next = remaining.substring(0, i) + remaining.substring(i + 1);
            permutations(next, result + ch);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.println("Permutations:");
        permutations(str, "");

        sc.close();
    }
}
