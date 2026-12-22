import java.util.Scanner;

public class RecursiveDigitSum {
    static long digitSum(long number) {
        number = Math.abs(number);
        if (number < 10) return number;
        return number % 10 + digitSum(number / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long number = sc.nextLong();
        System.out.println("Digit sum: " + digitSum(number));
        sc.close();
    }
}