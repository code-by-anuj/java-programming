import java.util.HashSet;
import java.util.Scanner;

public class RemoveDuplicatesHashSet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<Integer> values = new HashSet<>();
        int count = sc.nextInt();
        if (count < 0) {
            System.out.println("Invalid count");
            sc.close();
            return;
        }
        for (int i = 0; i < count; i++) {
            values.add(sc.nextInt());
        }
        System.out.println("Unique elements: " + values);
        sc.close();
    }
}