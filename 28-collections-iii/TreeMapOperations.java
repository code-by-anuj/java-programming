import java.util.Map;
import java.util.TreeMap;

public class TreeMapOperations {
    public static void main(String[] args) {
        TreeMap<Integer, String> students = new TreeMap<>();
        students.put(103, "Ravi");
        students.put(101, "Anuj");
        students.put(102, "Neha");

        System.out.println("Sorted map: " + students);
        System.out.println("First entry: " + students.firstEntry());
        System.out.println("Last key: " + students.lastKey());

        students.put(104, "Amit");
        students.remove(102);

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}