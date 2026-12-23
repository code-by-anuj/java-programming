class Employee {
    private int id;
    private String name;
    static int employeeCount = 0;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
        employeeCount++;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }

    static void displayEmployeeCount() {
        System.out.println("Total employees: " + employeeCount);
    }
}

public class StaticMembers {
    public static void main(String[] args) {
        Employee first = new Employee(1, "Amit");
        Employee second = new Employee(2, "Riya");

        first.display();
        second.display();

        Employee.displayEmployeeCount();
    }
}
