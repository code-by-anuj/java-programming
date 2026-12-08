public class EvenOddNumbers {

    public static void main(String[] args) {

        int n = 10;

        System.out.print("Even Numbers: ");

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }

        System.out.print("\nOdd Numbers: ");

        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
    }
}
