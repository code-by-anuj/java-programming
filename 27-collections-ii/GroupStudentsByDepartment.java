import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Student {
    private String name;
    private String department;

    Student(String name, String department) {
        this.name = name;
        this.department = department;
    }

    String getDepartment() {
        return department;
    }

    public String toString() {
        return name;
    }
}

public class GroupStudentsByDepartment {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Anuj", "CSE"));
        students.add(new Student("Rahul", "ECE"));
        students.add(new Student("Amit", "CSE"));
        students.add(new Student("Neha", "IT"));

        Map<String, List<Student>> groups = students.stream()
                .collect(Collectors.groupingBy(Student::getDepartment));

        groups.forEach((department, members) ->
                System.out.println(department + ": " + members));
    }
}