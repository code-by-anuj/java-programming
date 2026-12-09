import java.util.Scanner;

public class CircleArea {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        if (r < 0) {
            System.out.println("Invalid Radius");
        } else {
            double pi = 3.14;
            double area = pi * r * r;

            System.out.println("Area: " + area);
        }

        sc.close();
    }
}
