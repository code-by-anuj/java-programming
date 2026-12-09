import java.util.Scanner;

public class TemperatureConversion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Celsius (°C): ");
        double c = sc.nextDouble();

        double f = c * 1.8 + 32;

        System.out.println("Fahrenheit: " + f);

        sc.close();
    }
}
