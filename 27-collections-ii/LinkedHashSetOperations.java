import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetOperations {
    public static void main(String[] args) {
        Set<String> fruits = new LinkedHashSet<>();
        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Banana");
        fruits.add("Apple");

        System.out.println("Fruits: " + fruits);
        System.out.println("Contains Mango: " + fruits.contains("Mango"));

        fruits.remove("Banana");
        System.out.println("After removal: " + fruits);
    }
}