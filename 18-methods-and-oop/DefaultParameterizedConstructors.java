class Employee {
    int id;
    String name;

    Employee() {
        id = 0;
        name = "Not assigned";
    }

    Employee(int employeeId, String employeeName) {
        id = employeeId;
        name = employeeName;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class DefaultParameterizedConstructors {
    public static void main(String[] args) {
        Employee firstEmployee = new Employee();
        Employee secondEmployee = new Employee(101, "Anuj");

        System.out.println("Default constructor:");
        firstEmployee.display();

        System.out.println("\nParameterized constructor:");
        secondEmployee.display();
    }
}