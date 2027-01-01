import java.util.Vector;

public class VectorOperations {
    public static void main(String[] args) {
        Vector<String> names = new Vector<>();
        names.add("Amit");
        names.add("Neha");
        names.add("Ravi");

        System.out.println("Vector: " + names);
        names.add(1, "Anuj");
        System.out.println("After insertion: " + names);
        names.remove("Ravi");
        System.out.println("After removal: " + names);
        System.out.println("First element: " + names.firstElement());
        System.out.println("Size: " + names.size());
    }
}