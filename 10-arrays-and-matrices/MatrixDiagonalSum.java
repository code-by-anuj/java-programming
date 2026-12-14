import java.util.Scanner;

public class MatrixDiagonalSum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter matrix size: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Invalid matrix size");
            sc.close();
            return;
        }
        int[][] a = new int[n][n];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        long primary = 0;
        long secondary = 0;
        for (int i = 0; i < n; i++) {
            primary += a[i][i];
            secondary += a[i][n - i - 1];
        }
        System.out.println("Primary diagonal sum: " + primary);
        System.out.println("Secondary diagonal sum: " + secondary);

        sc.close();
    }
}
