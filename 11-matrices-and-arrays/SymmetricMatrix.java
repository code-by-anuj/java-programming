import java.util.Scanner;

public class SymmetricMatrix {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter matrix size: ");
        int rows = sc.nextInt();
        int cols = rows;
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
        boolean symmetric = true;
        for (int i = 0; i < rows; i++) {
            for (int j = i + 1; j < cols; j++) {
                if (a[i][j] != a[j][i]) {
                    symmetric = false;
                    break;
                }
            }
        }

        if (symmetric) {
            System.out.println("Symmetric matrix");
        } else {
            System.out.println("Not a symmetric matrix");
        }

        sc.close();
    }
}
