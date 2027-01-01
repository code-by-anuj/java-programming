import java.util.Hashtable;
import java.util.Map;

public class HashtableOperations {
    public static void main(String[] args) {
        Hashtable<Integer, String> students = new Hashtable<>();
        students.put(101, "Anuj");
        students.put(102, "Neha");
        students.put(103, "Ravi");

        System.out.println("Hashtable: " + students);
        System.out.println("Student 102: " + students.get(102));

        students.put(102, "Amit");
        students.remove(103);

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}