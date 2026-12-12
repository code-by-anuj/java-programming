import java.util.Scanner;

public class HollowDiamond {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            for (int j = n; j > i; j--) {
                System.out.print(" ");
            }

            for (int k = 1; k <= i; k++) {

                if (i == 1 || k == 1 || k == i) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }

        for (int a = 2; a <= n; a++) {

            for (int b = 1; b < a; b++) {
                System.out.print(" ");
            }

            for (int c = n; c >= a; c--) {

                if (a == n || c == a || c == n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }

        sc.close();
    }
}
