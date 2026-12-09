public class PalindromeNumber {

    public static void main(String[] args) {

        int n = 1221;
        int original = n;
        int reverse = 0;

        while (n != 0) {
            int digit = n % 10;

            reverse = (reverse * 10) + digit;
            n = n / 10;
        }

        if (original >= 0 && original == reverse) {
            System.out.println("Number is Palindrome");
        } else {
            System.out.println("Number is Not Palindrome");
        }
    }
}
