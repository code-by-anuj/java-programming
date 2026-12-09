import java.util.Scanner;

public class LogicalOperators {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("Equal: " + (a == b));
        System.out.println("Not Equal: " + (a != b));
        System.out.println("Greater Than: " + (a > b));
        System.out.println("Less Than: " + (a < b));
        System.out.println("Greater or Equal: " + (a >= b));
        System.out.println("Less or Equal: " + (a <= b));

        System.out.println("AND: " + (a > 0 && b > 0));
        System.out.println("OR: " + (a > 0 || b < 0));
        System.out.println("NOT: " + !(a < b));

        sc.close();
    }
}
