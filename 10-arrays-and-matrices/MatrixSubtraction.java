import java.util.Scanner;

public class MatrixSubtraction {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        if (rows <= 0 || cols <= 0) {
            System.out.println("Invalid matrix size");
            sc.close();
            return;
        }
        int[][] a = new int[rows][cols];
        System.out.println("Enter first matrix elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        int[][] b = new int[rows][cols];
        System.out.println("Enter second matrix elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                b[i][j] = sc.nextInt();
            }
        }
        long[][] result = new long[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = (long) a[i][j] - b[i][j];
            }
        }
        System.out.println("Difference:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
