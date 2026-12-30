import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListToArray {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Amit");
        names.add("Neha");
        names.add("Riya");

        String[] nameArray = names.toArray(new String[0]);
        System.out.println(Arrays.toString(nameArray));
    }
}