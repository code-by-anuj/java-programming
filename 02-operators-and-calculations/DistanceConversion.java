import java.util.Scanner;

public class DistanceConversion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter distance in kilometers: ");
        double km = sc.nextDouble();

        if (km < 0) {
            System.out.println("Invalid Distance");
        } else {
            double meters = km * 1000;
            double centimeters = km * 100000;

            System.out.println("Meters: " + meters);
            System.out.println("Centimeters: " + centimeters);
        }

        sc.close();
    }
}
