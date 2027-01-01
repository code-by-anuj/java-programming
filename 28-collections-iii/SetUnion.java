import java.util.HashSet;
import java.util.Set;

public class SetUnion {
    public static void main(String[] args) {
        Set<Integer> first = new HashSet<>();
        Set<Integer> second = new HashSet<>();

        first.add(1);
        first.add(2);
        first.add(3);

        second.add(3);
        second.add(4);
        second.add(5);

        Set<Integer> union = new HashSet<>(first);
        union.addAll(second);

        System.out.println("Union: " + union);
    }
}