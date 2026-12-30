import java.util.Map;
import java.util.TreeMap;

public class SortMapByKeys {
    public static void main(String[] args) {
        Map<Integer, String> students = new TreeMap<>();
        students.put(103, "Riya");
        students.put(101, "Amit");
        students.put(102, "Neha");

        System.out.println("Map sorted by keys:");
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}