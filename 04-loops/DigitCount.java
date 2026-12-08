public class DigitCount {

    public static void main(String[] args) {

        int n = 534254;
        int count = 0;

        if (n == 0) {
            count = 1;
        }

        while (n != 0) {
            n = n / 10;
            count++;
        }

        System.out.println("Count: " + count);
    }
}
