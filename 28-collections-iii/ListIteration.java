import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListIteration {
    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");

        ListIterator<String> iterator = fruits.listIterator();

        System.out.println("Forward:");
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println("Backward:");
        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }
    }
}