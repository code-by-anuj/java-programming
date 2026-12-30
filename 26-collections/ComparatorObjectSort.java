import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + salary;
    }
}

public class ComparatorObjectSort {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(3, "Riya", 45000));
        employees.add(new Employee(1, "Amit", 52000));
        employees.add(new Employee(2, "Neha", 48000));

        employees.sort(Comparator.comparingDouble(employee -> employee.salary));

        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }
}