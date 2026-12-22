import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentHashMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<Integer, String> students = new HashMap<>();
        int count = sc.nextInt();
        sc.nextLine();
        if (count < 0) {
            System.out.println("Invalid count");
            sc.close();
            return;
        }
        for (int i = 0; i < count; i++) {
            int rollNumber = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            students.put(rollNumber, name);
        }
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        sc.close();
    }
}