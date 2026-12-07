import java.util.Scanner;

public class MenuDrivenCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter two numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c;

        do {
            System.out.println("\n1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Modulus");
            System.out.println("6. Change Numbers");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            c = sc.nextInt();

            int res;

            switch (c) {

                case 1:
                    res = a + b;
                    System.out.println("Addition: " + res);
                    break;

                case 2:
                    res = a - b;
                    System.out.println("Subtraction: " + res);
                    break;

                case 3:
                    res = a * b;
                    System.out.println("Multiplication: " + res);
                    break;

                case 4:
                    if (b == 0) {
                        System.out.println("Cannot divide by zero");
                    } else {
                        res = a / b;
                        System.out.println("Division: " + res);
                    }
                    break;

                case 5:
                    if (b == 0) {
                        System.out.println("Cannot calculate modulus by zero");
                    } else {
                        res = a % b;
                        System.out.println("Modulus: " + res);
                    }
                    break;

                case 6:
                    System.out.println("Enter two numbers:");
                    a = sc.nextInt();
                    b = sc.nextInt();
                    break;

                case 7:
                    System.out.println("Exited Successfully");
                    break;

                default:
                    System.out.println("Invalid Choice!");
                    break;
            }

        } while (c != 7);

        sc.close();
    }
}
