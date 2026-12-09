import java.util.Scanner;

public class TimeConversion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total seconds: ");
        int total = sc.nextInt();

        if (total < 0) {
            System.out.println("Invalid Time");
        } else {
            int hours = total / 3600;
            int minutes = (total % 3600) / 60;
            int seconds = total % 60;

            System.out.println("Hours: " + hours);
            System.out.println("Minutes: " + minutes);
            System.out.println("Seconds: " + seconds);
        }

        sc.close();
    }
}
