class Department {
    String name;

    Department(String name) {
        this.name = name;
    }
}

class Teacher {
    String name;
    Department department;

    Teacher(String name, Department department) {
        this.name = name;
        this.department = department;
    }

    void display() {
        System.out.println("Teacher: " + name);
        System.out.println("Department: " + department.name);
    }
}

public class AssociationDemo {
    public static void main(String[] args) {
        Department department = new Department("Computer Science");
        Teacher teacher = new Teacher("Amit", department);
        teacher.display();
    }
}