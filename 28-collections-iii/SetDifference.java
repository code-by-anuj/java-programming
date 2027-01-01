import java.util.HashSet;
import java.util.Set;

public class SetDifference {
    public static void main(String[] args) {
        Set<Integer> first = new HashSet<>();
        Set<Integer> second = new HashSet<>();

        first.add(1);
        first.add(2);
        first.add(3);

        second.add(2);
        second.add(3);
        second.add(4);

        Set<Integer> difference = new HashSet<>(first);
        difference.removeAll(second);

        System.out.println("Difference (first - second): " + difference);
    }
}