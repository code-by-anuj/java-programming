import java.util.Scanner;

public class MatrixRowColumnSum {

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
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < rows; i++) {
            long sum = 0;
            for (int j = 0; j < cols; j++) {
                sum += a[i][j];
            }
            System.out.println("Row " + (i + 1) + " sum: " + sum);
        }
        for (int j = 0; j < cols; j++) {
            long sum = 0;
            for (int i = 0; i < rows; i++) {
                sum += a[i][j];
            }
            System.out.println("Column " + (j + 1) + " sum: " + sum);
        }

        sc.close();
    }
}
