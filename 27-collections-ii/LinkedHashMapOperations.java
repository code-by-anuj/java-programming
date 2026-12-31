import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapOperations {
    public static void main(String[] args) {
        Map<Integer, String> students = new LinkedHashMap<>();
        students.put(101, "Anuj");
        students.put(102, "Rahul");
        students.put(103, "Amit");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        students.remove(102);
        System.out.println("After removal: " + students);
    }
}