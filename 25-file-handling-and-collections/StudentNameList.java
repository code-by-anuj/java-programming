import java.util.ArrayList;
import java.util.Scanner;

public class StudentNameList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();

        System.out.print("How many student names? ");
        int count = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < count; i++) {
            System.out.print("Enter name: ");
            names.add(scanner.nextLine());
        }

        System.out.println("Student names:");
        for (String name : names) {
            System.out.println(name);
        }
    }
}