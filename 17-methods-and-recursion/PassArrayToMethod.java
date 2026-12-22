import java.util.Scanner;

public class PassArrayToMethod {
    static long calculateSum(int[] values) {
        long sum = 0;
        for (int value : values) sum += value;
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Invalid array size");
            sc.close();
            return;
        }
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = sc.nextInt();
        System.out.println("Array sum: " + calculateSum(values));
        sc.close();
    }
}