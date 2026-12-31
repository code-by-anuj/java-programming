import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

public class RemoveListDuplicates {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);

        List<Integer> uniqueNumbers = new ArrayList<>(new LinkedHashSet<>(numbers));
        System.out.println("Original list: " + numbers);
        System.out.println("Without duplicates: " + uniqueNumbers);
    }
}