import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReverseArrayList {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Anuj");
        names.add("Rahul");
        names.add("Amit");

        Collections.reverse(names);
        System.out.println("Reversed list: " + names);
    }
}