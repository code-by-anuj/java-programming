import java.util.Scanner;

public class RecursiveDigitSum {
    static long digitSum(long number) {
        number = Math.abs(number);
        if (number < 10) return number;
        return number % 10 + digitSum(number / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        System.out.println("Digit sum: " + digitSum((long) number));
        sc.close();
    }
}