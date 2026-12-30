import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SortMapByValues {
    public static void main(String[] args) {
        Map<Integer, String> students = new HashMap<>();
        students.put(103, "Riya");
        students.put(101, "Amit");
        students.put(102, "Neha");

        List<Map.Entry<Integer, String>> entries =
                new ArrayList<>(students.entrySet());
        entries.sort(Map.Entry.comparingByValue());

        for (Map.Entry<Integer, String> entry : entries) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}