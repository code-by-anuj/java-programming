import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SearchArrayList {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Anuj");
        names.add("Rahul");
        names.add("Amit");
        names.add("Neha");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name to search: ");
        String searchName = scanner.nextLine();

        int index = names.indexOf(searchName);
        if (index >= 0) {
            System.out.println("Found at index " + index);
        } else {
            System.out.println("Name not found");
        }
        scanner.close();
    }
}