import java.util.Scanner;

public class MatrixRotation {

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
        int[][] rotated = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                rotated[j][rows - i - 1] = a[i][j];
            }
        }

        System.out.println("Rotated matrix:");
        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++) {
                System.out.print(rotated[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
