import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortArrayList {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(45);
        numbers.add(12);
        numbers.add(30);
        numbers.add(8);

        Collections.sort(numbers);
        System.out.println("Sorted list: " + numbers);
    }
}