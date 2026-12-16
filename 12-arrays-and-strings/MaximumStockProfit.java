import java.util.Scanner;

public class MaximumStockProfit {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Invalid number of days");
            sc.close();
            return;
        }

        int[] prices = new int[n];
        System.out.println("Enter stock prices:");
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
            if (prices[i] < 0) {
                System.out.println("Invalid stock price");
                sc.close();
                return;
            }
        }

        int minPrice = prices[0];
        int maxProfit = 0;
        for (int i = 1; i < n; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            } else if (prices[i] - minPrice > maxProfit) {
                maxProfit = prices[i] - minPrice;
            }
        }
        System.out.println("Maximum profit: " + maxProfit);

        sc.close();
    }
}
