import java.util.Scanner;

public class AutomorphicNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int temp = n;
        long square = (long) n * n;
        long divisor = 1;

        while (temp != 0) {
            divisor = divisor * 10;
            temp = temp / 10;
        }

        if (n >= 0 && square % divisor == n) {
            System.out.println("Number is Automorphic");
        } else {
            System.out.println("Number is Not Automorphic");
        }

        sc.close();
    }
}
