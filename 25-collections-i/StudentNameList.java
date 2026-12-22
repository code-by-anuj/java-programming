import java.util.ArrayList;
import java.util.Scanner;

public class StudentNameList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();
        int count = sc.nextInt();
        sc.nextLine();
        if (count < 0) {
            System.out.println("Invalid count");
            sc.close();
            return;
        }
        for (int i = 0; i < count; i++) {
            names.add(sc.nextLine());
        }
        System.out.println("Student names:");
        for (String name : names) {
            System.out.println(name);
        }
        sc.close();
    }
}