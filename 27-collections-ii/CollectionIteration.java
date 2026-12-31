import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CollectionIteration {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Anuj");
        names.add("Rahul");
        names.add("Amit");

        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}