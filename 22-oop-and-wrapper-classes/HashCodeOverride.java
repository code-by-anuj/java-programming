import java.util.Objects;

class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}

public class HashCodeOverride {
    public static void main(String[] args) {
        Employee employee = new Employee(101, "Anuj");
        System.out.println("Hash code: " + employee.hashCode());
    }
}