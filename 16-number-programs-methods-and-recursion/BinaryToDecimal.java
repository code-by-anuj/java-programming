import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String binary = sc.next();

        long decimal = 0;
        boolean valid = true;

        for (int i = 0; i < binary.length(); i++) {
            char digit = binary.charAt(i);

            if (digit != '0' && digit != '1') {
                valid = false;
                break;
            }

            int bit = digit - '0';

            if (decimal > (Long.MAX_VALUE - bit) / 2) {
                valid = false;
                break;
            }

            decimal = decimal * 2 + bit;
        }

        if (valid) {
            System.out.println("Decimal: " + decimal);
        } else {
            System.out.println("Invalid binary number or value too large");
        }

        sc.close();
    }
}
