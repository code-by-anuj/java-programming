import java.util.TreeSet;

public class SortedUniqueElements {
    public static void main(String[] args) {
        int[] numbers = {5, 2, 8, 2, 1, 5, 9, 3};
        TreeSet<Integer> uniqueNumbers = new TreeSet<>();

        for (int number : numbers) {
            uniqueNumbers.add(number);
        }

        System.out.println("Sorted unique elements: " + uniqueNumbers);
    }
}