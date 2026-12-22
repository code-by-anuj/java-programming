import java.util.Scanner;
import java.util.TreeSet;

public class SortedUniqueElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TreeSet<Integer> values = new TreeSet<>();
        int count = sc.nextInt();
        if (count < 0) {
            System.out.println("Invalid count");
            sc.close();
            return;
        }
        for (int i = 0; i < count; i++) {
            values.add(sc.nextInt());
        }
        System.out.println("Sorted unique elements: " + values);
        sc.close();
    }
}