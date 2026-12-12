import java.util.Scanner;

public class PalindromePyramid {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            for (int j = n; j > i; j--) {
                System.out.print("  ");
            }

            for (int k = i; k >= 2; k--) {
                System.out.print(k + " ");
            }

            for (int k = 1; k <= i; k++) {
                System.out.print(k + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}
