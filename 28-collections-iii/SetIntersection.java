import java.util.HashSet;
import java.util.Set;

public class SetIntersection {
    public static void main(String[] args) {
        Set<Integer> first = new HashSet<>();
        Set<Integer> second = new HashSet<>();

        first.add(1);
        first.add(2);
        first.add(3);

        second.add(2);
        second.add(3);
        second.add(4);

        Set<Integer> intersection = new HashSet<>(first);
        intersection.retainAll(second);

        System.out.println("Intersection: " + intersection);
    }
}