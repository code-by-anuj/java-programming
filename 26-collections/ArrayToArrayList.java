import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayToArrayList {
    public static void main(String[] args) {
        String[] names = {"Amit", "Neha", "Riya"};
        List<String> nameList = new ArrayList<>(Arrays.asList(names));

        nameList.add("Rahul");
        System.out.println(nameList);
    }
}