public class DigitSum {

    public static void main(String[] args) {

        int n = -8646;
        int sum = 0;

        while (n != 0) {
            int temp = n % 10;

            if (temp < 0) {
                temp = -temp;
            }

            sum = sum + temp;
            n = n / 10;
        }

        System.out.println("Sum: " + sum);
    }
}
