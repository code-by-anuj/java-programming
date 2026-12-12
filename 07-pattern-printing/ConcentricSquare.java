import java.util.Scanner;

public class ConcentricSquare {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int size = 2 * n - 1;

        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= size; j++) {

                int min = i - 1;

                if (j - 1 < min) {
                    min = j - 1;
                }
                if (size - i < min) {
                    min = size - i;
                }
                if (size - j < min) {
                    min = size - j;
                }

                System.out.print((n - min) + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}
