import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Employee {
    private String name;
    private double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    double getSalary() {
        return salary;
    }

    public String toString() {
        return name + " - " + salary;
    }
}

public class EmployeeSalarySort {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Anuj", 35000));
        employees.add(new Employee("Rahul", 42000));
        employees.add(new Employee("Amit", 30000));

        employees.sort(Comparator.comparingDouble(Employee::getSalary));

        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }
}