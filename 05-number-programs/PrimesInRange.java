import java.util.Scanner;

public class PrimesInRange {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        int m = sc.nextInt();

        System.out.print("Enter ending number: ");
        int n = sc.nextInt();

        for (int i = m; i <= n; i++) {

            int count = 0;

            for (int j = 1; j <= i; j++) {

                if (i % j == 0) {
                    count++;
                }

                if (count > 2) {
                    break;
                }
            }

            if (count == 2) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}
