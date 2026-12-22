import java.util.Scanner;

public class ReturnValueMethod {
    static int findMaximum(int first, int second) {
        return first > second ? first : second;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int first = sc.nextInt();
        int second = sc.nextInt();
        System.out.println("Maximum: " + findMaximum(first, second));
        sc.close();
    }
}